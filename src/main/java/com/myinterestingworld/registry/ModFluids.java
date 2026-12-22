package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import java.util.function.Consumer;

public final class ModFluids {
 public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, MyInterestingWorld.MOD_ID);
 public static final DeferredRegister<net.minecraft.world.level.material.Fluid> FLUIDS = DeferredRegister.create(ForgeRegistries.FLUIDS, MyInterestingWorld.MOD_ID);
 public static final RegistryObject<FluidType> MARSH_WATER_TYPE = FLUID_TYPES.register("marsh_water", () -> new FluidType(FluidType.Properties.create().density(1000).viscosity(1000).temperature(285).canDrown(true).canSwim(true).canExtinguish(true).canHydrate(true).supportsBoating(true)) {
  @Override public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
   consumer.accept(new IClientFluidTypeExtensions() {
    @Override public ResourceLocation getStillTexture() { return new ResourceLocation("minecraft", "block/water_still"); }
    @Override public ResourceLocation getFlowingTexture() { return new ResourceLocation("minecraft", "block/water_flow"); }
    @Override public int getTintColor() { return 0xFF557B69; }
   });
  }
 });
 public static final RegistryObject<FlowingFluid> MARSH_WATER_SOURCE = FLUIDS.register("marsh_water", () -> new ForgeFlowingFluid.Source(MARSH_WATER_PROPERTIES));
 public static final RegistryObject<FlowingFluid> MARSH_WATER_FLOWING = FLUIDS.register("flowing_marsh_water", () -> new ForgeFlowingFluid.Flowing(MARSH_WATER_PROPERTIES));
 public static final ForgeFlowingFluid.Properties MARSH_WATER_PROPERTIES = new ForgeFlowingFluid.Properties(MARSH_WATER_TYPE, MARSH_WATER_SOURCE, MARSH_WATER_FLOWING).slopeFindDistance(4).levelDecreasePerBlock(1).tickRate(5).block(ModBlocks.MARSH_WATER_BLOCK).bucket(ModItems.MARSH_WATER_BUCKET);
 private ModFluids() {}
}