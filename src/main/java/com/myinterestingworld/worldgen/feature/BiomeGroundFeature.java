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
 @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> c){
  WorldGenLevel l=c.level();BlockPos o=c.origin();
  ResourceLocation id=l.getBiome(o).unwrapKey().map(k->k.location()).orElse(new ResourceLocation("minecraft","plains"));
  Block m=material(id);if(m==null)return false;int r=5+c.random().nextInt(4),changed=0;
  for(int x=-r;x<=r;x++)for(int z=-r;z<=r;z++){
   if(x*x+z*z>r*r||c.random().nextFloat()>0.82F)continue;
   BlockPos p=l.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG,o.offset(x,0,z)).below();
   if(!l.isOutsideBuildHeight(p)&&(l.getBlockState(p).is(Blocks.GRASS_BLOCK)||l.getBlockState(p).is(Blocks.DIRT)||l.getBlockState(p).is(Blocks.COARSE_DIRT)||l.getBlockState(p).is(Blocks.PODZOL))){l.setBlock(p,m.defaultBlockState(),2);changed++;}
  }
  if(id.getPath().equals("shadowed_marsh")){
   for(int x=-r;x<=r;x++)for(int z=-r;z<=r;z++){
    if(x*x+z*z>r*r)continue;
    BlockPos waterBase=l.getHeightmapPos(Heightmap.Types.OCEAN_FLOOR_WG,o.offset(x,0,z));
    for(int y=0;y<6;y++){
     BlockPos wp=waterBase.above(y);
     if(l.getBlockState(wp).is(Blocks.WATER)){l.setBlock(wp,ModBlocks.MARSH_WATER_BLOCK.get().defaultBlockState(),2);changed++;}
    }
   }
  }
  return changed>0;
 }
 private static Block material(ResourceLocation id){String s=id.getPath();
  if(s.equals("enchanted_grove"))return ModBlocks.ENCHANTED_MOSS_SOIL.get();
  if(s.equals("crystal_highlands"))return ModBlocks.CRYSTAL_CALCITE.get();
  if(s.equals("shadowed_marsh"))return ModBlocks.MARSH_MUD.get();
  if(s.equals("umbral_wastes"))return ModBlocks.UMBRAL_ASH.get();
  if(s.equals("astral_gardens"))return ModBlocks.ASTRAL_SOIL.get();
  if(s.equals("abandoned_carnival"))return ModBlocks.CARNIVAL_ROT.get();return null;
 }
}