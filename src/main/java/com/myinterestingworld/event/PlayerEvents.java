package com.myinterestingworld.event;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.registry.ManaHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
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
        event.player.displayClientMessage(Component.literal("✦ Mana " + ManaHandler.get(event.player) + "/" + ManaHandler.MAX_MANA)
                .withStyle(ChatFormatting.LIGHT_PURPLE), true);
    }
}
