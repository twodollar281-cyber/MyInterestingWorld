package com.myinterestingworld.worldgen;
import com.myinterestingworld.entity.DomainBossEntity;
import com.myinterestingworld.entity.VoidSorcererEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
public final class BossArenaBuilder{
 private BossArenaBuilder(){}
 public static void build(ServerLevel level,Entity boss){
  BlockPos c=boss.blockPosition();BlockState wall=Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(),trim=Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState(),floor=Blocks.POLISHED_BLACKSTONE.defaultBlockState(),accent=Blocks.CRYING_OBSIDIAN.defaultBlockState();
  EntityType<? extends Mob> guard=EntityType.WITHER_SKELETON;String name="entity.myinterestingworld.fallen_king";
  if(boss instanceof DomainBossEntity d)switch(d.kind()){
   case ROOT_MOTHER->{wall=Blocks.MOSSY_STONE_BRICKS.defaultBlockState();trim=Blocks.MOSS_BLOCK.defaultBlockState();floor=Blocks.MOSSY_COBBLESTONE.defaultBlockState();accent=Blocks.OAK_LOG.defaultBlockState();guard=EntityType.VINDICATOR;name="entity.myinterestingworld.root_mother";}
   case FROST_TYRANT->{wall=Blocks.PACKED_ICE.defaultBlockState();trim=Blocks.BLUE_ICE.defaultBlockState();floor=Blocks.SNOW_BLOCK.defaultBlockState();accent=Blocks.PACKED_ICE.defaultBlockState();guard=EntityType.STRAY;name="entity.myinterestingworld.frost_tyrant";}
   case INFERNAL_LORD->{wall=Blocks.NETHER_BRICKS.defaultBlockState();trim=Blocks.RED_NETHER_BRICKS.defaultBlockState();floor=Blocks.BLACKSTONE.defaultBlockState();accent=Blocks.MAGMA_BLOCK.defaultBlockState();guard=EntityType.PIGLIN_BRUTE;name="entity.myinterestingworld.infernal_lord";}
   default->{guard=EntityType.WITHER_SKELETON;}
  }
  if(boss instanceof VoidSorcererEntity){wall=Blocks.OBSIDIAN.defaultBlockState();trim=Blocks.CRYING_OBSIDIAN.defaultBlockState();floor=Blocks.DEEPSLATE_BRICKS.defaultBlockState();accent=Blocks.SCULK.defaultBlockState();guard=EntityType.ENDERMAN;name="entity.myinterestingworld.void_sorcerer";}
  int r=13;
  for(int x=-r;x<=r;x++)for(int z=-r;z<=r;z++){
   boolean edge=Math.abs(x)==r||Math.abs(z)==r,corner=Math.abs(x)==r&&Math.abs(z)==r,gate=z==-r&&Math.abs(x)<=2;
   if(edge&&!gate)for(int y=0;y<5;y++)put(level,c.offset(x,y,z),y==0||y==4?trim:wall);
   if(corner){for(int y=0;y<11;y++)put(level,c.offset(x,y,z),y%3==0?accent:wall);put(level,c.offset(x,11,z),trim);}
  }
  for(int x=-5;x<=5;x++)for(int z=-5;z<=5;z++)if(x*x+z*z<=25&&(x*x+z*z)%4==0)put(level,c.offset(x,0,z),floor);
  for(int y=0;y<4;y++)put(level,c.offset(0,y,0),y==3?accent:wall);put(level,c.offset(0,4,0),trim);
  boss.setCustomName(Component.translatable(name));boss.setCustomNameVisible(true);boss.playSound(SoundEvents.ENDER_DRAGON_GROWL,2,.6F);
  for(int i=0;i<4;i++){double a=Math.PI*2*i/4;Mob m=guard.create(level).orElse(null);if(m!=null){m.moveTo(c.getX()+Math.cos(a)*9+.5,c.getY(),c.getZ()+Math.sin(a)*9+.5,(float)(a*180/Math.PI),0);m.setCustomName(Component.translatable("entity.myinterestingworld.citadel_guardian"));m.setPersistenceRequired();m.finalizeSpawn(level,level.getCurrentDifficultyAt(c),net.minecraft.world.entity.MobSpawnType.EVENT,null,null);level.addFreshEntity(m);}}
 }
 private static void put(ServerLevel l,BlockPos p,BlockState s){if(!l.isOutsideBuildHeight(p)){BlockState old=l.getBlockState(p);if(old.isAir()||old.canBeReplaced())l.setBlock(p,s,Block.UPDATE_ALL);}}
}