package com.myinterestingworld.registry;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public enum ModArmorMaterials implements ArmorMaterial {
    ARCANE;
    private static final int[] DURABILITY = {15, 18, 21, 15};
    @Override public int getDurabilityForType(ArmorItem.Type type) { return DURABILITY[type.getSlot().getIndex()] * 28; }
    @Override public int getDefenseForType(ArmorItem.Type type) {
        return switch (type) {
            case HELMET -> 3;
            case CHESTPLATE -> 7;
            case LEGGINGS -> 5;
            case BOOTS -> 3;
        };
    }
    @Override public int getEnchantmentValue() { return 22; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_DIAMOND; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.AMETHYST_SHARD); }
    @Override public String getName() { return "myinterestingworld:arcane"; }
    @Override public float getToughness() { return 2.5F; }
    @Override public float getKnockbackResistance() { return 0.05F; }
}