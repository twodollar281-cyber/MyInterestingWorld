package com.myinterestingworld.entity;

import com.myinterestingworld.registry.ModEntities;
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

/** Custom faction guardian with four domain-specific combat variants. */
public class CitadelGuardianEntity extends Monster {
 public enum Kind { KING, ROOT, FROST, INFERNAL, ASTRAL }
 private int skillCooldown=0;
 public CitadelGuardianEntity(EntityType<? extends Monster> type,Level level){super(type,level);xpReward=18;}
 public Kind kind(){if(getType()==ModEntities.ROOT_GUARDIAN.get())return Kind.ROOT;if(getType()==ModEntities.FROST_GUARDIAN.get())return Kind.FROST;if(getType()==ModEntities.INFERNAL_GUARDIAN.get())return Kind.INFERNAL;if(getType()==ModEntities.ASTRAL_SENTINEL.get())return Kind.ASTRAL;return Kind.KING;}
 public static AttributeSupplier.Builder createAttributes(){return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,92).add(Attributes.MOVEMENT_SPEED,.29).add(Attributes.ATTACK_DAMAGE,8).add(Attributes.ARMOR,9).add(Attributes.FOLLOW_RANGE,30).add(Attributes.KNOCKBACK_RESISTANCE,.35);}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(2,new MeleeAttackGoal(this,1.12,false));goalSelector.addGoal(7,new LookAtPlayerGoal(this,Player.class,18));goalSelector.addGoal(8,new RandomLookAroundGoal(this));targetSelector.addGoal(1,new HurtByTargetGoal(this));targetSelector.addGoal(2,new NearestAttackableTargetGoal<>(this,Player.class,true));}
 @Override public void tick(){super.tick();if(level().isClientSide)return;if(skillCooldown>0)skillCooldown--;if(getTarget() instanceof Player p&&distanceToSqr(p)<16&&skillCooldown==0){skillCooldown=100;switch(kind()){
  case KING->{p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,65));p.hurt(damageSources().magic(),3);}
  case ROOT->{p.addEffect(new MobEffectInstance(MobEffects.POISON,75));p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,45));}
  case FROST->{p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,90,1));p.hurt(damageSources().freeze(),3);}
  case INFERNAL->{p.setSecondsOnFire(3);p.hurt(damageSources().magic(),3);}
  case ASTRAL->{p.addEffect(new MobEffectInstance(MobEffects.LEVITATION,35));p.addEffect(new MobEffectInstance(MobEffects.GLOWING,100));p.hurt(damageSources().magic(),5);}
 }}}
 @Override protected net.minecraft.sounds.SoundEvent getAmbientSound(){return switch(kind()){case ROOT->SoundEvents.VINDICATOR_AMBIENT;case FROST->SoundEvents.STRAY_AMBIENT;case INFERNAL->SoundEvents.PIGLIN_BRUTE_AMBIENT;case ASTRAL->SoundEvents.ENDERMAN_AMBIENT;default->SoundEvents.WITHER_SKELETON_AMBIENT;};}
 @Override protected net.minecraft.sounds.SoundEvent getHurtSound(DamageSource s){return SoundEvents.IRON_GOLEM_HURT;}
 @Override protected net.minecraft.sounds.SoundEvent getDeathSound(){return SoundEvents.IRON_GOLEM_DEATH;}
}
