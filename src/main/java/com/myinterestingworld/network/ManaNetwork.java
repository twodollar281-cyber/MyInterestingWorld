package com.myinterestingworld.network;

import com.myinterestingworld.MyInterestingWorld;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ManaNetwork {
    private static final String PROTOCOL = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(MyInterestingWorld.MOD_ID, "main"),
            () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals);

    private ManaNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(ManaSync.class, 0, NetworkDirection.PLAY_TO_CLIENT)
                .encoder((message, buffer) -> buffer.writeVarInt(message.mana))
                .decoder(buffer -> new ManaSync(buffer.readVarInt()))
                .consumerMainThread((message, context) -> {
                    context.get().enqueueWork(() -> ManaClientData.setMana(message.mana));
                    context.get().setPacketHandled(true);
                })
                .add();
    }

    public static void send(ServerPlayer player, int mana) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new ManaSync(mana));
    }

    private static final class ManaSync {
        private final int mana;
        private ManaSync(int mana) { this.mana = Math.max(0, Math.min(100, mana)); }
    }
}
