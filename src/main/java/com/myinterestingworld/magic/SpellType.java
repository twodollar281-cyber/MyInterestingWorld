package com.myinterestingworld.magic;

public enum SpellType {
 FIRE("Fire",24,80), FROST("Frost",20,70), STORM("Storm",35,120), NATURE("Nature",22,100), SHADOW("Shadow",28,110);
 private final String name; private final int cost; private final int cooldown;
 SpellType(String name,int cost,int cooldown){this.name=name;this.cost=cost;this.cooldown=cooldown;}
 public String displayName(){return name;} public int manaCost(){return cost;} public int cooldownTicks(){return cooldown;}
}
