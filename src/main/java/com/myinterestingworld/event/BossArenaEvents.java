package com.myinterestingworld.event;
import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.DomainBossEntity;
import com.myinterestingworld.entity.VoidSorcererEntity;
import com.myinterestingworld.worldgen.BossArenaBuilder;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid=MyInterestingWorld.MOD_ID,bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class BossArenaEvents{
 @SubscribeEvent public static void onSpawn(MobSpawnEvent.FinalizeSpawn e){
  if(e.getEntity() instanceof DomainBossEntity d && d.kind()==DomainBossEntity.Kind.ASTRAL_WARDEN)return;
  if(!(e.getEntity() instanceof DomainBossEntity)&&!(e.getEntity() instanceof VoidSorcererEntity))return;
  if(!(e.getEntity().level() instanceof ServerLevel s))return;
  if(e.getEntity().getPersistentData().getBoolean("miw_arena_built"))return;
  e.getEntity().getPersistentData().putBoolean("miw_arena_built",true);BossArenaBuilder.build(s,e.getEntity());
 }
 private BossArenaEvents(){}
}