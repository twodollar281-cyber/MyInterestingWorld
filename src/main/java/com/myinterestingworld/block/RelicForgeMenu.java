package com.myinterestingworld.block;

import com.myinterestingworld.registry.ModBlocks;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SmithingMenu;

/** Smithing UI whose validity check is bound to the Relic Forge block. */
public final class RelicForgeMenu extends SmithingMenu {
 private final ContainerLevelAccess access;
 public RelicForgeMenu(int id,Inventory inventory,ContainerLevelAccess access){
  super(id,inventory,access);
  this.access=access;
 }
 @Override
 public boolean stillValid(Player player){
  return stillValid(access,player,ModBlocks.RELIC_FORGE.get());
 }
}