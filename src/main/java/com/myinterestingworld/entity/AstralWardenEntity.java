package com.myinterestingworld.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/** Astral Warden: a three-stage guardian of the Astral Sanctum. */
public class AstralWardenEntity extends Monster {
 private int attackCooldown=80;private int phase=1;
 public AstralWardenEntity(EntityType<? extends Monster> type,Level level){super(type,level);xpReward=350;}
 public static AttributeSupplier.Builder createAttributes(){return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,620).add(Attributes.MOVEMENT_SPEED,.26).add(Attributes.ATTACK_DAMAGE,16).add(Attributes.ARMOR,18).add(Attributes.ARMOR_TOUGHNESS,9).add(Attributes.KNOCKBACK_RESISTANCE,.95).add(Attributes.FOLLOW_RANGE,56);}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(2,new MeleeAttackGoal(this,1.08,false));goalSelector.addGoal(7,new LookAtPlayerGoal(this,Player.class,32));goalSelector.addGoal(8,new RandomLookAroundGoal(this));targetSelector.addGoal(1,new HurtByTargetGoal(this));targetSelector.addGoal(2,new NearestAttackableTargetGoal<>(this,Player.class,true));}
 @Override public void tick(){super.tick();if(level().isClientSide)return;if(attackCooldown>0)attackCooldown--;int next=getHealth()<getMaxHealth()*.28F?3:getHealth()<getMaxHealth()*.62F?2:1;if(next>phase){phase=next;playSound(SoundEvents.ENDER_DRAGON_GROWL,2F,.7F);if(getTarget() instanceof Player p)p.displayClientMessage(net.minecraft.network.chat.Component.translatable("dialogue.myinterestingworld.astral_warden.phase"+phase),true);}
  if(getTarget() instanceof Player p&&attackCooldown<=0&&!isDeadOrDying()){attackCooldown=phase==3?48:phase==2?68:92;double d=distanceToSqr(p);if(phase==1){p.addEffect(new MobEffectInstance(MobEffects.GLOWING,100));p.hurt(damageSources().magic(),9);burst(ParticleTypes.END_ROD,p);}
   else if(phase==2){p.addEffect(new MobEffectInstance(MobEffects.LEVITATION,45));p.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING,80));p.hurt(damageSources().magic(),12);burst(ParticleTypes.PORTAL,p);}
   else{p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS,45));p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,70,2));p.hurt(damageSources().magic(),16);burst(ParticleTypes.REVERSE_PORTAL,p);}}
 }
 private void burst(net.minecraft.core.particles.ParticleOptions type,Player p){if(level() instanceof net.minecraft.server.level.ServerLevel s)s.sendParticles(type,p.getX(),p.getY()+1,p.getZ(),55,1.2,.9,1.2,.12);p.addDeltaMovement(p.position().subtract(position()).normalize().scale(.65).add(0,.35,0));p.hurtMarked=true;}
 @Override protected net.minecraft.sounds.SoundEvent getAmbientSound(){return SoundEvents.ELDER_GUARDIAN_AMBIENT;}
 @Override protected net.minecraft.sounds.SoundEvent getHurtSound(DamageSource s){return SoundEvents.ELDER_GUARDIAN_HURT;}
 @Override protected net.minecraft.sounds.SoundEvent getDeathSound(){return SoundEvents.ELDER_GUARDIAN_DEATH;}
}