package com.myinterestingworld.entity;

import com.myinterestingworld.registry.ModEntities;
import com.myinterestingworld.registry.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class MimicEntity extends Monster {
    private boolean introStarted;
    private boolean contained;
    private boolean decoy;
    private int decoyTicks;
    private int introTicks;
    private int attackCooldown = 100;
    private int phase = 1;

    public MimicEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 250;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 520.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.30D)
                .add(Attributes.ATTACK_DAMAGE, 16.0D)
                .add(Attributes.ARMOR, 12.0D)
                .add(Attributes.ARMOR_TOUGHNESS, 6.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9D)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.15D, false));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 32.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    /** Creates a harmless, short-lived copy used during the mirror-show phases. */
    public void becomeDecoy() {
        this.decoy = true;
        this.decoyTicks = 100;
        this.setNoAi(true);
        this.setInvulnerable(true);
        this.setSilent(true);
        this.setNoGravity(true);
        this.setGlowingTag(true);
        this.setCustomName(Component.literal("..."));
        this.setCustomNameVisible(false);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.decoy) {
            if (--this.decoyTicks <= 0) {
                if (this.level() instanceof ServerLevel server) {
                    server.sendParticles(ParticleTypes.SMOKE, this.getX(), this.getY() + 1.0D, this.getZ(), 18, 0.35D, 0.7D, 0.35D, 0.02D);
                }
                this.discard();
            } else if (this.level() instanceof ServerLevel server && this.tickCount % 8 == 0) {
                server.sendParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 1.0D, this.getZ(), 5, 0.25D, 0.55D, 0.25D, 0.02D);
            }
            return;
        }
        if (this.contained) return;

        Player nearby = this.level().getNearestPlayer(this, 24.0D);
        if (!this.introStarted && nearby instanceof ServerPlayer player) {
            this.introStarted = true;
            this.introTicks = 1;
            this.setTarget(null);
            player.displayClientMessage(line("intro.1"), false);
            this.playSound(SoundEvents.WITCH_AMBIENT, 0.55F, 0.55F);
        }
        if (this.introTicks > 0) {
            this.setTarget(null);
            this.introTicks++;
            if (nearby instanceof ServerPlayer player) {
                if (this.introTicks == 75) player.displayClientMessage(line("intro.2"), false);
                if (this.introTicks == 150) player.displayClientMessage(line("intro.3"), false);
                if (this.introTicks == 225) player.displayClientMessage(line("intro.4"), false);
            }
            if (this.introTicks >= 285) {
                this.introTicks = 0;
                if (nearby != null) this.setTarget(nearby);
            }
            return;
        }

        if (this.attackCooldown > 0) this.attackCooldown--;
        if (this.getTarget() instanceof Player target && this.attackCooldown <= 0 && this.distanceToSqr(target) < 400.0D) {
            float ratio = this.getHealth() / this.getMaxHealth();
            int nextPhase = ratio <= 0.30F ? 3 : ratio <= 0.65F ? 2 : 1;
            if (nextPhase > this.phase) {
                this.phase = nextPhase;
                target.displayClientMessage(line(nextPhase == 2 ? "phase2" : "phase3"), false);
                this.playSound(SoundEvents.WITCH_AMBIENT, 0.8F, nextPhase == 3 ? 0.42F : 0.58F);
                if (this.level() instanceof ServerLevel server) {
                    spawnDecoys(server, target, nextPhase == 2 ? 2 : 4);
                    server.sendParticles(ParticleTypes.FLASH, this.getX(), this.getY() + 1.5D, this.getZ(), 2, 0.4D, 0.5D, 0.4D, 0.0D);
                }
            }

            this.attackCooldown = this.phase == 3 ? 58 : this.phase == 2 ? 76 : 100;
            this.playSound(SoundEvents.WITCH_AMBIENT, 0.45F, this.phase == 3 ? 0.48F : 0.72F);
            drawTrapCircle(target);
            target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, this.phase == 3 ? 65 : 35, 0));
            target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, this.phase == 3 ? 160 : 90, 0));
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 55, this.phase == 3 ? 2 : 1));
            target.hurt(this.damageSources().magic(), this.phase == 3 ? 12.0F : 8.0F);

            if (this.level() instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.SMOKE, target.getX(), target.getY() + 1.0D, target.getZ(), 45, 0.8D, 1.0D, 0.8D, 0.04D);
                server.sendParticles(ParticleTypes.CRIT, this.getX(), this.getY() + 1.0D, this.getZ(), 24, 0.6D, 0.8D, 0.6D, 0.08D);
                if (this.phase == 3) {
                    server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, target.getX(), target.getY() + 0.2D, target.getZ(), 28, 0.7D, 0.15D, 0.7D, 0.025D);
                }
            }

            if (this.phase >= 2 && this.random.nextBoolean()) {
                double dx = target.getX() + (this.random.nextDouble() - 0.5D) * 9.0D;
                double dz = target.getZ() + (this.random.nextDouble() - 0.5D) * 9.0D;
                this.teleportTo(dx, target.getY(), dz);
                if (this.level() instanceof ServerLevel server) {
                    server.sendParticles(ParticleTypes.POOF, this.getX(), this.getY() + 1.0D, this.getZ(), 22, 0.4D, 0.7D, 0.4D, 0.04D);
                }
            }
        }
    }

    private void spawnDecoys(ServerLevel server, Player target, int count) {
        for (int i = 0; i < count; i++) {
            double angle = (Math.PI * 2.0D * i / count) + this.random.nextDouble() * 0.25D;
            double radius = 4.0D + this.random.nextDouble() * 2.0D;
            double x = target.getX() + Math.cos(angle) * radius;
            double z = target.getZ() + Math.sin(angle) * radius;
            MimicEntity copy = ModEntities.THE_MIMIC.get().create(server);
            if (copy == null) continue;
            copy.moveTo(x, target.getY(), z, (float)(angle * 57.2958D) + 180.0F, 0.0F);
            copy.becomeDecoy();
            server.addFreshEntity(copy);
            server.sendParticles(ParticleTypes.POOF, x, target.getY() + 1.0D, z, 16, 0.35D, 0.7D, 0.35D, 0.02D);
        }
    }

    private void drawTrapCircle(Player target) {
        if (!(this.level() instanceof ServerLevel server)) return;
        double radius = this.phase == 3 ? 3.8D : 2.8D;
        for (int i = 0; i < 32; i++) {
            double angle = Math.PI * 2.0D * i / 32.0D;
            double x = target.getX() + Math.cos(angle) * radius;
            double z = target.getZ() + Math.sin(angle) * radius;
            server.sendParticles(this.phase == 3 ? ParticleTypes.SOUL : ParticleTypes.CRIT,
                    x, target.getY() + 0.12D, z, 2, 0.03D, 0.02D, 0.03D, 0.0D);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.decoy || this.contained) return false;
        float lockHealth = this.getMaxHealth() * 0.20F;
        if (this.getHealth() <= lockHealth + 0.01F) return false;
        float allowed = Math.min(amount, this.getHealth() - lockHealth);
        return allowed > 0.0F && super.hurt(source, allowed);
    }

    public boolean canBeContained() {
        return !this.decoy && !this.contained && this.getHealth() <= this.getMaxHealth() * 0.20F;
    }

    public void finishContainment(Player player) {
        if (this.level().isClientSide || this.contained || this.decoy || !this.canBeContained()) return;
        this.contained = true;
        if (this.level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY() + 1.0D, this.getZ(), 140, 1.2D, 1.5D, 1.2D, 0.22D);
            server.sendParticles(ParticleTypes.FLASH, this.getX(), this.getY() + 1.0D, this.getZ(), 3, 0.25D, 0.3D, 0.25D, 0.0D);
            server.sendParticles(ParticleTypes.END_ROD, this.getX(), this.getY() + 1.0D, this.getZ(), 45, 0.8D, 1.0D, 0.8D, 0.12D);
            server.playSound(null, this.blockPosition(), SoundEvents.BEACON_ACTIVATE, this.getSoundSource(), 2.2F, 0.55F);
            server.playSound(null, this.blockPosition(), SoundEvents.LIGHTNING_BOLT_THUNDER, this.getSoundSource(), 1.4F, 1.25F);
        }
        this.spawnAtLocation(ModItems.MIMIC_CORE.get());
        player.displayClientMessage(Component.translatable("message.myinterestingworld.mimic.contained"), false);
        this.discard();
    }

    private Component line(String key) {
        return Component.translatable("dialogue.myinterestingworld.the_mimic." + key);
    }

    @Override protected net.minecraft.sounds.SoundEvent getAmbientSound() { return this.introTicks > 0 || this.decoy ? null : SoundEvents.WITCH_AMBIENT; }
    @Override protected net.minecraft.sounds.SoundEvent getHurtSound(DamageSource source) { return SoundEvents.WITCH_HURT; }
    @Override protected net.minecraft.sounds.SoundEvent getDeathSound() { return SoundEvents.WITCH_DEATH; }
}
