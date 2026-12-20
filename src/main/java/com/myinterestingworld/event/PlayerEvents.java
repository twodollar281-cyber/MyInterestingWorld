package com.myinterestingworld.event;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.network.ManaNetwork;
import com.myinterestingworld.registry.ManaHandler;
import com.myinterestingworld.item.ArcaneBraceletItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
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

        boolean bracelet = event.player instanceof ServerPlayer wearer && ArcaneBraceletItem.isWorn(wearer);
        ManaHandler.regenerate(event.player, bracelet ? 4 : 2);
        if (bracelet) {
            event.player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 45, 0, true, false, true));
            event.player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 45, 0, true, false, true));
        }
        if (event.player instanceof ServerPlayer player) {
            ManaNetwork.send(player, ManaHandler.get(player));
        }
    }
}
