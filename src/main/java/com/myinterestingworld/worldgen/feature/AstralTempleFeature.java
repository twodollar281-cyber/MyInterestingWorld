package com.myinterestingworld.worldgen.feature;

import com.myinterestingworld.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** A rare floating-star temple ruin with sentinel spawners and a Warden altar. */
public final class AstralTempleFeature extends Feature<NoneFeatureConfiguration> {
 public AstralTempleFeature(){super(NoneFeatureConfiguration.CODEC);}
 @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx){
  WorldGenLevel level=ctx.level();BlockPos p=level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG,ctx.origin());
  if(p.getY()<level.getMinBuildHeight()+12||p.getY()>level.getMaxBuildHeight()-18)return false;
  // 25x25 star-shaped foundation and a raised central sanctum.
  for(int x=-12;x<=12;x++)for(int z=-12;z<=12;z++){
   if(x*x+z*z<=150)put(level,p.offset(x,-1,z),Blocks.PURPUR_BLOCK);
   if((Math.abs(x)==12&&Math.abs(z)<=3)||(Math.abs(z)==12&&Math.abs(x)<=3))for(int y=0;y<5;y++)put(level,p.offset(x,y,z),Blocks.PURPUR_PILLAR);
  }
  for(int x=-7;x<=7;x++)for(int z=-7;z<=7;z++)if(Math.abs(x)==7||Math.abs(z)==7)for(int y=0;y<7;y++)put(level,p.offset(x,y,z),y==6?Blocks.QUARTZ_BLOCK:Blocks.PURPUR_BRICKS);
  for(int x:new int[]{-6,6})for(int z:new int[]{-6,6})for(int y=0;y<11;y++)put(level,p.offset(x,y,z),y%3==0?Blocks.END_ROD:Blocks.PURPUR_PILLAR);
  // Four floating-looking crystal pylons around the altar.
  for(int x:new int[]{-10,10})for(int z:new int[]{-10,10}){
   for(int y=0;y<5;y++)put(level,p.offset(x,y,z),Blocks.AMETHYST_BLOCK);
   put(level,p.offset(x,5,z),Blocks.BEACON);
   put(level,p.offset(x,6,z),Blocks.END_ROD);
  }
  for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++)put(level,p.offset(x,0,z),Blocks.QUARTZ_BLOCK);
  for(int y=1;y<=4;y++)put(level,p.offset(0,y,0),y==4?Blocks.BEACON:Blocks.AMETHYST_BLOCK);
  put(level,p.offset(0,0,9),Blocks.CHEST);
  BlockEntity chest=level.getBlockEntity(p.offset(0,0,9));
  if(chest instanceof ChestBlockEntity c)c.setLootTable(new net.minecraft.resources.ResourceLocation("myinterestingworld","chests/astral_temple"),ctx.random().nextLong());
  put(level,p.offset(0,0,-9),Blocks.SPAWNER);
  BlockEntity bossSpawner=level.getBlockEntity(p.offset(0,0,-9));
  if(bossSpawner instanceof SpawnerBlockEntity s)s.setEntityId(ModEntities.ASTRAL_WARDEN.get(),ctx.random());
  for(int[] q:new int[][]{{-5,0,0},{5,0,0},{0,0,5},{0,0,-5}}){
   BlockPos sp=p.offset(q[0],q[1],q[2]);put(level,sp,Blocks.SPAWNER);
   BlockEntity be=level.getBlockEntity(sp);if(be instanceof SpawnerBlockEntity s)s.setEntityId(ModEntities.ASTRAL_SENTINEL.get(),ctx.random());
  }
  return true;
 }
 private static void put(WorldGenLevel l,BlockPos p,net.minecraft.world.level.block.Block b){if(!l.isOutsideBuildHeight(p)&&(l.getBlockState(p).isAir()||l.getBlockState(p).canBeReplaced()))l.setBlock(p,b.defaultBlockState(),2);}
}