package com.myinterestingworld.quest;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.VoidSorcererEntity;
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

/** Persistent, per-player main adventure progression. */
@Mod.EventBusSubscriber(modid=MyInterestingWorld.MOD_ID,bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class QuestEvents {
 private static final String KEY="MyInterestingWorldQuest";
 private QuestEvents(){}
 public static int stage(Player player){return player.getPersistentData().getCompound(KEY).getInt("stage");}
 private static void setStage(Player player,int value){var data=player.getPersistentData().getCompound(KEY);data.putInt("stage",value);player.getPersistentData().put(KEY,data);}
 private static void say(Player player,String key){player.displayClientMessage(Component.translatable(key),false);}
 @SubscribeEvent public static void onVillagerTalk(PlayerInteractEvent.EntityInteract event){
  if(!(event.getTarget() instanceof Villager villager)||villager.getCustomName()==null)return;
  String name=villager.getCustomName().getString();
  if(!name.equals("Elder")&&!name.equals("Archivist")&&!name.equals("Scout")&&!name.equals("Herbalist"))return;
  event.setCanceled(true);
  Player player=event.getEntity();
  if(player.level().isClientSide)return;
  if(name.equals("Archivist")){say(player,"npc.myinterestingworld.archivist");return;}
  if(name.equals("Scout")){say(player,"npc.myinterestingworld.scout");return;}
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
 @SubscribeEvent public static void onBossKilled(LivingDeathEvent event){
  if(!(event.getSource().getEntity() instanceof Player player))return;
  LivingEntity dead=event.getEntity();int s=stage(player);
  if(s==2&&dead.getType()==ModEntities.VOID_SORCERER.get()){setStage(player,3);say(player,"quest.myinterestingworld.void_done");}
  else if(s==4&&dead.getType()==ModEntities.FALLEN_KING.get()){setStage(player,5);say(player,"quest.myinterestingworld.king_done");}
  else if(s==6&&dead.getType()==ModEntities.ROOT_MOTHER.get()){setStage(player,7);say(player,"quest.myinterestingworld.root_done");}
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