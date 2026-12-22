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
 public static final RegistryObject<FlowingFluid> MARSH_WATER_SOURCE = FLUIDS.register("marsh_water", () -> new ForgeFlowingFluid.Source(createProperties()));
 public static final RegistryObject<FlowingFluid> MARSH_WATER_FLOWING = FLUIDS.register("flowing_marsh_water", () -> new ForgeFlowingFluid.Flowing(createProperties()));
 private static ForgeFlowingFluid.Properties createProperties() { return new ForgeFlowingFluid.Properties(MARSH_WATER_TYPE, MARSH_WATER_SOURCE, MARSH_WATER_FLOWING).slopeFindDistance(4).levelDecreasePerBlock(1).tickRate(5).block(ModBlocks.MARSH_WATER_BLOCK).bucket(ModItems.MARSH_WATER_BUCKET); }

 public static final RegistryObject<FluidType> ENCHANTED_WATER_TYPE = type("enchanted_water",0xFF70CDA8,292);
 public static final RegistryObject<FlowingFluid> ENCHANTED_WATER_SOURCE = FLUIDS.register("enchanted_water", () -> new ForgeFlowingFluid.Source(properties(ENCHANTED_WATER_TYPE, ModFluids.ENCHANTED_WATER_SOURCE, ModFluids.ENCHANTED_WATER_FLOWING, ModBlocks.ENCHANTED_WATER_BLOCK, ModItems.ENCHANTED_WATER_BUCKET)));
 public static final RegistryObject<FlowingFluid> ENCHANTED_WATER_FLOWING = FLUIDS.register("flowing_enchanted_water", () -> new ForgeFlowingFluid.Flowing(properties(ENCHANTED_WATER_TYPE, ModFluids.ENCHANTED_WATER_SOURCE, ModFluids.ENCHANTED_WATER_FLOWING, ModBlocks.ENCHANTED_WATER_BLOCK, ModItems.ENCHANTED_WATER_BUCKET)));
 public static final RegistryObject<FluidType> CRYSTAL_WATER_TYPE = type("crystal_water",0xFF80D9F5,276);
 public static final RegistryObject<FlowingFluid> CRYSTAL_WATER_SOURCE = FLUIDS.register("crystal_water", () -> new ForgeFlowingFluid.Source(properties(CRYSTAL_WATER_TYPE, ModFluids.CRYSTAL_WATER_SOURCE, ModFluids.CRYSTAL_WATER_FLOWING, ModBlocks.CRYSTAL_WATER_BLOCK, ModItems.CRYSTAL_WATER_BUCKET)));
 public static final RegistryObject<FlowingFluid> CRYSTAL_WATER_FLOWING = FLUIDS.register("flowing_crystal_water", () -> new ForgeFlowingFluid.Flowing(properties(CRYSTAL_WATER_TYPE, ModFluids.CRYSTAL_WATER_SOURCE, ModFluids.CRYSTAL_WATER_FLOWING, ModBlocks.CRYSTAL_WATER_BLOCK, ModItems.CRYSTAL_WATER_BUCKET)));
 public static final RegistryObject<FluidType> UMBRAL_WATER_TYPE = type("umbral_water",0xFF343047,270);
 public static final RegistryObject<FlowingFluid> UMBRAL_WATER_SOURCE = FLUIDS.register("umbral_water", () -> new ForgeFlowingFluid.Source(properties(UMBRAL_WATER_TYPE, ModFluids.UMBRAL_WATER_SOURCE, ModFluids.UMBRAL_WATER_FLOWING, ModBlocks.UMBRAL_WATER_BLOCK, ModItems.UMBRAL_WATER_BUCKET)));
 public static final RegistryObject<FlowingFluid> UMBRAL_WATER_FLOWING = FLUIDS.register("flowing_umbral_water", () -> new ForgeFlowingFluid.Flowing(properties(UMBRAL_WATER_TYPE, ModFluids.UMBRAL_WATER_SOURCE, ModFluids.UMBRAL_WATER_FLOWING, ModBlocks.UMBRAL_WATER_BLOCK, ModItems.UMBRAL_WATER_BUCKET)));
 public static final RegistryObject<FluidType> ASTRAL_WATER_TYPE = type("astral_water",0xFF9B82E8,288);
 public static final RegistryObject<FlowingFluid> ASTRAL_WATER_SOURCE = FLUIDS.register("astral_water", () -> new ForgeFlowingFluid.Source(properties(ASTRAL_WATER_TYPE, ModFluids.ASTRAL_WATER_SOURCE, ModFluids.ASTRAL_WATER_FLOWING, ModBlocks.ASTRAL_WATER_BLOCK, ModItems.ASTRAL_WATER_BUCKET)));
 public static final RegistryObject<FlowingFluid> ASTRAL_WATER_FLOWING = FLUIDS.register("flowing_astral_water", () -> new ForgeFlowingFluid.Flowing(properties(ASTRAL_WATER_TYPE, ModFluids.ASTRAL_WATER_SOURCE, ModFluids.ASTRAL_WATER_FLOWING, ModBlocks.ASTRAL_WATER_BLOCK, ModItems.ASTRAL_WATER_BUCKET)));
 public static final RegistryObject<FluidType> CARNIVAL_WATER_TYPE = type("carnival_water",0xFF6B5364,281);
 public static final RegistryObject<FlowingFluid> CARNIVAL_WATER_SOURCE = FLUIDS.register("carnival_water", () -> new ForgeFlowingFluid.Source(properties(CARNIVAL_WATER_TYPE, ModFluids.CARNIVAL_WATER_SOURCE, ModFluids.CARNIVAL_WATER_FLOWING, ModBlocks.CARNIVAL_WATER_BLOCK, ModItems.CARNIVAL_WATER_BUCKET)));
 public static final RegistryObject<FlowingFluid> CARNIVAL_WATER_FLOWING = FLUIDS.register("flowing_carnival_water", () -> new ForgeFlowingFluid.Flowing(properties(CARNIVAL_WATER_TYPE, ModFluids.CARNIVAL_WATER_SOURCE, ModFluids.CARNIVAL_WATER_FLOWING, ModBlocks.CARNIVAL_WATER_BLOCK, ModItems.CARNIVAL_WATER_BUCKET)));
 private static RegistryObject<FluidType> type(String id,int tint,int temperature){return FLUID_TYPES.register(id,()->new FluidType(FluidType.Properties.create().density(1000).viscosity(1000).temperature(temperature).canDrown(true).canSwim(true).canExtinguish(true).canHydrate(true).supportsBoating(true)){@Override public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer){consumer.accept(new IClientFluidTypeExtensions(){@Override public ResourceLocation getStillTexture(){return new ResourceLocation("minecraft","block/water_still");}@Override public ResourceLocation getFlowingTexture(){return new ResourceLocation("minecraft","block/water_flow");}@Override public int getTintColor(){return tint;}});}});}
 private static ForgeFlowingFluid.Properties properties(RegistryObject<FluidType> type,RegistryObject<FlowingFluid> source,RegistryObject<FlowingFluid> flowing,RegistryObject<net.minecraft.world.level.block.LiquidBlock> block,RegistryObject<net.minecraft.world.item.Item> bucket){return new ForgeFlowingFluid.Properties(type,source,flowing).slopeFindDistance(4).levelDecreasePerBlock(1).tickRate(5).block(block).bucket(bucket);}
 private ModFluids() {}
}