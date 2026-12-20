package com.myinterestingworld.client;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.VoidSorcererEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MyInterestingWorld.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class VoidSorcererCinematic {
    @SubscribeEvent
    public static void zoomOnIntro(ViewportEvent.ComputeFov event) {
        if (VoidSorcererEntity.clientCinematicFrames > 0) {
            double progress = Math.min(1.0D, VoidSorcererEntity.clientCinematicFrames / 18.0D);
            event.setFOV(event.getFOV() * (1.0D - 0.28D * progress));
            VoidSorcererEntity.clientCinematicFrames--;
        }
    }
    private VoidSorcererCinematic() {}
}
