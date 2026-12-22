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

/** A small abandoned travel camp that rewards players exploring the Overworld. */
public final class WandererCampFeature extends Feature<NoneFeatureConfiguration>{
 public WandererCampFeature(){super(NoneFeatureConfiguration.CODEC);}
 @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx){
  WorldGenLevel level=ctx.level();
  BlockPos p=level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG,ctx.origin());
  if(p.getY()<level.getMinBuildHeight()+8||p.getY()>level.getMaxBuildHeight()-8)return false;
  for(int x=-3;x<=3;x+=3)for(int z=-3;z<=3;z+=3){
   BlockPos g=p.offset(x,-1,z);
   if(!level.getBlockState(g).isSolid()||!level.getFluidState(g).isEmpty())return false;
  }
  // Flattened campsite, tent frame and canvas.
  for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++)
   put(level,p.offset(x,-1,z),(Math.abs(x)==3||Math.abs(z)==3)?Blocks.COBBLESTONE:Blocks.COARSE_DIRT);
  for(int x=-2;x<=2;x++){
   put(level,p.offset(x,0,-2),Blocks.SPRUCE_PLANKS);
   put(level,p.offset(x,0,2),Blocks.SPRUCE_PLANKS);
  }
  for(int z=-2;z<=2;z++){
   put(level,p.offset(-2,0,z),Blocks.SPRUCE_LOG);
   put(level,p.offset(2,0,z),Blocks.SPRUCE_LOG);
  }
  for(int x=-2;x<=2;x++)for(int z=-2;z<=2;z++)
   if(Math.abs(x)+Math.abs(z)<=3)put(level,p.offset(x,2,z),Blocks.WHITE_WOOL);
  put(level,p.offset(0,1,-2),Blocks.WHITE_WOOL);
  put(level,p.offset(0,0,0),Blocks.RED_BED);
  put(level,p.offset(3,0,0),Blocks.CAMPFIRE);
  put(level,p.offset(3,0,1),Blocks.CRAFTING_TABLE);
  put(level,p.offset(-3,0,0),Blocks.BARREL);
  put(level,p.offset(-3,0,1),Blocks.LANTERN);
  BlockPos chestPos=p.offset(0,0,3);
  put(level,chestPos,Blocks.CHEST);
  if(level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest)
   chest.setLootTable(new ResourceLocation("myinterestingworld","chests/wanderer_camp"),level.getRandom().nextLong());
  return true;
 }
 private static void put(WorldGenLevel level,BlockPos pos,net.minecraft.world.level.block.Block block){
  if(!level.isOutsideBuildHeight(pos))level.setBlock(pos,block.defaultBlockState(),2);
 }
}