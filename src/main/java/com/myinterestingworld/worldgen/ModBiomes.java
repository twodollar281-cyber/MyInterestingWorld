package com.myinterestingworld.worldgen;

import com.myinterestingworld.MyInterestingWorld;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public final class ModBiomes {
    public static final ResourceKey<Biome> ENCHANTED_GROVE = key("enchanted_grove");
    public static final ResourceKey<Biome> CRYSTAL_HIGHLANDS = key("crystal_highlands");
    public static final ResourceKey<Biome> SHADOWED_MARSH = key("shadowed_marsh");

    private static ResourceKey<Biome> key(String name) {
        return ResourceKey.create(Registries.BIOME, new ResourceLocation(MyInterestingWorld.MOD_ID, name));
    }
    private ModBiomes() {}
}
