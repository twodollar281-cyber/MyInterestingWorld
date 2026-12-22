package com.myinterestingworld.worldgen.feature;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** A small, discoverable Overworld ruin containing a randomized explorer cache. */
public final class WayfarerShrineFeature extends Feature<NoneFeatureConfiguration> {
 public WayfarerShrineFeature(){super(NoneFeatureConfiguration.CODEC);}
 @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx){
  WorldGenLevel level=ctx.level();
  BlockPos p=level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG,ctx.origin());
  if(p.getY()<level.getMinBuildHeight()+8||p.getY()>level.getMaxBuildHeight()-10)return false;
  for(int x=-4;x<=4;x+=4)for(int z=-4;z<=4;z+=4){
   BlockPos ground=p.offset(x,-1,z);
   if(!level.getBlockState(ground).isSolid()||!level.getFluidState(ground).isEmpty())return false;
  }
  for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++)
   put(level,p.offset(x,-1,z),(Math.abs(x)==4||Math.abs(z)==4)?Blocks.MOSSY_STONE_BRICKS:Blocks.CRACKED_STONE_BRICKS);
  for(int[] c:new int[][]{{-3,-3},{3,-3},{-3,3},{3,3}}){
   for(int y=0;y<=3;y++)put(level,p.offset(c[0],y,c[1]),y==3?Blocks.CHISELED_STONE_BRICKS:Blocks.MOSSY_STONE_BRICK_WALL);
   put(level,p.offset(c[0],4,c[1]),Blocks.LANTERN);
  }
  for(int x=-2;x<=2;x++)if(x!=0){put(level,p.offset(x,2,-3),Blocks.STONE_BRICK_SLAB);put(level,p.offset(x,2,3),Blocks.STONE_BRICK_SLAB);}
  put(level,p,Blocks.CHISELED_STONE_BRICKS);
  put(level,p.above(),Blocks.AMETHYST_CLUSTER);
  BlockPos chestPos=p.offset(0,0,2);
  put(level,chestPos,Blocks.CHEST);
  if(level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest)
   chest.setLootTable(new ResourceLocation("myinterestingworld","chests/wayfarer_shrine"),level.getRandom().nextLong());
  return true;
 }
 private static void put(WorldGenLevel level,BlockPos pos,net.minecraft.world.level.block.Block block){
  if(!level.isOutsideBuildHeight(pos))level.setBlock(pos,block.defaultBlockState(),2);
 }
}