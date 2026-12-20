package com.myinterestingworld.entity;

import com.myinterestingworld.MyInterestingWorld;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import com.myinterestingworld.registry.ModSounds;
import com.myinterestingworld.client.BossVoiceSounds;
import net.minecraft.sounds.SoundSource;

public class VoidSorcererEntity extends Monster {
    public static int clientCinematicFrames = 0;
    public static int clientIntroAnimationFrames = 0;
    public static int clientCastAnimationFrames = 0;
    public static int clientPhaseAnimationFrames = 0;
    private boolean introStarted = false;
    private int introTicks = 0;
    private int spellCooldown = 0;
    private int lastPhase = 1;

    public VoidSorcererEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 80;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 320.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 11.0D)
                .add(Attributes.ARMOR, 12.0D)
                .add(Attributes.ARMOR_TOUGHNESS, 6.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 24.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            if (clientIntroAnimationFrames > 0) clientIntroAnimationFrames--;
            if (clientCastAnimationFrames > 0) clientCastAnimationFrames--;
            if (clientPhaseAnimationFrames > 0) clientPhaseAnimationFrames--;
            return;
        }

        if (!introStarted) {
            Player nearby = level().getNearestPlayer(this, 14.0D);
            if (nearby instanceof ServerPlayer player) {
                introStarted = true;
                introTicks = 1;
                setTarget(null);
                player.displayClientMessage(Component.translatable("dialogue.myinterestingworld.void_sorcerer.intro.1"), true);
                level().broadcastEntityEvent(this, (byte) 60);
                playSound(ModSounds.VOID_SORCERER_INTRO.get(), 1.8F, 0.72F);
            }
        }

        if (introStarted && introTicks > 0) {
            introTicks++;
            Player nearby = level().getNearestPlayer(this, 22.0D);
            if (nearby instanceof ServerPlayer player) {
                if (introTicks == 65) player.displayClientMessage(Component.translatable("dialogue.myinterestingworld.void_sorcerer.intro.2"), true);
                if (introTicks == 130) player.displayClientMessage(Component.translatable("dialogue.myinterestingworld.void_sorcerer.intro.3"), true);
                if (introTicks == 205) player.displayClientMessage(Component.translatable("dialogue.myinterestingworld.void_sorcerer.intro.4"), true);
            }
            if (introTicks >= 260) {
                introTicks = 0;
                if (nearby != null) setTarget(nearby);
            }
        }

        if (spellCooldown > 0) spellCooldown--;
        if (getTarget() instanceof Player target && !isDeadOrDying()) {
            double healthRatio = getHealth() / getMaxHealth();
            int phase = healthRatio <= 0.25D ? 3 : healthRatio <= 0.60D ? 2 : 1;
            if (phase > lastPhase) {
                lastPhase = phase;
                target.displayClientMessage(Component.translatable(
                        phase == 2 ? "dialogue.myinterestingworld.void_sorcerer.phase2"
                                   : "dialogue.myinterestingworld.void_sorcerer.phase3"), true);
                level().broadcastEntityEvent(this, (byte) 61);
                playSound(ModSounds.VOID_SORCERER_PHASE.get(), 1.7F, 0.78F);
            }
            if (spellCooldown == 0 && distanceToSqr(target) < 196.0D) {
                spellCooldown = phase == 3 ? 55 : 85;
                level().broadcastEntityEvent(this, (byte) 62);
                playSound(ModSounds.VOID_SORCERER_CAST.get(), 1.4F, 0.9F);
                target.hurt(damageSources().magic(), phase == 3 ? 9.0F : 6.0F);
                target.addDeltaMovement(target.position().subtract(position()).normalize().scale(0.75D).add(0, 0.25D, 0));
                target.hurtMarked = true;
                if (level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.PORTAL, target.getX(), target.getY() + 1.0D, target.getZ(), 35, 0.7D, 0.8D, 0.7D, 0.08D);
                }
            }
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        super.handleEntityEvent(id);
        if (level().isClientSide) {
            if (id == 60) level().playLocalSound(getX(), getY(), getZ(), BossVoiceSounds.voidVoice(), SoundSource.HOSTILE, 2.5F, 1.0F, false);
            clientCinematicFrames = id == 60 ? 100 : id == 61 ? 65 : 24;
            if (id == 60) clientIntroAnimationFrames = 100;
            if (id == 61) clientPhaseAnimationFrames = 65;
            if (id == 62) clientCastAnimationFrames = 28;
        }
        if (id == 60 || id == 61 || id == 62) {
            for (int i = 0; i < 18; i++) {
                level().addParticle(ParticleTypes.PORTAL,
                        getX() + (random.nextDouble() - 0.5D) * 1.8D,
                        getY() + random.nextDouble() * 2.0D,
                        getZ() + (random.nextDouble() - 0.5D) * 1.8D,
                        0.0D, 0.08D, 0.0D);
            }
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.VOID_SORCERER_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.VOID_SORCERER_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.VOID_SORCERER_DEATH.get();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return super.hurt(source, amount);
    }
}
