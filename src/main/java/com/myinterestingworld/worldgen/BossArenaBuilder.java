package com.myinterestingworld.worldgen;
import com.myinterestingworld.entity.DomainBossEntity;
import com.myinterestingworld.entity.VoidSorcererEntity;
import com.myinterestingworld.registry.ModEntities;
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

/** Builds a themed multi-room citadel around the boss' spawn point. */
public final class BossArenaBuilder {
 private BossArenaBuilder(){}
 public static void build(ServerLevel level,Entity boss){
  BlockPos c=boss.blockPosition();
  BlockState wall=Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(),trim=Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState(),floor=Blocks.POLISHED_BLACKSTONE.defaultBlockState(),accent=Blocks.CRYING_OBSIDIAN.defaultBlockState();
  EntityType<? extends Mob> guard=ModEntities.KING_GUARDIAN.get();String name="entity.myinterestingworld.fallen_king";
  if(boss instanceof DomainBossEntity d)switch(d.kind()){
   case ROOT_MOTHER->{wall=Blocks.MOSSY_STONE_BRICKS.defaultBlockState();trim=Blocks.MOSS_BLOCK.defaultBlockState();floor=Blocks.MOSSY_COBBLESTONE.defaultBlockState();accent=Blocks.OAK_LOG.defaultBlockState();guard=ModEntities.ROOT_GUARDIAN.get();name="entity.myinterestingworld.root_mother";}
   case FROST_TYRANT->{wall=Blocks.PACKED_ICE.defaultBlockState();trim=Blocks.BLUE_ICE.defaultBlockState();floor=Blocks.SNOW_BLOCK.defaultBlockState();accent=Blocks.PACKED_ICE.defaultBlockState();guard=ModEntities.FROST_GUARDIAN.get();name="entity.myinterestingworld.frost_tyrant";}
   case INFERNAL_LORD->{wall=Blocks.NETHER_BRICKS.defaultBlockState();trim=Blocks.RED_NETHER_BRICKS.defaultBlockState();floor=Blocks.BLACKSTONE.defaultBlockState();accent=Blocks.MAGMA_BLOCK.defaultBlockState();guard=ModEntities.INFERNAL_GUARDIAN.get();name="entity.myinterestingworld.infernal_lord";}
   default->{}
  }
  if(boss instanceof VoidSorcererEntity){wall=Blocks.OBSIDIAN.defaultBlockState();trim=Blocks.CRYING_OBSIDIAN.defaultBlockState();floor=Blocks.DEEPSLATE_BRICKS.defaultBlockState();accent=Blocks.SCULK.defaultBlockState();guard=ModEntities.KING_GUARDIAN.get();name="entity.myinterestingworld.void_sorcerer";}
  // Outer fortress ring, towers, parapets and a ceremonial gate.
  int radius=35;
  for(int x=-radius;x<=radius;x++)for(int z=-radius;z<=radius;z++){
   boolean edge=Math.abs(x)==radius||Math.abs(z)==radius;
   if(edge&&!(z==-radius&&Math.abs(x)<=2))for(int y=0;y<7;y++)put(level,c.offset(x,y,z),y==0||y==6?trim:wall);
   if(Math.abs(x)==radius&&Math.abs(z)==radius){for(int y=0;y<13;y++)put(level,c.offset(x,y,z),y%3==0?accent:wall);put(level,c.offset(x,13,z),trim);}
  }
  // Main throne hall: raised dais, pillars, roof ribs and a central aisle.
  room(level,c,wall,trim,floor,accent,-8,8,-8,8,0,8);
  for(int x:new int[]{-6,6})for(int z:new int[]{-6,6}){for(int y=1;y<10;y++)put(level,c.offset(x,y,z),y%3==0?accent:trim);put(level,c.offset(x,10,z),accent);}
  for(int x=-5;x<=5;x++)for(int z=-5;z<=5;z++)if((x*x+z*z)%5==0)put(level,c.offset(x,0,z),accent);
  for(int y=1;y<=4;y++)put(level,c.offset(0,y,5),wall);
  for(int y=1;y<=5;y++){put(level,c.offset(-2,y,-7),trim);put(level,c.offset(2,y,-7),trim);}
  // Three side chambers: armory, ritual chamber and treasure/altar vault.
  room(level,c,wall,trim,floor,accent,-27,-13,-7,7,0,6);
  room(level,c,wall,trim,floor,accent,13,27,-7,7,0,6);
  room(level,c,wall,trim,floor,accent,-7,7,19,33,0,6);
  // Corridors connect every room to the throne hall.
  corridor(level,c,wall,trim,-13,-8,0,0);corridor(level,c,wall,trim,8,13,0,0);corridor(level,c,wall,trim,0,0,8,19);corridor(level,c,wall,trim,0,0,-8,-35);
  doorway(level,c.offset(-8,0,0),true);doorway(level,c.offset(8,0,0),true);doorway(level,c.offset(0,0,8),false);doorway(level,c.offset(-13,0,0),true);doorway(level,c.offset(13,0,0),true);doorway(level,c.offset(0,0,19),false);doorway(level,c.offset(0,0,-35),false);
  // Room identity: each boss receives a different interior language and usable fixtures.
  decorateDomain(level,c,wall,trim,floor,accent,boss);
  // Armory racks and ritual altar props.
  for(int z=-4;z<=4;z+=2){put(level,c.offset(-24,1,z),accent);put(level,c.offset(-24,2,z),trim);}
  for(int x=-3;x<=3;x+=3){for(int y=1;y<=3;y++)put(level,c.offset(x,y,25),trim);put(level,c.offset(x,4,25),accent);}
  for(int y=1;y<=5;y++)put(level,c.offset(0,y,-2),y==5?accent:wall);
  // The side chambers are functional, not just empty shells.
  buildLibrary(level,c,wall,trim);
  buildVault(level,c,accent,trim);
  buildInteractiveGate(level,c);
  boss.setCustomName(Component.translatable(name));boss.setCustomNameVisible(true);boss.playSound(SoundEvents.ENDER_DRAGON_GROWL,2,.6F);
  // Each domain has four elite sentries stationed around the inner hall.
  for(int i=0;i<4;i++){double a=Math.PI*2*i/4;Mob m=guard.create(level);if(m!=null){m.moveTo(c.getX()+Math.cos(a)*11+.5,c.getY(),c.getZ()+Math.sin(a)*11+.5,(float)(a*180/Math.PI),0);m.setCustomName(Component.translatable("entity.myinterestingworld.citadel_guardian"));m.setPersistenceRequired();m.finalizeSpawn(level,level.getCurrentDifficultyAt(c),net.minecraft.world.entity.MobSpawnType.EVENT,null,null);level.addFreshEntity(m);}}
 }
 private static void room(ServerLevel l,BlockPos c,BlockState wall,BlockState trim,BlockState floor,BlockState accent,int x1,int x2,int z1,int z2,int y1,int y2){
  for(int x=x1;x<=x2;x++)for(int z=z1;z<=z2;z++){put(l,c.offset(x,y1,z),floor);if(x==x1||x==x2||z==z1||z==z2)for(int y=y1+1;y<=y2;y++)put(l,c.offset(x,y,z),y==y2?trim:wall);}
  for(int x=x1+2;x<x2;x+=4)for(int z=z1+2;z<z2;z+=4){for(int y=y1+1;y<y2;y++)put(l,c.offset(x,y,z),accent);put(l,c.offset(x,y2,z),trim);}
  for(int x=x1+1;x<x2;x++)put(l,c.offset(x,y2+1,z1),trim);
 }
 private static void corridor(ServerLevel l,BlockPos c,BlockState wall,BlockState trim,int x1,int x2,int z1,int z2){
  int steps=Math.max(Math.abs(x2-x1),Math.abs(z2-z1));
  for(int i=0;i<=steps;i++){
   int x=x1+Integer.signum(x2-x1)*Math.min(i,Math.abs(x2-x1));
   int z=z1+Integer.signum(z2-z1)*Math.min(i,Math.abs(z2-z1));
   put(l,c.offset(x,0,z),trim);
   for(int y=1;y<=3;y++)l.setBlock(c.offset(x,y,z),Blocks.AIR.defaultBlockState(),Block.UPDATE_ALL);
   for(int y=1;y<=4;y++){
    if(x2!=x1){put(l,c.offset(x,y,z-2),wall);put(l,c.offset(x,y,z+2),wall);}
    else{put(l,c.offset(x-2,y,z),wall);put(l,c.offset(x+2,y,z),wall);}
   }
  }
 }
 private static void doorway(ServerLevel l,BlockPos p,boolean alongX){for(int dx=-1;dx<=1;dx++)for(int y=1;y<=3;y++)for(int dz=-1;dz<=1;dz++){if(alongX&&dz!=0)continue;if(!alongX&&dx!=0)continue;l.setBlock(p.offset(dx,y,dz),Blocks.AIR.defaultBlockState(),Block.UPDATE_ALL);}}
 private static void put(ServerLevel l,BlockPos p,BlockState s){if(!l.isOutsideBuildHeight(p)){BlockState old=l.getBlockState(p);if(old.isAir()||old.canBeReplaced())l.setBlock(p,s,Block.UPDATE_ALL);}}
}
