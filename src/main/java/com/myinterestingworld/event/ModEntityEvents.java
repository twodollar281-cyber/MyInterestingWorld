package com.myinterestingworld.event;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.ArcaneWispEntity;
import com.myinterestingworld.entity.VoidSorcererEntity;
import com.myinterestingworld.registry.ModEntities;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MyInterestingWorld.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEntityEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.ARCANE_WISP.get(), ArcaneWispEntity.createAttributes().build());
        event.put(ModEntities.VOID_SORCERER.get(), VoidSorcererEntity.createAttributes().build());
    }
    private ModEntityEvents() {}
}