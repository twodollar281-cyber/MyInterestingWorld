package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.block.UmbralGateBlock;
import com.myinterestingworld.block.AstralGateBlock;
import com.myinterestingworld.block.MimicGateBlock;
import com.myinterestingworld.block.RelicForgeBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.LiquidBlock;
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
 public static final RegistryObject<Block> COPPERITE_ORE = BLOCKS.register("copperite_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> MOON_SILVER_ORE = BLOCKS.register("moon_silver_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> COBALT_ORE = BLOCKS.register("cobalt_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> MYTHRIL_ORE = BLOCKS.register("mythril_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> SUNSTONE_ORE = BLOCKS.register("sunstone_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> MOONSTONE_ORE = BLOCKS.register("moonstone_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> FROSTITE_ORE = BLOCKS.register("frostite_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> INFERNAL_HEARTSTONE_ORE = BLOCKS.register("infernal_heartstone_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> ROOTHEART_ORE = BLOCKS.register("rootheart_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> VOIDSTEEL_ORE = BLOCKS.register("voidsteel_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> ASTRALITE_ORE = BLOCKS.register("astralite_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> MIMIC_GLASS_ORE = BLOCKS.register("mimic_glass_ore", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.2F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));

 public static final RegistryObject<Block> ENCHANTED_MOSS_SOIL = BLOCKS.register("enchanted_moss_soil", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).strength(0.7F).sound(SoundType.MOSS)));
 public static final RegistryObject<Block> CRYSTAL_CALCITE = BLOCKS.register("crystal_calcite", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(1.4F).sound(SoundType.CALCITE)));
 public static final RegistryObject<Block> MARSH_MUD = BLOCKS.register("marsh_mud", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).strength(0.6F).sound(SoundType.MUD)));
 public static final RegistryObject<Block> UMBRAL_ASH = BLOCKS.register("umbral_ash", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(0.8F).sound(SoundType.SOUL_SAND)));
 public static final RegistryObject<Block> ASTRAL_SOIL = BLOCKS.register("astral_soil", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(1.0F).sound(SoundType.AMETHYST)));
 public static final RegistryObject<Block> CARNIVAL_ROT = BLOCKS.register("carnival_rot", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(0.8F).sound(SoundType.MOSS)));
 public static final RegistryObject<LiquidBlock> MARSH_WATER_BLOCK = BLOCKS.register("marsh_water", () -> new LiquidBlock(() -> ModFluids.MARSH_WATER_SOURCE.get(), BlockBehaviour.Properties.of().noCollission().strength(100.0F).noLootTable()));

 public static final RegistryObject<Block> ENCHANTED_MOSS_STONE = BLOCKS.register("enchanted_moss_stone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).strength(2.2F,6.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> CRYSTAL_DEEPSTONE = BLOCKS.register("crystal_deepstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(3.0F,8.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> MARSH_SILTSTONE = BLOCKS.register("marsh_siltstone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(1.8F,5.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> UMBRAL_BEDROCK = BLOCKS.register("umbral_bedrock", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(3.4F,9.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
 public static final RegistryObject<Block> ASTRAL_GEODE_STONE = BLOCKS.register("astral_geode_stone", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(3.0F,8.0F).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
 public static final RegistryObject<Block> CARNIVAL_COBBLE = BLOCKS.register("carnival_cobble", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(2.4F,6.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));

 public static final RegistryObject<Block> MOON_BLOSSOM_PLANT = BLOCKS.register("moon_blossom_plant", () -> new com.myinterestingworld.block.BiomePlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).noCollission().instabreak().sound(SoundType.GRASS)));
 public static final RegistryObject<Block> CRYSTAL_SPIRE_PLANT = BLOCKS.register("crystal_spire_plant", () -> new com.myinterestingworld.block.BiomePlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).noCollission().instabreak().sound(SoundType.AMETHYST)));
 public static final RegistryObject<Block> MARSH_REEDS = BLOCKS.register("marsh_reeds", () -> new com.myinterestingworld.block.BiomePlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS)));
 public static final RegistryObject<Block> UMBRAL_THORN = BLOCKS.register("umbral_thorn", () -> new com.myinterestingworld.block.BiomePlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).noCollission().instabreak().sound(SoundType.AZALEA)));
 public static final RegistryObject<Block> ASTRAL_BLOOM = BLOCKS.register("astral_bloom", () -> new com.myinterestingworld.block.BiomePlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).noCollission().instabreak().sound(SoundType.AMETHYST)));
 public static final RegistryObject<Block> CARNIVAL_FUNGUS = BLOCKS.register("carnival_fungus", () -> new com.myinterestingworld.block.BiomePlantBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).noCollission().instabreak().sound(SoundType.FUNGUS)));

 public static final RegistryObject<LiquidBlock> ENCHANTED_WATER_BLOCK=BLOCKS.register("enchanted_water",()->new LiquidBlock(()->ModFluids.ENCHANTED_WATER_SOURCE.get(),BlockBehaviour.Properties.of().noCollission().strength(100.0F).noLootTable()));
 public static final RegistryObject<LiquidBlock> CRYSTAL_WATER_BLOCK=BLOCKS.register("crystal_water",()->new LiquidBlock(()->ModFluids.CRYSTAL_WATER_SOURCE.get(),BlockBehaviour.Properties.of().noCollission().strength(100.0F).noLootTable()));
 public static final RegistryObject<LiquidBlock> UMBRAL_WATER_BLOCK=BLOCKS.register("umbral_water",()->new LiquidBlock(()->ModFluids.UMBRAL_WATER_SOURCE.get(),BlockBehaviour.Properties.of().noCollission().strength(100.0F).noLootTable()));
 public static final RegistryObject<LiquidBlock> ASTRAL_WATER_BLOCK=BLOCKS.register("astral_water",()->new LiquidBlock(()->ModFluids.ASTRAL_WATER_SOURCE.get(),BlockBehaviour.Properties.of().noCollission().strength(100.0F).noLootTable()));
 public static final RegistryObject<LiquidBlock> CARNIVAL_WATER_BLOCK=BLOCKS.register("carnival_water",()->new LiquidBlock(()->ModFluids.CARNIVAL_WATER_SOURCE.get(),BlockBehaviour.Properties.of().noCollission().strength(100.0F).noLootTable()));
 private ModBlocks() {}
}
