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

/** A rare abandoned ranger lookout, built from spruce and stone with a supply chest. */
public final class RangerWatchtowerFeature extends Feature<NoneFeatureConfiguration>{
 public RangerWatchtowerFeature(){super(NoneFeatureConfiguration.CODEC);}
 @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx){
  WorldGenLevel level=ctx.level();
  BlockPos p=level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG,ctx.origin());
  if(p.getY()<level.getMinBuildHeight()+10||p.getY()>level.getMaxBuildHeight()-14)return false;
  for(int x=-3;x<=3;x+=3)for(int z=-3;z<=3;z+=3){
   BlockPos g=p.offset(x,-1,z);
   if(!level.getBlockState(g).isSolid()||!level.getFluidState(g).isEmpty())return false;
  }
  for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++)put(level,p.offset(x,-1,z),Blocks.COBBLESTONE);
  // Four sturdy supports and a raised lookout deck.
  for(int[] c:new int[][]{{-2,-2},{2,-2},{-2,2},{2,2}}){
   for(int y=0;y<=7;y++)put(level,p.offset(c[0],y,c[1]),Blocks.SPRUCE_LOG);
   put(level,p.offset(c[0],8,c[1]),Blocks.SPRUCE_FENCE);
  }
  for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++){
   put(level,p.offset(x,6,z),Blocks.SPRUCE_PLANKS);
   if(Math.abs(x)==3||Math.abs(z)==3)put(level,p.offset(x,7,z),Blocks.SPRUCE_FENCE);
  }
  for(int x=-1;x<=1;x++)for(int z=-1;z<=1;z++)put(level,p.offset(x,7,z),Blocks.AIR);
  // Ground camp, supplies and a warm beacon make the site readable from afar.
  put(level,p.offset(0,0,0),Blocks.CAMPFIRE);
  put(level,p.offset(1,0,0),Blocks.BARREL);
  put(level,p.offset(-1,0,0),Blocks.HAY_BLOCK);
  BlockPos chestPos=p.offset(0,0,2);
  put(level,chestPos,Blocks.CHEST);
  if(level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest)
   chest.setLootTable(new ResourceLocation("myinterestingworld","chests/ranger_watchtower"),level.getRandom().nextLong());
  put(level,p.offset(0,1,-2),Blocks.LANTERN);
  return true;
 }
 private static void put(WorldGenLevel level,BlockPos pos,net.minecraft.world.level.block.Block block){
  if(!level.isOutsideBuildHeight(pos))level.setBlock(pos,block.defaultBlockState(),2);
 }
}