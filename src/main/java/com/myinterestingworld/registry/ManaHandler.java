package com.myinterestingworld.registry;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public final class ManaHandler {
 public static final int MAX_MANA=100; private static final String KEY="miw_mana";
 private ManaHandler(){}
 public static int get(Player p){CompoundTag d=p.getPersistentData();if(!d.contains(KEY))d.putInt(KEY,MAX_MANA);return Math.max(0,Math.min(MAX_MANA,d.getInt(KEY)));}
 public static boolean spend(Player p,int amount){int value=get(p);if(value<amount)return false;p.getPersistentData().putInt(KEY,value-amount);return true;}
 public static void regenerate(Player p,int amount){p.getPersistentData().putInt(KEY,Math.min(MAX_MANA,get(p)+amount));}
}
