package com.myinterestingworld.client;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.network.ManaClientData;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MyInterestingWorld.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class ManaHudOverlay {
    private ManaHudOverlay() {}

    @SubscribeEvent
    public static void renderMana(RenderGuiOverlayEvent.Post event) {
        if (event.getOverlay() != VanillaGuiOverlay.HOTBAR.type()) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.options.hideGui) return;

        int mana = ManaClientData.getMana();
        var graphics = event.getGuiGraphics();
        graphics.fill(7, 7, 105, 27, 0x990D1020);
        graphics.drawString(minecraft.font,
                Component.literal("✦ Mana " + mana + "/100"),
                13, 13, 0xFFD7A8FF, true);
    }
}
