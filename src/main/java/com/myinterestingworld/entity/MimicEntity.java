package com.myinterestingworld.entity;

import com.myinterestingworld.registry.ModItems;
import com.myinterestingworld.registry.ModEntities;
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
    private int introTicks;
    private int attackCooldown = 100;
    private int phase = 1;
    private boolean decoy;
    private int decoyLifetime = 260;
    private int cloneCooldown = 180;

    public MimicEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 250;
    }

    public boolean isDecoy() { return this.decoy; }
    public void makeDecoy() { this.decoy=true; this.introStarted=true; this.introTicks=0; this.xpReward=0; this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(32.0D); this.setHealth(32.0F); this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(5.0D); this.getAttribute(Attributes.ARMOR).setBaseValue(1.0D); }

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

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide || this.contained) return;
        if (this.decoy) { if (--this.decoyLifetime<=0) { this.discard(); return; } Player prey=this.level().getNearestPlayer(this,28.0D); if(prey!=null)this.setTarget(prey); if(this.tickCount%12==0 && this.level() instanceof ServerLevel sl)sl.sendParticles(ParticleTypes.SMOKE,this.getX(),this.getY()+1.0D,this.getZ(),5,.25D,.5D,.25D,.015D); return; }
        Player nearby = this.level().getNearestPlayer(this, 24.0D);
        if (!this.introStarted && nearby instanceof ServerPlayer player) {
            this.introStarted = true;
            this.introTicks = 1;
            this.setTarget(null);
            player.displayClientMessage(line("intro.1"), false);
            this.playSound(SoundEvents.WITCH_AMBIENT, 0.35F, 0.65F);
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
        if (this.cloneCooldown>0)this.cloneCooldown--;
        if(this.phase>=2 && this.cloneCooldown<=0 && nearby instanceof ServerPlayer target){int cap=this.phase==3?3:2;long count=this.level().getEntitiesOfClass(MimicEntity.class,this.getBoundingBox().inflate(32.0D),MimicEntity::isDecoy).size();if(count<cap){int amount=this.phase==3?2:1;for(int i=0;i<amount && count+i<cap;i++){double angle=this.random.nextDouble()*Math.PI*2.0D;double dist=5.0D+this.random.nextDouble()*4.0D;MimicEntity clone=ModEntities.THE_MIMIC.get().create(this.level());if(clone!=null){clone.moveTo(target.getX()+Math.cos(angle)*dist,target.getY(),target.getZ()+Math.sin(angle)*dist,this.random.nextFloat()*360.0F,0);clone.makeDecoy();this.level().addFreshEntity(clone);}}}this.cloneCooldown=this.phase==3?125:190;target.displayClientMessage(Component.translatable("message.myinterestingworld.mimic.clones"),false);}
        if (this.getTarget() instanceof Player target && this.attackCooldown <= 0 && this.distanceToSqr(target) < 400.0D) {
            float ratio = this.getHealth() / this.getMaxHealth();
            int nextPhase = ratio <= 0.30F ? 3 : ratio <= 0.65F ? 2 : 1;
            if (nextPhase > this.phase) {
                this.phase = nextPhase;
                target.displayClientMessage(line(nextPhase == 2 ? "phase2" : "phase3"), false);
                this.playSound(SoundEvents.WITCH_AMBIENT, 0.55F, 0.55F);
            }
            this.attackCooldown = this.phase == 3 ? 55 : this.phase == 2 ? 72 : 92;
            this.playSound(SoundEvents.WITCH_AMBIENT, 0.35F, this.phase == 3 ? 0.5F : 0.75F);
            target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, this.phase == 3 ? 70 : 40, 0));
            target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, this.phase == 3 ? 180 : 100, 0));
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 55, this.phase == 3 ? 2 : 1));
            target.hurt(this.damageSources().magic(), this.phase == 3 ? 12.0F : 8.0F);
            if (this.level() instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.SMOKE, target.getX(), target.getY() + 1.0D, target.getZ(), 45, 0.8D, 1.0D, 0.8D, 0.04D);
                server.sendParticles(ParticleTypes.CRIT, this.getX(), this.getY() + 1.0D, this.getZ(), 18, 0.6D, 0.8D, 0.6D, 0.08D);
            }
            if (this.phase >= 2 && this.random.nextBoolean()) {
                double dx = target.getX() + (this.random.nextDouble() - 0.5D) * 7.0D;
                double dz = target.getZ() + (this.random.nextDouble() - 0.5D) * 7.0D;
                this.teleportTo(dx, target.getY(), dz);
            }
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if(this.decoy){boolean hit=super.hurt(source,amount);if(this.isDeadOrDying())this.discard();return hit;}
        if (this.contained) return super.hurt(source, amount);
        float lockHealth = this.getMaxHealth() * 0.20F;
        if (this.getHealth() <= lockHealth + 0.01F) return false;
        float allowed = Math.min(amount, this.getHealth() - lockHealth);
        return allowed > 0.0F && super.hurt(source, allowed);
    }

    @Override protected void dropAllDeathLoot(DamageSource source) { if(!this.decoy)super.dropAllDeathLoot(source); }

    public boolean canBeContained() {
        return !this.contained && this.getHealth() <= this.getMaxHealth() * 0.20F;
    }

    public void finishContainment(Player player) {
        if (this.level().isClientSide || this.contained || !this.canBeContained()) return;
        this.contained = true;
        if (this.level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY() + 1.0D, this.getZ(), 100, 1.2D, 1.5D, 1.2D, 0.18D);
            server.sendParticles(ParticleTypes.FLASH, this.getX(), this.getY() + 1.0D, this.getZ(), 2, 0.2D, 0.2D, 0.2D, 0.0D);
        }
        this.spawnAtLocation(ModItems.MIMIC_CORE.get());
        player.displayClientMessage(Component.translatable("message.myinterestingworld.mimic.contained"), false);
        this.discard();
    }

    private Component line(String key) {
        return Component.translatable("dialogue.myinterestingworld.the_mimic." + key);
    }

    @Override protected net.minecraft.sounds.SoundEvent getAmbientSound() { return this.introTicks > 0 ? null : SoundEvents.WITCH_AMBIENT; }
    @Override protected net.minecraft.sounds.SoundEvent getHurtSound(DamageSource source) { return SoundEvents.WITCH_HURT; }
    @Override protected net.minecraft.sounds.SoundEvent getDeathSound() { return SoundEvents.WITCH_DEATH; }
}
