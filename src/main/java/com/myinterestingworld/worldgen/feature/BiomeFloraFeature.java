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
public final class BiomeFloraFeature extends Feature<NoneFeatureConfiguration>{
 public BiomeFloraFeature(){super(NoneFeatureConfiguration.CODEC);}
 @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx){
  WorldGenLevel level=ctx.level(); BlockPos origin=ctx.origin();
  ResourceLocation biome=level.getBiome(origin).unwrapKey().map(k->k.location()).orElse(new ResourceLocation("minecraft","plains"));
  Block plant=plantFor(biome),soil=soilFor(biome); if(plant==null)return false;
  int placed=0;
  for(int i=0;i<28;i++){
   BlockPos column=origin.offset(ctx.random().nextInt(17)-8,0,ctx.random().nextInt(17)-8);
   if(!level.getBiome(column).unwrapKey().map(k->k.location().equals(biome)).orElse(false))continue;
   BlockPos ground=level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG,column).below();
   if(!level.getBlockState(ground).is(soil))continue;
   BlockPos at=ground.above(); if(!level.getBlockState(at).isAir())continue;
   level.setBlock(at,plant.defaultBlockState(),2); placed++;
   if(ctx.random().nextFloat()<0.22F){
    BlockPos second=at.offset(ctx.random().nextInt(3)-1,0,ctx.random().nextInt(3)-1);
    if(level.getBlockState(second).isAir()&&level.getBlockState(second.below()).is(soil)){level.setBlock(second,plant.defaultBlockState(),2);placed++;}
   }
  }
  return placed>0;
 }
 private static Block plantFor(ResourceLocation id){
  switch(id.getPath()){
   case "enchanted_grove":return ModBlocks.MOON_BLOSSOM_PLANT.get();
   case "crystal_highlands":return ModBlocks.CRYSTAL_SPIRE_PLANT.get();
   case "shadowed_marsh":return ModBlocks.MARSH_REEDS.get();
   case "umbral_wastes":return ModBlocks.UMBRAL_THORN.get();
   case "astral_gardens":return ModBlocks.ASTRAL_BLOOM.get();
   case "abandoned_carnival":return ModBlocks.CARNIVAL_FUNGUS.get();
   default:return null;
  }
 }
 private static Block soilFor(ResourceLocation id){
  switch(id.getPath()){
   case "enchanted_grove":return ModBlocks.ENCHANTED_MOSS_SOIL.get();
   case "crystal_highlands":return ModBlocks.CRYSTAL_CALCITE.get();
   case "shadowed_marsh":return ModBlocks.MARSH_MUD.get();
   case "umbral_wastes":return ModBlocks.UMBRAL_ASH.get();
   case "astral_gardens":return ModBlocks.ASTRAL_SOIL.get();
   case "abandoned_carnival":return ModBlocks.CARNIVAL_ROT.get();
   default:return Blocks.DIRT;
  }
 }
}