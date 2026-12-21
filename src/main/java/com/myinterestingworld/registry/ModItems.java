package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.item.SpellFocusItem;
import com.myinterestingworld.item.BossRelicSwordItem;
import com.myinterestingworld.item.ArcaneBraceletItem;
import com.myinterestingworld.item.QuestJournalItem;
import com.myinterestingworld.item.ContainmentDeviceItem;
import com.myinterestingworld.magic.SpellType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
 public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MyInterestingWorld.MOD_ID);
 public static final RegistryObject<Item> VOID_ESSENCE = ITEMS.register("void_essence", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> KING_ESSENCE = ITEMS.register("king_essence", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> ROOT_ESSENCE = ITEMS.register("root_essence", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> FROST_ESSENCE = ITEMS.register("frost_essence", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> INFERNAL_ESSENCE = ITEMS.register("infernal_essence", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> ASTRAL_ESSENCE = ITEMS.register("astral_essence", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> ARCANE_BRACELET = ITEMS.register("arcane_bracelet", () -> new ArcaneBraceletItem());
 public static final RegistryObject<Item> ADVENTURER_JOURNAL = ITEMS.register("adventurer_journal", () -> new QuestJournalItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
 public static final RegistryObject<Item> UMBRAL_GATE = ITEMS.register("umbral_gate", () -> new BlockItem(ModBlocks.UMBRAL_GATE.get(), new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> ASTRAL_GATE = ITEMS.register("astral_gate", () -> new BlockItem(ModBlocks.ASTRAL_GATE.get(), new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> MIMIC_GATE = ITEMS.register("mimic_gate", () -> new BlockItem(ModBlocks.MIMIC_GATE.get(), new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> MIMIC_TICKET = ITEMS.register("mimic_ticket", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
 public static final RegistryObject<Item> CIRCUIT_BOARD = ITEMS.register("circuit_board", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));
 public static final RegistryObject<Item> CHARGED_BATTERY = ITEMS.register("charged_battery", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));
 public static final RegistryObject<Item> MIMIC_CORE = ITEMS.register("mimic_core", () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> CONTAINMENT_DEVICE = ITEMS.register("containment_device", ContainmentDeviceItem::new);
 public static final RegistryObject<Item> THE_MIMIC_SPAWN_EGG = ITEMS.register("the_mimic_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.THE_MIMIC::get, 0x24111D, 0xE83C55, new Item.Properties().rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> FIRE_FOCUS = spell("fire_focus", SpellType.FIRE, Rarity.UNCOMMON);
 public static final RegistryObject<Item> FROST_FOCUS = spell("frost_focus", SpellType.FROST, Rarity.UNCOMMON);
 public static final RegistryObject<Item> STORM_FOCUS = spell("storm_focus", SpellType.STORM, Rarity.RARE);
 public static final RegistryObject<Item> NATURE_FOCUS = spell("nature_focus", SpellType.NATURE, Rarity.UNCOMMON);
 public static final RegistryObject<Item> SHADOW_FOCUS = spell("shadow_focus", SpellType.SHADOW, Rarity.RARE);
 public static final RegistryObject<Item> ARCANE_CRYSTAL = ITEMS.register("arcane_crystal", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
 public static final RegistryObject<Item> GLOWING_CRYSTAL_ORE_ITEM = ITEMS.register("glowing_crystal_ore", () -> new BlockItem(ModBlocks.GLOWING_CRYSTAL_ORE.get(), new Item.Properties()));
 public static final RegistryObject<Item> ARCANE_CRYSTAL_BLOCK_ITEM = ITEMS.register("arcane_crystal_block", () -> new BlockItem(ModBlocks.ARCANE_CRYSTAL_BLOCK.get(), new Item.Properties()));
 public static final RegistryObject<Item> ENCHANTED_LOG_ITEM = block("enchanted_log", ModBlocks.ENCHANTED_LOG);
 public static final RegistryObject<Item> ENCHANTED_LEAVES_ITEM = block("enchanted_leaves", ModBlocks.ENCHANTED_LEAVES);
 public static final RegistryObject<Item> CRYSTAL_LOG_ITEM = block("crystal_log", ModBlocks.CRYSTAL_LOG);
 public static final RegistryObject<Item> CRYSTAL_LEAVES_ITEM = block("crystal_leaves", ModBlocks.CRYSTAL_LEAVES);
 public static final RegistryObject<Item> SHADOW_LOG_ITEM = block("shadow_log", ModBlocks.SHADOW_LOG);
 public static final RegistryObject<Item> SHADOW_LEAVES_ITEM = block("shadow_leaves", ModBlocks.SHADOW_LEAVES);
 public static final RegistryObject<Item> MOON_BLOSSOM = ITEMS.register("moon_blossom", () -> new Item(new Item.Properties()));
 public static final RegistryObject<Item> SHADOW_MOSS = ITEMS.register("shadow_moss", () -> new Item(new Item.Properties()));
 public static final RegistryObject<Item> CRYSTAL_SHARD = ITEMS.register("crystal_shard", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
 public static final RegistryObject<Item> ARCANE_HELMET = ITEMS.register("arcane_helmet", () -> new ArmorItem(ModArmorMaterials.ARCANE, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
 public static final RegistryObject<Item> ARCANE_CHESTPLATE = ITEMS.register("arcane_chestplate", () -> new ArmorItem(ModArmorMaterials.ARCANE, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
 public static final RegistryObject<Item> ARCANE_LEGGINGS = ITEMS.register("arcane_leggings", () -> new ArmorItem(ModArmorMaterials.ARCANE, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
 public static final RegistryObject<Item> ARCANE_BOOTS = ITEMS.register("arcane_boots", () -> new ArmorItem(ModArmorMaterials.ARCANE, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
 public static final RegistryObject<Item> ARCANE_WISP_SPAWN_EGG = ITEMS.register("arcane_wisp_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.ARCANE_WISP::get, 0x353B83, 0x78E7FF, new Item.Properties()));
 public static final RegistryObject<Item> VOID_SORCERER_SPAWN_EGG = ITEMS.register("void_sorcerer_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.VOID_SORCERER::get, 0x171020, 0xA34BFF, new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> VOID_REAVER = ITEMS.register("void_reaver", () -> new BossRelicSwordItem(BossRelicSwordItem.Power.VOID));
 public static final RegistryObject<Item> KINGSLAYER = ITEMS.register("kingslayer", () -> new BossRelicSwordItem(BossRelicSwordItem.Power.KING));
 public static final RegistryObject<Item> ROOTREND = ITEMS.register("rootrend", () -> new BossRelicSwordItem(BossRelicSwordItem.Power.ROOT));
 public static final RegistryObject<Item> FROSTFALL = ITEMS.register("frostfall", () -> new BossRelicSwordItem(BossRelicSwordItem.Power.FROST));
 public static final RegistryObject<Item> INFERNAL_EDGE = ITEMS.register("infernal_edge", () -> new BossRelicSwordItem(BossRelicSwordItem.Power.INFERNAL));
 public static final RegistryObject<Item> ASTRAL_EDGE = ITEMS.register("astral_edge", () -> new BossRelicSwordItem(BossRelicSwordItem.Power.ASTRAL));
 public static final RegistryObject<Item> FALLEN_KING_SPAWN_EGG = ITEMS.register("fallen_king_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.FALLEN_KING::get,0x27202A,0xA51F2B,new Item.Properties().rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> ROOT_MOTHER_SPAWN_EGG = ITEMS.register("root_mother_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.ROOT_MOTHER::get,0x263B24,0x8BBD53,new Item.Properties().rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> FROST_TYRANT_SPAWN_EGG = ITEMS.register("frost_tyrant_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.FROST_TYRANT::get,0x283D55,0xA7E8FF,new Item.Properties().rarity(Rarity.EPIC)));
 public static final RegistryObject<Item> INFERNAL_LORD_SPAWN_EGG = ITEMS.register("infernal_lord_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.INFERNAL_LORD::get,0x4A160D,0xFF6A16,new Item.Properties().rarity(Rarity.EPIC)));
 private static RegistryObject<Item> spell(String id, SpellType type, Rarity rarity) { return ITEMS.register(id, () -> new SpellFocusItem(type, new Item.Properties().stacksTo(1).rarity(rarity))); }
 private static RegistryObject<Item> block(String id, RegistryObject<Block> block) { return ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties())); }
 private ModItems() {}
}
