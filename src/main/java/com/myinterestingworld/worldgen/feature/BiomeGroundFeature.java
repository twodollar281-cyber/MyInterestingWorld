package com.myinterestingworld.worldgen.feature;

import com.myinterestingworld.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class BiomeGroundFeature extends Feature<NoneFeatureConfiguration> {
 public BiomeGroundFeature(){super(NoneFeatureConfiguration.CODEC);}

 @Override
 public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context){
  WorldGenLevel level=context.level();
  BlockPos origin=context.origin();
  ResourceLocation biome=level.getBiome(origin).unwrapKey().map(key->key.location()).orElse(new ResourceLocation("minecraft","plains"));
  Block material=materialFor(biome);
  if(material==null)return false;

  int radius=11+context.random().nextInt(7);
  int changed=0;
  for(int dx=-radius;dx<=radius;dx++){
   for(int dz=-radius;dz<=radius;dz++){
    if(dx*dx+dz*dz>radius*radius)continue;
    BlockPos column=origin.offset(dx,0,dz);
    if(!level.getBiome(column).unwrapKey().map(key->key.location().equals(biome)).orElse(false))continue;

    BlockPos surface=level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG,column).below();
    for(int depth=0;depth<3;depth++){
     BlockPos soil=surface.below(depth);
     if(level.isOutsideBuildHeight(soil)||!isSoil(level,soil))break;
     level.setBlock(soil,material.defaultBlockState(),2);
     changed++;
    }

    Block deepRock=stoneFor(biome);
    for(int depth=3;depth<=8;depth++){
     BlockPos layer=surface.below(depth);
     if(level.isOutsideBuildHeight(layer))break;
     if(level.getBlockState(layer).is(Blocks.STONE)){
      level.setBlock(layer,deepRock.defaultBlockState(),2);
      changed++;
     } else if(!level.getBlockState(layer).is(Blocks.DEEPSLATE)) break;
    }
    BlockPos waterBase=level.getHeightmapPos(Heightmap.Types.OCEAN_FLOOR_WG,column);
    Block customWater=waterFor(biome);
    if(customWater!=null){
     for(int y=0;y<6;y++){
      BlockPos water=waterBase.above(y);
      if(level.getBlockState(water).is(Blocks.WATER)){
       level.setBlock(water,customWater.defaultBlockState(),2);
       changed++;
      }
     }
    }
   }
  }
  return changed>0;
 }

 private static boolean isSoil(WorldGenLevel level,BlockPos pos){
  return level.getBlockState(pos).is(Blocks.GRASS_BLOCK)
   ||level.getBlockState(pos).is(Blocks.DIRT)
   ||level.getBlockState(pos).is(Blocks.COARSE_DIRT)
   ||level.getBlockState(pos).is(Blocks.PODZOL);
 }

 private static Block waterFor(ResourceLocation biome){
  switch(biome.getPath()){
   case "enchanted_grove":return ModBlocks.ENCHANTED_WATER_BLOCK.get();
   case "crystal_highlands":return ModBlocks.CRYSTAL_WATER_BLOCK.get();
   case "shadowed_marsh":return ModBlocks.MARSH_WATER_BLOCK.get();
   case "umbral_wastes":return ModBlocks.UMBRAL_WATER_BLOCK.get();
   case "astral_gardens":return ModBlocks.ASTRAL_WATER_BLOCK.get();
   case "abandoned_carnival":return ModBlocks.CARNIVAL_WATER_BLOCK.get();
   default:return null;
  }
 }
 private static Block stoneFor(ResourceLocation biome){
  String id=biome.getPath();
  if(id.equals("enchanted_grove"))return ModBlocks.ENCHANTED_MOSS_STONE.get();
  if(id.equals("crystal_highlands"))return ModBlocks.CRYSTAL_DEEPSTONE.get();
  if(id.equals("shadowed_marsh"))return ModBlocks.MARSH_SILTSTONE.get();
  if(id.equals("umbral_wastes"))return ModBlocks.UMBRAL_BEDROCK.get();
  if(id.equals("astral_gardens"))return ModBlocks.ASTRAL_GEODE_STONE.get();
  return ModBlocks.CARNIVAL_COBBLE.get();
 }
 private static Block materialFor(ResourceLocation biome){
  String id=biome.getPath();
  if(id.equals("enchanted_grove"))return ModBlocks.ENCHANTED_MOSS_SOIL.get();
  if(id.equals("crystal_highlands"))return ModBlocks.CRYSTAL_CALCITE.get();
  if(id.equals("shadowed_marsh"))return ModBlocks.MARSH_MUD.get();
  if(id.equals("umbral_wastes"))return ModBlocks.UMBRAL_ASH.get();
  if(id.equals("astral_gardens"))return ModBlocks.ASTRAL_SOIL.get();
  if(id.equals("abandoned_carnival"))return ModBlocks.CARNIVAL_ROT.get();
  return null;
 }
}