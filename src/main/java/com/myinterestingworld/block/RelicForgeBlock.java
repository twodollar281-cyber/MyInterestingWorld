package com.myinterestingworld.block;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * A dedicated relic smithing station. Unlike a crafting table, it only accepts
 * smithing-transform recipes, so advanced equipment follows the Netherite-template
 * progression instead of being assembled from a flat crafting recipe.
 */
public class RelicForgeBlock extends Block {
 public RelicForgeBlock(){
  super(BlockBehaviour.Properties.of().strength(4.0F,8.0F).requiresCorrectToolForDrops().lightLevel(s->5));
 }
 @Override public InteractionResult use(BlockState state,Level level,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){
  if(!level.isClientSide && hand==InteractionHand.MAIN_HAND){
   player.openMenu(new SimpleMenuProvider(
    (id,inventory,user)->new RelicForgeMenu(id,inventory,ContainerLevelAccess.create(level,pos)),
    Component.translatable("container.myinterestingworld.relic_forge")
   ));
  }
  return InteractionResult.sidedSuccess(level.isClientSide);
 }
}