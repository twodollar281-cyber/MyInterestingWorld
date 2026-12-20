package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.item.SpellFocusItem;
import com.myinterestingworld.magic.SpellType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
 public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MyInterestingWorld.MOD_ID);
 public static final RegistryObject<Item> FIRE_FOCUS = spell("fire_focus", SpellType.FIRE, Rarity.UNCOMMON);
 public static final RegistryObject<Item> FROST_FOCUS = spell("frost_focus", SpellType.FROST, Rarity.UNCOMMON);
 public static final RegistryObject<Item> STORM_FOCUS = spell("storm_focus", SpellType.STORM, Rarity.RARE);
 public static final RegistryObject<Item> NATURE_FOCUS = spell("nature_focus", SpellType.NATURE, Rarity.UNCOMMON);
 public static final RegistryObject<Item> SHADOW_FOCUS = spell("shadow_focus", SpellType.SHADOW, Rarity.RARE);
 public static final RegistryObject<Item> ARCANE_CRYSTAL = ITEMS.register("arcane_crystal", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
 public static final RegistryObject<Item> GLOWING_CRYSTAL_ORE_ITEM = ITEMS.register("glowing_crystal_ore", () -> new BlockItem(ModBlocks.GLOWING_CRYSTAL_ORE.get(), new Item.Properties()));
 public static final RegistryObject<Item> ARCANE_CRYSTAL_BLOCK_ITEM = ITEMS.register("arcane_crystal_block", () -> new BlockItem(ModBlocks.ARCANE_CRYSTAL_BLOCK.get(), new Item.Properties()));
 private static RegistryObject<Item> spell(String id, SpellType type, Rarity rarity) { return ITEMS.register(id, () -> new SpellFocusItem(type, new Item.Properties().stacksTo(1).rarity(rarity))); }
 private ModItems() {}
}
