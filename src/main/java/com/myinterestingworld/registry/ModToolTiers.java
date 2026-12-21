package com.myinterestingworld.registry;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Items;
// Balanced material tiers for the Overworld crafting progression.
// Boss relic tools use Netherite-level harvesting power.
// This file is shared by every custom pickaxe and sword.
public final class ModToolTiers {
 private ModToolTiers() {}
 private record SimpleTier(int uses,float speed,float damage,int level,int enchant,Ingredient repair) implements Tier {
  public int getUses(){return uses;} public float getSpeed(){return speed;} public float getAttackDamageBonus(){return damage;}
  public int getLevel(){return level;} public int getEnchantmentValue(){return enchant;} public Ingredient getRepairIngredient(){return repair;}
 }
 public static final Tier COPPERITE=new SimpleTier(500,6.5F,1.0F,2,14,Ingredient.of(Items.COPPER_INGOT));
 public static final Tier SILVER=new SimpleTier(780,7.2F,2.0F,3,18,Ingredient.of(Items.GOLD_INGOT));
 public static final Tier COBALT=new SimpleTier(1100,8.5F,3.0F,3,15,Ingredient.of(Items.LAPIS_LAZULI));
 public static final Tier MYTHRIL=new SimpleTier(1800,9.5F,4.0F,4,22,Ingredient.of(Items.DIAMOND));
}