package com.myinterestingworld.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** A small enchanted hamlet with four named residents and a quest-giving Elder. */
public final class SettlerHamletFeature extends Feature<NoneFeatureConfiguration> {
 public SettlerHamletFeature(){super(NoneFeatureConfiguration.CODEC);}
 @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx){
  WorldGenLevel level=ctx.level();
  BlockPos p=level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG,ctx.origin());
  if(p.getY()<level.getMinBuildHeight()+8||p.getY()>level.getMaxBuildHeight()-12)return false;
  // A lantern-lit plaza and paths.
  for(int x=-5;x<=5;x++)for(int z=-5;z<=5;z++)floor(level,p.offset(x,0,z),((x+z)&1)==0?Blocks.MOSSY_COBBLESTONE:Blocks.COBBLESTONE);
  for(int i=-15;i<=15;i++){
   for(int x:new int[]{0,-1,1})floor(level,p.offset(x,0,i),Blocks.MOSSY_COBBLESTONE);
   for(int z:new int[]{0,-1,1})floor(level,p.offset(i,0,z),Blocks.MOSSY_COBBLESTONE);
  }
  hut(level,p.offset(-9,0,-9),Blocks.SPRUCE_PLANKS,Blocks.SPRUCE_LOG);
  hut(level,p.offset(9,0,-9),Blocks.OAK_PLANKS,Blocks.OAK_LOG);
  hut(level,p.offset(-9,0,9),Blocks.BIRCH_PLANKS,Blocks.BIRCH_LOG);
  hut(level,p.offset(9,0,9),Blocks.DARK_OAK_PLANKS,Blocks.DARK_OAK_LOG);
  // Central well, notice barrel and lantern pillars.
  for(int x=-2;x<=2;x++)for(int z=-2;z<=2;z++)if(Math.abs(x)==2||Math.abs(z)==2)put(level,p.offset(x,1,z),Blocks.COBBLESTONE_WALL);
  put(level,p.offset(0,1,0),Blocks.WATER);put(level,p.offset(0,2,0),Blocks.LANTERN);
  put(level,p.offset(3,1,0),Blocks.BARREL);put(level,p.offset(3,2,0),Blocks.OAK_SIGN);
  for(int[] q:new int[][]{{-5,-5},{5,-5},{-5,5},{5,5}}){put(level,p.offset(q[0],1,q[1]),Blocks.OAK_FENCE);put(level,p.offset(q[0],2,q[1]),Blocks.LANTERN);}
  // The Elder stands in the plaza; the other residents have useful professions.
  spawn(level,p.offset(0,1,-3),"Elder",VillagerProfession.CLERIC);
  spawn(level,p.offset(-9,1,-9),"Archivist",VillagerProfession.LIBRARIAN);
  spawn(level,p.offset(9,1,-9),"Scout",VillagerProfession.CARTOGRAPHER);
  spawn(level,p.offset(-9,1,9),"Herbalist",VillagerProfession.FARMER);
  return true;
 }
 private static void hut(WorldGenLevel l,BlockPos c,Block planks,Block log){
  for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++)floor(l,c.offset(x,0,z),Blocks.MOSSY_COBBLESTONE);
  for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++){
   if(Math.abs(x)==4||Math.abs(z)==4){
    for(int y=1;y<=3;y++){
     boolean corner=Math.abs(x)==4&&Math.abs(z)==4;
     boolean doorway=z==4&&x==0&&y<=2;
     if(!doorway)put(l,c.offset(x,y,z),corner?log:planks);
    }
   }
  }
  for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++)put(l,c.offset(x,4,z),planks);
  for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++)if(Math.abs(x)==3||Math.abs(z)==3)put(l,c.offset(x,5,z),Blocks.SPRUCE_SLAB);
  put(l,c.offset(-2,1,-2),Blocks.WHITE_BED);put(l,c.offset(2,1,-2),Blocks.BOOKSHELF);
  put(l,c.offset(-2,1,2),Blocks.BARREL);put(l,c.offset(-4,2,0),Blocks.GLASS_PANE);put(l,c.offset(4,2,0),Blocks.GLASS_PANE);
 }
 private static void spawn(WorldGenLevel level,BlockPos pos,String name,VillagerProfession profession){
  Villager villager=EntityType.VILLAGER.create(level.getLevel());
  if(villager==null)return;
  villager.moveTo(pos.getX()+.5,pos.getY(),pos.getZ()+.5,level.getRandom().nextFloat()*360,0);
  villager.setVillagerData(villager.getVillagerData().setProfession(profession));
  villager.setCustomName(Component.literal(name));villager.setCustomNameVisible(true);villager.setPersistenceRequired();
  level.getLevel().addFreshEntity(villager);
 }
 private static void floor(WorldGenLevel l,BlockPos p,Block b){if(!l.isOutsideBuildHeight(p))l.setBlock(p,b.defaultBlockState(),2);}
 private static void put(WorldGenLevel l,BlockPos p,Block b){put(l,p,b.defaultBlockState());}
 private static void put(WorldGenLevel l,BlockPos p,net.minecraft.world.level.block.state.BlockState state){
  if(!l.isOutsideBuildHeight(p)){var old=l.getBlockState(p);if(old.isAir()||old.canBeReplaced())l.setBlock(p,state,2);}
 }
}