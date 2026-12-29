package com.myinterestingworld.item;
import com.myinterestingworld.quest.QuestEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
public final class QuestJournalItem extends Item {
 public QuestJournalItem(Properties properties){super(properties);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  if(!level.isClientSide){
   player.displayClientMessage(Component.translatable("quest.myinterestingworld.journal.stage_"+QuestEvents.stage(player)),false);
   player.displayClientMessage(Component.translatable("quest.myinterestingworld.journal.scout_"+QuestEvents.scoutStage(player)),false);
  }
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide);
 }
}