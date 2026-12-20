package com.myinterestingworld.entity;
import com.myinterestingworld.registry.ModEntities;
import com.myinterestingworld.client.BossVoiceSounds;
import net.minecraft.sounds.SoundSource;
import com.myinterestingworld.entity.VoidSorcererEntity;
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
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class DomainBossEntity extends Monster {
 public enum Kind { FALLEN_KING, ROOT_MOTHER, FROST_TYRANT, INFERNAL_LORD, ASTRAL_WARDEN }
 private boolean intro; private int introTicks; private int cooldown=100; private int phase=1;
 public DomainBossEntity(EntityType<? extends Monster> type, Level level){super(type,level);xpReward=120;}
 public Kind kind(){
  if(getType()==ModEntities.ROOT_MOTHER.get())return Kind.ROOT_MOTHER;
  if(getType()==ModEntities.FROST_TYRANT.get())return Kind.FROST_TYRANT;
  if(getType()==ModEntities.INFERNAL_LORD.get())return Kind.INFERNAL_LORD;
  if(getType()==ModEntities.ASTRAL_WARDEN.get())return Kind.ASTRAL_WARDEN;
  return Kind.FALLEN_KING;
 }
 public static AttributeSupplier.Builder createAttributes(){return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,380).add(Attributes.MOVEMENT_SPEED,0.27).add(Attributes.ATTACK_DAMAGE,13).add(Attributes.ARMOR,14).add(Attributes.ARMOR_TOUGHNESS,7).add(Attributes.KNOCKBACK_RESISTANCE,0.85).add(Attributes.FOLLOW_RANGE,48);}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(2,new MeleeAttackGoal(this,1.05,false));goalSelector.addGoal(7,new LookAtPlayerGoal(this,Player.class,28));goalSelector.addGoal(8,new RandomLookAroundGoal(this));targetSelector.addGoal(1,new HurtByTargetGoal(this));targetSelector.addGoal(2,new NearestAttackableTargetGoal<>(this,Player.class,true));}
 @Override public void tick(){
  super.tick();
  if(level().isClientSide)return;
  if(!intro){Player p=level().getNearestPlayer(this,18);if(p instanceof ServerPlayer sp){intro=true;introTicks=1;setTarget(null);sp.displayClientMessage(line("intro.1"),true);playSound(SoundEvents.WARDEN_ROAR,1.7F,pitch());level().broadcastEntityEvent(this,(byte)60);}}
  if(introTicks>0){setTarget(null);introTicks++;Player p=level().getNearestPlayer(this,24);if(p instanceof ServerPlayer sp){if(introTicks==65)sp.displayClientMessage(line("intro.2"),true);if(introTicks==130)sp.displayClientMessage(line("intro.3"),true);if(introTicks==205)sp.displayClientMessage(line("intro.4"),true);}if(introTicks>=255){introTicks=0;if(p!=null)setTarget(p);}}
  if(cooldown>0)cooldown--;
  if(getTarget() instanceof Player p&&!isDeadOrDying()&&cooldown<=0&&distanceToSqr(p)<=196){
   int now=getHealth()<=getMaxHealth()*.25F?3:getHealth()<=getMaxHealth()*.6F?2:1;
   cooldown=now==3?58:now==2?76:96;
   if(now>phase){phase=now;p.displayClientMessage(line(now==2?"phase2":"phase3"),true);playSound(SoundEvents.ENDER_DRAGON_GROWL,1.8F,pitch());level().broadcastEntityEvent(this,(byte)61);}
   power(p,now);
  }
 }
 private void power(Player target,int stage){
  float damage=stage==3?10:stage==2?8:6;
  double radius=stage==3?7.5:5.5;
  var victims=level().getEntitiesOfClass(Player.class,getBoundingBox().inflate(radius),p->p.isAlive()&&!p.isCreative()&&!p.isSpectator());
  if(!victims.contains(target))victims.add(target);
  for(Player p:victims){
   switch(kind()){
    case FALLEN_KING->{p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,stage==3?150:100,stage==3?1:0));p.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN,90));p.hurt(damageSources().magic(),damage);fx(ParticleTypes.SOUL,p);}
    case ROOT_MOTHER->{p.addEffect(new MobEffectInstance(MobEffects.POISON,stage==3?160:110,stage==3?1:0));p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,100,1));p.hurt(damageSources().magic(),damage*.8F);fx(ParticleTypes.HAPPY_VILLAGER,p);}
    case FROST_TYRANT->{p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,stage==3?180:120,stage==3?4:2));p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,80));p.hurt(damageSources().freeze(),damage);fx(ParticleTypes.SNOWFLAKE,p);}
    case INFERNAL_LORD->{p.setSecondsOnFire(stage==3?9:6);p.hurt(damageSources().magic(),damage);p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,50));fx(ParticleTypes.FLAME,p);}
    case ASTRAL_WARDEN->{p.addEffect(new MobEffectInstance(MobEffects.LEVITATION,stage==3?80:50,stage==3?1:0));p.addEffect(new MobEffectInstance(MobEffects.GLOWING,120));p.hurt(damageSources().magic(),stage==3?14:damage+3);fx(ParticleTypes.END_ROD,p);}
   }
   var push=p.position().subtract(position()).normalize().scale(kind()==Kind.ASTRAL_WARDEN?.72:.55).add(0,kind()==Kind.ASTRAL_WARDEN?.42:.22,0);
   p.addDeltaMovement(push);p.hurtMarked=true;
  }
  playSound(switch(kind()){case FALLEN_KING->SoundEvents.WITHER_SKELETON_AMBIENT;case ROOT_MOTHER->SoundEvents.WARDEN_SNIFF;case FROST_TYRANT->SoundEvents.GLASS_BREAK;case INFERNAL_LORD->SoundEvents.BLAZE_SHOOT;case ASTRAL_WARDEN->SoundEvents.ELDER_GUARDIAN_CURSE;},1.7F,pitch());
  level().broadcastEntityEvent(this,(byte)62);
 }
 private void fx(net.minecraft.core.particles.ParticleOptions type,Player p){if(level() instanceof ServerLevel s)s.sendParticles(type,p.getX(),p.getY()+1,p.getZ(),32,.7,.8,.7,.08);}
 private Component line(String suffix){String id=switch(kind()){case FALLEN_KING->"fallen_king";case ROOT_MOTHER->"root_mother";case FROST_TYRANT->"frost_tyrant";case INFERNAL_LORD->"infernal_lord";case ASTRAL_WARDEN->"astral_warden";};return Component.translatable("dialogue.myinterestingworld."+id+"."+suffix);}
 private float pitch(){return switch(kind()){case ROOT_MOTHER->.58F;case FROST_TYRANT->.82F;case INFERNAL_LORD->.68F;case ASTRAL_WARDEN->.55F;default->.72F;};}
 @Override public void handleEntityEvent(byte id){super.handleEntityEvent(id);if(level().isClientSide&&(id==60||id==61||id==62)){if(id==60)level().playLocalSound(getX(),getY(),getZ(),BossVoiceSounds.voice(kind()),SoundSource.HOSTILE,2.5F,1.0F,false);VoidSorcererEntity.clientCinematicFrames=id==60?100:id==61?65:24;for(int i=0;i<24;i++)level().addParticle(id==62?ParticleTypes.CRIT:ParticleTypes.PORTAL,getX()+(random.nextDouble()-.5)*2.2,getY()+random.nextDouble()*2.4,getZ()+(random.nextDouble()-.5)*2.2,0,.08,0);}}
 @Override protected net.minecraft.sounds.SoundEvent getAmbientSound(){return switch(kind()){case ROOT_MOTHER->SoundEvents.WARDEN_AMBIENT;case FROST_TYRANT->SoundEvents.STRAY_AMBIENT;case INFERNAL_LORD->SoundEvents.BLAZE_AMBIENT;case ASTRAL_WARDEN->SoundEvents.ELDER_GUARDIAN_AMBIENT;default->SoundEvents.WITHER_SKELETON_AMBIENT;};}
 @Override protected net.minecraft.sounds.SoundEvent getHurtSound(DamageSource s){return SoundEvents.WARDEN_HURT;}
 @Override protected net.minecraft.sounds.SoundEvent getDeathSound(){return SoundEvents.WARDEN_DEATH;}
}