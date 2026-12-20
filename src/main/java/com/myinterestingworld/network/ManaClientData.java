package com.myinterestingworld.network;

public final class ManaClientData {
    private static volatile int mana = 100;
    private ManaClientData() {}
    public static int getMana() { return mana; }
    public static void setMana(int value) { mana = Math.max(0, Math.min(100, value)); }
}
