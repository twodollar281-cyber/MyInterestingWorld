package com.myinterestingworld.item;

import com.myinterestingworld.registry.ModItems;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
public class ArcaneBraceletItem extends Item {
 public ArcaneBraceletItem(){super(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC));}
 public static boolean isWorn(Player player){return player.getOffhandItem().is(ModItems.ARCANE_BRACELET.get());}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  if(!level.isClientSide&&!player.getCooldowns().isOnCooldown(this)){
   player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION,160,1));
   player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST,120,0));
   player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,160,1));
   for(LivingEntity target:level.getEntitiesOfClass(LivingEntity.class,player.getBoundingBox().inflate(6.0D),entity->entity instanceof Monster&&entity.isAlive())){
    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,100,1));
    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,100,0));
   }
   player.getCooldowns().addCooldown(this,600);
  }
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide);
 }
}