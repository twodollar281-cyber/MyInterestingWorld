package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
 public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MyInterestingWorld.MOD_ID);
 public static final RegistryObject<Block> GLOWING_CRYSTAL_ORE = BLOCKS.register("glowing_crystal_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(3.5F,3.0F).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).lightLevel(s -> 5)));
 public static final RegistryObject<Block> ARCANE_CRYSTAL_BLOCK = BLOCKS.register("arcane_crystal_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(2.0F,6.0F).sound(SoundType.AMETHYST).lightLevel(s -> 9)));
 private ModBlocks() {}
}
