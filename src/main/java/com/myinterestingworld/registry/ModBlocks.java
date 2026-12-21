package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.block.UmbralGateBlock;
import com.myinterestingworld.block.AstralGateBlock;
import com.myinterestingworld.block.MimicGateBlock;
import com.myinterestingworld.block.RelicForgeBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
 public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MyInterestingWorld.MOD_ID);
 public static final RegistryObject<Block> RELIC_FORGE = BLOCKS.register("relic_forge", RelicForgeBlock::new);
 public static final RegistryObject<Block> UMBRAL_GATE = BLOCKS.register("umbral_gate", UmbralGateBlock::new);
 public static final RegistryObject<Block> ASTRAL_GATE = BLOCKS.register("astral_gate", AstralGateBlock::new);
 public static final RegistryObject<Block> MIMIC_GATE = BLOCKS.register("mimic_gate", MimicGateBlock::new);
 public static final RegistryObject<Block> GLOWING_CRYSTAL_ORE = BLOCKS.register("glowing_crystal_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(3.5F,3.0F).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).lightLevel(s -> 5)));
 public static final RegistryObject<Block> ARCANE_CRYSTAL_BLOCK = BLOCKS.register("arcane_crystal_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(2.0F,6.0F).sound(SoundType.AMETHYST).lightLevel(s -> 9)));
 public static final RegistryObject<Block> ENCHANTED_LOG = BLOCKS.register("enchanted_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0F).sound(SoundType.WOOD)));
 public static final RegistryObject<Block> ENCHANTED_LEAVES = BLOCKS.register("enchanted_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion()));
 public static final RegistryObject<Block> CRYSTAL_LOG = BLOCKS.register("crystal_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(2.0F).sound(SoundType.WOOD)));
 public static final RegistryObject<Block> CRYSTAL_LEAVES = BLOCKS.register("crystal_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion()));
 public static final RegistryObject<Block> SHADOW_LOG = BLOCKS.register("shadow_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(2.0F).sound(SoundType.WOOD)));
 public static final RegistryObject<Block> SHADOW_LEAVES = BLOCKS.register("shadow_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion()));
 private ModBlocks() {}
}
