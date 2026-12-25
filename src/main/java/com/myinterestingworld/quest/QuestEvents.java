package com.myinterestingworld.quest;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.registry.ModEntities;
import com.myinterestingworld.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Persistent, per-player main story and Scout side-adventure progression. */
@Mod.EventBusSubscriber(modid=MyInterestingWorld.MOD_ID,bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class QuestEvents {
 private static final String KEY="MyInterestingWorldQuest";
 private static final String SIDE_KEY="MyInterestingWorldScoutQuest";
 private QuestEvents(){}
 public static int stage(Player player){return player.getPersistentData().getCompound(KEY).getInt("stage");}
 public static int scoutStage(Player player){return player.getPersistentData().getCompound(SIDE_KEY).getInt("stage");}
 private static void setStage(Player player,int value){var data=player.getPersistentData().getCompound(KEY);data.putInt("stage",value);player.getPersistentData().put(KEY,data);}
 private static void setScoutStage(Player player,int value){var data=player.getPersistentData().getCompound(SIDE_KEY);data.putInt("stage",value);player.getPersistentData().put(SIDE_KEY,data);}
 private static void say(Player player,String key){player.displayClientMessage(Component.translatable(key),false);}
 @SubscribeEvent public static void onVillagerTalk(PlayerInteractEvent.EntityInteract event){
  if(!(event.getTarget() instanceof Villager villager)||villager.getCustomName()==null)return;
  String name=villager.getCustomName().getString();
  if(!name.equals("Elder")&&!name.equals("Archivist")&&!name.equals("Scout")&&!name.equals("Herbalist"))return;
  event.setCanceled(true);
  Player player=event.getEntity();
  if(player.level().isClientSide)return;
  if(name.equals("Archivist")){say(player,"npc.myinterestingworld.archivist");return;}
  if(name.equals("Scout")){talkToScout(player);return;}
  if(name.equals("Herbalist")){say(player,"npc.myinterestingworld.herbalist");return;}
  int s=stage(player);
  if(s==0){setStage(player,1);say(player,"quest.myinterestingworld.start");return;}
  if(s==1){
   if(remove(player,ModItems.ARCANE_CRYSTAL.get(),5)){setStage(player,2);say(player,"quest.myinterestingworld.crystals_done");}
   else say(player,"quest.myinterestingworld.need_crystals");
   return;
  }
  if(s==3){setStage(player,4);say(player,"quest.myinterestingworld.fallen_king_task");return;}
  if(s==5){setStage(player,6);say(player,"quest.myinterestingworld.root_mother_task");return;}
  if(s==7){
   setStage(player,8);
   player.addItem(new ItemStack(ModItems.NATURE_FOCUS.get()));
   player.addItem(new ItemStack(ModItems.CRYSTAL_SHARD.get(),4));
   say(player,"quest.myinterestingworld.complete");return;
  }
  say(player,"quest.myinterestingworld.journal.stage_"+s);
 }
 private static void talkToScout(Player player) {
  int s=scoutStage(player);
  if(s==0){setScoutStage(player,1);say(player,"quest.myinterestingworld.scout_offer");}
  else if(s==1){
   if(remove(player,ModItems.FROSTITE_CRYSTAL.get(),3)){setScoutStage(player,2);say(player,"quest.myinterestingworld.scout_crystals_done");}
   else say(player,"quest.myinterestingworld.scout_need_crystals");
  } else if(s==2) say(player,"quest.myinterestingworld.scout_hunt");
  else if(s==3){
   setScoutStage(player,4);
   player.addItem(new ItemStack(ModItems.FROST_FOCUS.get()));
   player.addItem(new ItemStack(ModItems.FROSTFALL.get()));
   player.addItem(new ItemStack(ModItems.FROST_ESSENCE.get(),2));
   say(player,"quest.myinterestingworld.scout_reward");
  } else say(player,"quest.myinterestingworld.scout_complete");
 }
 @SubscribeEvent public static void onBossKilled(LivingDeathEvent event){
  if(!(event.getSource().getEntity() instanceof Player player))return;
  LivingEntity dead=event.getEntity();int s=stage(player);
  if(s==2&&dead.getType()==ModEntities.VOID_SORCERER.get()){setStage(player,3);say(player,"quest.myinterestingworld.void_done");}
  else if(s==4&&dead.getType()==ModEntities.FALLEN_KING.get()){setStage(player,5);say(player,"quest.myinterestingworld.king_done");}
  else if(s==6&&dead.getType()==ModEntities.ROOT_MOTHER.get()){setStage(player,7);say(player,"quest.myinterestingworld.root_done");}
  if(scoutStage(player)==2&&dead.getType()==ModEntities.FROST_TYRANT.get()){
   setScoutStage(player,3);say(player,"quest.myinterestingworld.scout_boss_done");
  }
 }
 private static boolean remove(Player player,Item item,int amount){
  int total=0;
  for(int i=0;i<player.getInventory().getContainerSize();i++){ItemStack stack=player.getInventory().getItem(i);if(stack.is(item))total+=stack.getCount();}
  if(total<amount)return false;
  int remaining=amount;
  for(int i=0;i<player.getInventory().getContainerSize()&&remaining>0;i++){
   ItemStack stack=player.getInventory().getItem(i);
   if(stack.is(item)){int take=Math.min(remaining,stack.getCount());stack.shrink(take);remaining-=take;}
  }
  return true;
 }
}