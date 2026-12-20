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
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.item.Items;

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
   case ASTRAL_WARDEN->{wall=Blocks.PURPUR_BLOCK.defaultBlockState();trim=Blocks.QUARTZ_BLOCK.defaultBlockState();floor=Blocks.PURPUR_BLOCK.defaultBlockState();accent=Blocks.AMETHYST_BLOCK.defaultBlockState();guard=ModEntities.ASTRAL_SENTINEL.get();name="entity.myinterestingworld.astral_warden";}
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
  // Give each lair a recognizable skyline and a more substantial approach.
  buildCornerTowers(level,c,wall,trim,accent);
  buildThroneRoof(level,c,wall,trim,accent);
  buildApproach(level,c,floor,trim,accent);
  buildDomainLandmarks(level,c,boss);
  // Room identity: each boss receives a different interior language and usable fixtures.
  decorateDomain(level,c,wall,trim,floor,accent,boss);
  // Armory racks and ritual altar props.
  for(int z=-4;z<=4;z+=2){put(level,c.offset(-24,1,z),accent);put(level,c.offset(-24,2,z),trim);}
  for(int x=-3;x<=3;x+=3){for(int y=1;y<=3;y++)put(level,c.offset(x,y,25),trim);put(level,c.offset(x,4,25),accent);}
  for(int y=1;y<=5;y++)put(level,c.offset(0,y,-2),y==5?accent:wall);
  // The side chambers are functional, not just empty shells.
  buildLibrary(level,c,wall,trim);
  buildVault(level,c,accent,trim);
  buildHiddenTrialVault(level,c,wall,trim,accent);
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

 private static void decorateDomain(ServerLevel l,BlockPos c,BlockState wall,BlockState trim,BlockState floor,BlockState accent,Entity boss){
  boolean root=boss instanceof DomainBossEntity d&&d.kind()==DomainBossEntity.Kind.ROOT_MOTHER;
  boolean frost=boss instanceof DomainBossEntity d&&d.kind()==DomainBossEntity.Kind.FROST_TYRANT;
  boolean infernal=boss instanceof DomainBossEntity d&&d.kind()==DomainBossEntity.Kind.INFERNAL_LORD;
  boolean voidBoss=boss instanceof VoidSorcererEntity;
  for(int x:new int[]{-4,4})for(int z:new int[]{-4,4}){
   put(l,c.offset(x,7,z),Blocks.CHAIN.defaultBlockState());
   put(l,c.offset(x,6,z),frost?Blocks.SOUL_LANTERN.defaultBlockState():Blocks.LANTERN.defaultBlockState());
  }
  BlockState throne=root?Blocks.MOSSY_STONE_BRICKS.defaultBlockState():frost?Blocks.BLUE_ICE.defaultBlockState():infernal?Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState():voidBoss?Blocks.OBSIDIAN.defaultBlockState():Blocks.DEEPSLATE_BRICKS.defaultBlockState();
  for(int y=1;y<=3;y++){put(l,c.offset(-2,y,-6),throne);put(l,c.offset(2,y,-6),throne);}
  put(l,c.offset(0,1,-6),throne);put(l,c.offset(0,2,-6),throne);
  put(l,c.offset(0,4,-6),root?Blocks.FLOWERING_AZALEA.defaultBlockState():frost?Blocks.PACKED_ICE.defaultBlockState():infernal?Blocks.MAGMA_BLOCK.defaultBlockState():voidBoss?Blocks.CRYING_OBSIDIAN.defaultBlockState():Blocks.GILDED_BLACKSTONE.defaultBlockState());
  if(root){
   for(int x:new int[]{-25,-21,21,25})for(int y=1;y<=4;y++)put(l,c.offset(x,y,0),Blocks.MOSS_BLOCK.defaultBlockState());
   put(l,c.offset(0,1,25),Blocks.BEEHIVE.defaultBlockState());
  }else if(frost){
   for(int x:new int[]{-24,-20,20,24})for(int y=1;y<=5;y++)put(l,c.offset(x,y,0),Blocks.PACKED_ICE.defaultBlockState());
   put(l,c.offset(0,1,25),Blocks.POWDER_SNOW.defaultBlockState());
  }else if(infernal){
   for(int x:new int[]{-25,-21,21,25}){put(l,c.offset(x,1,0),Blocks.MAGMA_BLOCK.defaultBlockState());put(l,c.offset(x,2,0),Blocks.CHAIN.defaultBlockState());put(l,c.offset(x,3,0),Blocks.LANTERN.defaultBlockState());}
   put(l,c.offset(-3,1,27),Blocks.BLAST_FURNACE.defaultBlockState());put(l,c.offset(0,1,27),Blocks.SMITHING_TABLE.defaultBlockState());put(l,c.offset(3,1,27),Blocks.ANVIL.defaultBlockState());
  }else if(voidBoss){
   for(int x:new int[]{-24,-20,20,24})for(int y=1;y<=5;y++)put(l,c.offset(x,y,0),Blocks.CRYING_OBSIDIAN.defaultBlockState());
   put(l,c.offset(0,1,25),Blocks.ENCHANTING_TABLE.defaultBlockState());
  }else{
   put(l,c.offset(-3,1,27),Blocks.GRINDSTONE.defaultBlockState());put(l,c.offset(0,1,27),Blocks.SMITHING_TABLE.defaultBlockState());put(l,c.offset(3,1,27),Blocks.ANVIL.defaultBlockState());
  }
  for(int x:new int[]{-25,-15,15,25}){put(l,c.offset(x,3,6),Blocks.SOUL_WALL_TORCH.defaultBlockState());put(l,c.offset(x,3,-6),Blocks.SOUL_WALL_TORCH.defaultBlockState());}
 }
 private static void buildLibrary(ServerLevel l,BlockPos c,BlockState wall,BlockState trim){
  for(int x:new int[]{-25,-21,21,25})for(int y=1;y<=4;y++)put(l,c.offset(x,y,4),Blocks.BOOKSHELF.defaultBlockState());
  for(int x:new int[]{-24,-22,22,24})put(l,c.offset(x,1,5),Blocks.LECTERN.defaultBlockState());
  put(l,c.offset(0,1,31),Blocks.ENCHANTING_TABLE.defaultBlockState());
  for(int x=-2;x<=2;x+=2)put(l,c.offset(x,1,32),Blocks.CHISELED_BOOKSHELF.defaultBlockState());
 }
 private static void buildVault(ServerLevel l,BlockPos c,BlockState accent,BlockState trim){
  for(int x=-3;x<=3;x++){put(l,c.offset(x,1,31),accent);put(l,c.offset(x,2,31),Blocks.GOLD_BLOCK.defaultBlockState());}
  for(int x:new int[]{-5,5})for(int y=1;y<=4;y++)put(l,c.offset(x,y,25),Blocks.IRON_BARS.defaultBlockState());
  put(l,c.offset(0,1,29),Blocks.CHEST.defaultBlockState());
  put(l,c.offset(-2,1,29),Blocks.BARREL.defaultBlockState());put(l,c.offset(2,1,29),Blocks.BARREL.defaultBlockState());
 }

 private static void buildCornerTowers(ServerLevel l,BlockPos c,BlockState wall,BlockState trim,BlockState accent){
  for(int x:new int[]{-35,35})for(int z:new int[]{-35,35}){
   for(int y=0;y<=15;y++)for(int dx=-3;dx<=3;dx++)for(int dz=-3;dz<=3;dz++){
    int edge=Math.max(Math.abs(dx),Math.abs(dz));
    if(edge==3)put(l,c.offset(x+dx,y,z+dz),y%4==0?trim:wall);
    else if(y==12&&edge<=2)put(l,c.offset(x+dx,y,z+dz),accent);
   }
   for(int dx=-4;dx<=4;dx++)for(int dz=-4;dz<=4;dz++){
    if(Math.max(Math.abs(dx),Math.abs(dz))==4){
     put(l,c.offset(x+dx,16,z+dz),trim);
     put(l,c.offset(x+dx,17,z+dz),accent);
    }
   }
   for(int y=1;y<=8;y+=3){
    put(l,c.offset(x,y,z-3),Blocks.GLASS_PANE.defaultBlockState());
    put(l,c.offset(x,y,z+3),Blocks.GLASS_PANE.defaultBlockState());
   }
   put(l,c.offset(x,14,z),Blocks.LANTERN.defaultBlockState());
  }
 }
 private static void buildThroneRoof(ServerLevel l,BlockPos c,BlockState wall,BlockState trim,BlockState accent){
  for(int layer=0;layer<5;layer++){
   int r=8-layer;
   for(int x=-r;x<=r;x++)for(int z=-r;z<=r;z++){
    if(Math.abs(x)==r||Math.abs(z)==r)put(l,c.offset(x,10+layer,z),layer==4?accent:trim);
   }
  }
  for(int y=9;y<=14;y++)put(l,c.offset(0,y,0),y%2==0?accent:wall);
  put(l,c.offset(0,15,0),Blocks.LANTERN.defaultBlockState());
 }
 private static void buildApproach(ServerLevel l,BlockPos c,BlockState floor,BlockState trim,BlockState accent){
  for(int z=-48;z<=-36;z++)for(int x=-4;x<=4;x++){
   put(l,c.offset(x,0,z),Math.abs(x)==4?trim:floor);
   if(Math.abs(x)==4)for(int y=1;y<=3;y++)put(l,c.offset(x,y,z),trim);
  }
  for(int x:new int[]{-3,3})for(int z=-46;z<=-38;z+=4){
   put(l,c.offset(x,1,z),accent);
   put(l,c.offset(x,2,z),Blocks.LANTERN.defaultBlockState());
  }
  for(int x=-2;x<=2;x++)put(l,c.offset(x,0,-36),trim);
 }
 private static void buildDomainLandmarks(ServerLevel l,BlockPos c,Entity boss){
  boolean root=boss instanceof DomainBossEntity d&&d.kind()==DomainBossEntity.Kind.ROOT_MOTHER;
  boolean frost=boss instanceof DomainBossEntity d&&d.kind()==DomainBossEntity.Kind.FROST_TYRANT;
  boolean infernal=boss instanceof DomainBossEntity d&&d.kind()==DomainBossEntity.Kind.INFERNAL_LORD;
  boolean astral=boss instanceof DomainBossEntity d&&d.kind()==DomainBossEntity.Kind.ASTRAL_WARDEN;
  boolean voidBoss=boss instanceof VoidSorcererEntity;
  if(root){
   for(int x:new int[]{-18,-9,9,18})for(int z:new int[]{-18,18}){
    for(int y=1;y<=9;y++)put(l,c.offset(x,y,z),y%3==0?Blocks.MOSSY_STONE_BRICKS.defaultBlockState():Blocks.OAK_LOG.defaultBlockState());
    put(l,c.offset(x,10,z),Blocks.OAK_LEAVES.defaultBlockState());
    put(l,c.offset(x,11,z),Blocks.FLOWERING_AZALEA.defaultBlockState());
   }
   for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++)if(Math.abs(x)==3||Math.abs(z)==3)put(l,c.offset(x,1,z),Blocks.MOSS_BLOCK.defaultBlockState());
   put(l,c.offset(0,2,0),Blocks.BEEHIVE.defaultBlockState());
   put(l,c.offset(0,3,0),Blocks.FLOWERING_AZALEA.defaultBlockState());
  }else if(frost){
   for(int x:new int[]{-18,-9,9,18})for(int z:new int[]{-18,18}){
    for(int y=1;y<=10;y++)put(l,c.offset(x,y,z),y%3==0?Blocks.BLUE_ICE.defaultBlockState():Blocks.PACKED_ICE.defaultBlockState());
    put(l,c.offset(x,11,z),Blocks.SNOW_BLOCK.defaultBlockState());
    put(l,c.offset(x,12,z),Blocks.PACKED_ICE.defaultBlockState());
   }
   for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++)if(Math.abs(x)==4||Math.abs(z)==4)put(l,c.offset(x,1,z),Blocks.BLUE_ICE.defaultBlockState());
   put(l,c.offset(0,2,0),Blocks.PACKED_ICE.defaultBlockState());
   put(l,c.offset(0,3,0),Blocks.SEA_LANTERN.defaultBlockState());
  }else if(infernal){
   for(int x:new int[]{-18,-9,9,18})for(int z:new int[]{-18,18}){
    for(int y=1;y<=11;y++)put(l,c.offset(x,y,z),y%3==0?Blocks.RED_NETHER_BRICKS.defaultBlockState():Blocks.NETHER_BRICKS.defaultBlockState());
    put(l,c.offset(x,12,z),Blocks.MAGMA_BLOCK.defaultBlockState());
    put(l,c.offset(x,13,z),Blocks.SOUL_LANTERN.defaultBlockState());
   }
   for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++)if(Math.abs(x)==4||Math.abs(z)==4)put(l,c.offset(x,1,z),Blocks.BLACKSTONE.defaultBlockState());
   put(l,c.offset(0,1,0),Blocks.MAGMA_BLOCK.defaultBlockState());
   put(l,c.offset(0,2,0),Blocks.CHAIN.defaultBlockState());
  }else if(astral){
   for(int x:new int[]{-18,-9,9,18})for(int z:new int[]{-18,18}){
    for(int y=1;y<=12;y++)put(l,c.offset(x,y,z),y%3==0?Blocks.QUARTZ_BLOCK.defaultBlockState():Blocks.PURPUR_BLOCK.defaultBlockState());
    put(l,c.offset(x,13,z),Blocks.AMETHYST_BLOCK.defaultBlockState());
   }
   for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++)if(Math.abs(x)==4||Math.abs(z)==4)put(l,c.offset(x,1,z),Blocks.PURPUR_PILLAR.defaultBlockState());
   put(l,c.offset(0,2,0),Blocks.BEACON.defaultBlockState());
  }else if(voidBoss){
   for(int x:new int[]{-18,-9,9,18})for(int z:new int[]{-18,18}){
    for(int y=1;y<=12;y++)put(l,c.offset(x,y,z),y%3==0?Blocks.CRYING_OBSIDIAN.defaultBlockState():Blocks.OBSIDIAN.defaultBlockState());
    put(l,c.offset(x,13,z),Blocks.SCULK.defaultBlockState());
   }
   for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++)if(Math.abs(x)==4||Math.abs(z)==4)put(l,c.offset(x,1,z),Blocks.DEEPSLATE_BRICKS.defaultBlockState());
   put(l,c.offset(0,2,0),Blocks.ENCHANTING_TABLE.defaultBlockState());
  }else{
   for(int x:new int[]{-18,-9,9,18})for(int z:new int[]{-18,18}){
    for(int y=1;y<=10;y++)put(l,c.offset(x,y,z),y%3==0?Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState():Blocks.DEEPSLATE_BRICKS.defaultBlockState());
    put(l,c.offset(x,11,z),Blocks.GILDED_BLACKSTONE.defaultBlockState());
   }
   put(l,c.offset(0,1,0),Blocks.GOLD_BLOCK.defaultBlockState());
  }
 }


 private static void buildHiddenTrialVault(ServerLevel l,BlockPos c,BlockState wall,BlockState trim,BlockState accent){
  // A concealed passage behind the east armory shelves leads to a compact trial chamber.
  for(int x=28;x<=33;x++)for(int z=-6;z<=6;z++){
   put(l,c.offset(x,0,z),Blocks.POLISHED_DEEPSLATE.defaultBlockState());
   if(x==28||x==33||z==-6||z==6){
    for(int y=1;y<=5;y++)put(l,c.offset(x,y,z),y==5?trim:wall);
   }
   put(l,c.offset(x,6,z),trim);
  }
  // The narrow entrance is hidden among the armory shelving.
  for(int y=1;y<=2;y++)l.setBlock(c.offset(28,y,0),Blocks.AIR.defaultBlockState(),Block.UPDATE_ALL);
  for(int z=-3;z<=3;z++)if(z!=0){
   l.setBlock(c.offset(27,1,z),Blocks.BOOKSHELF.defaultBlockState(),Block.UPDATE_ALL);
   if(z%2==0)l.setBlock(c.offset(27,2,z),Blocks.CHISELED_BOOKSHELF.defaultBlockState(),Block.UPDATE_ALL);
  }
  // A contained lava trench makes the cache a small traversal challenge.
  for(int z=-4;z<=4;z++){
   if(z==-3||z==0||z==3)put(l,c.offset(31,1,z),Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState());
   else l.setBlock(c.offset(31,1,z),Blocks.LAVA.defaultBlockState(),Block.UPDATE_ALL);
  }
  // Three rune pedestals and a distinct focal point mark the trial's safe route.
  for(int z:new int[]{-4,0,4}){
   put(l,c.offset(29,1,z),Blocks.PURPUR_PILLAR.defaultBlockState());
   put(l,c.offset(29,2,z),Blocks.AMETHYST_BLOCK.defaultBlockState());
   put(l,c.offset(30,3,z),Blocks.SOUL_LANTERN.defaultBlockState());
  }
  put(l,c.offset(32,1,0),Blocks.CHEST.defaultBlockState());
  var be=l.getBlockEntity(c.offset(32,1,0));
  if(be instanceof RandomizableContainerBlockEntity chest){
   chest.setLootTable(new net.minecraft.resources.ResourceLocation("myinterestingworld","chests/boss_cache"),l.random.nextLong());
  }
  put(l,c.offset(32,1,-3),Blocks.GOLD_BLOCK.defaultBlockState());
  put(l,c.offset(32,1,3),Blocks.GOLD_BLOCK.defaultBlockState());
 }

 private static void buildInteractiveGate(ServerLevel l,BlockPos c){
  put(l,c.offset(-8,1,2),Blocks.LEVER.defaultBlockState());
  put(l,c.offset(-9,1,2),Blocks.REDSTONE_WIRE.defaultBlockState());
  put(l,c.offset(-10,1,2),Blocks.REDSTONE_WIRE.defaultBlockState());
  put(l,c.offset(-11,1,2),Blocks.REDSTONE_LAMP.defaultBlockState());
  put(l,c.offset(8,1,2),Blocks.STONE_BUTTON.defaultBlockState());
  put(l,c.offset(9,1,2),Blocks.NOTE_BLOCK.defaultBlockState());
  put(l,c.offset(0,1,17),Blocks.STONE_PRESSURE_PLATE.defaultBlockState());
  put(l,c.offset(0,1,18),Blocks.REDSTONE_LAMP.defaultBlockState());
 }
}
