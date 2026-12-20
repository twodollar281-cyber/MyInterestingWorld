package com.myinterestingworld;

import com.myinterestingworld.registry.ModBlocks;
import com.myinterestingworld.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MyInterestingWorld.MOD_ID)
public final class MyInterestingWorld {
    public static final String MOD_ID = "myinterestingworld";
    public MyInterestingWorld() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
    }
}
