package com.myinterestingworld.event;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.network.ManaNetwork;
import com.myinterestingworld.registry.ManaHandler;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MyInterestingWorld.MOD_ID)
public final class PlayerEvents {
    private PlayerEvents() {}

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide || event.player.isSpectator()) return;
        if (event.player.tickCount % 20 != 0) return;

        ManaHandler.regenerate(event.player, 2);
        if (event.player instanceof ServerPlayer player) {
            ManaNetwork.send(player, ManaHandler.get(player));
        }
    }
}
