package com.myinterestingworld;
import com.myinterestingworld.registry.ModBlocks;
import com.myinterestingworld.registry.ModFluids;
import com.myinterestingworld.registry.ModEntities;
import com.myinterestingworld.registry.ModItems;
import com.myinterestingworld.registry.ModFeatures;
import com.myinterestingworld.registry.ModSounds;
import com.myinterestingworld.network.ManaNetwork;
import com.myinterestingworld.worldgen.MyWorldRegion;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import terrablender.api.Regions;
@Mod(MyInterestingWorld.MOD_ID)
public final class MyInterestingWorld {
 public static final String MOD_ID="myinterestingworld";
 public MyInterestingWorld(){
  ManaNetwork.register();
  IEventBus bus=FMLJavaModLoadingContext.get().getModEventBus();
  ModBlocks.BLOCKS.register(bus);ModItems.ITEMS.register(bus);ModFluids.FLUID_TYPES.register(bus);ModFluids.FLUIDS.register(bus);ModEntities.ENTITY_TYPES.register(bus);ModFeatures.FEATURES.register(bus);ModSounds.SOUNDS.register(bus);
  bus.addListener(this::commonSetup);
 }
 private void commonSetup(final FMLCommonSetupEvent event){event.enqueueWork(()->Regions.register(new MyWorldRegion(new ResourceLocation(MOD_ID,"overworld"),3)));}
}