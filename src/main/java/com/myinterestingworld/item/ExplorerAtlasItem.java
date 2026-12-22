package com.myinterestingworld.item;

import com.myinterestingworld.quest.QuestEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * A lightweight field atlas. It reports the explorer's current realm, biome,
 * coordinates and facing, while the journal remains responsible for quest text.
 */
public final class ExplorerAtlasItem extends Item {
    public ExplorerAtlasItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            ResourceLocation dimension = level.dimension().location();
            ResourceLocation biome = level.registryAccess()
                    .registryOrThrow(Registries.BIOME)
                    .getKey(level.getBiome(player.blockPosition()).value());
            player.displayClientMessage(Component.translatable("atlas.myinterestingworld.header"), false);
            player.displayClientMessage(Component.translatable("atlas.myinterestingworld.realm", dimension.toString()), false);
            player.displayClientMessage(Component.translatable("atlas.myinterestingworld.biome",
                    biome == null ? "unknown" : biome.toString()), false);
            player.displayClientMessage(Component.translatable("atlas.myinterestingworld.coordinates",
                    player.getBlockX(), player.getBlockY(), player.getBlockZ()), false);
            player.displayClientMessage(Component.translatable("atlas.myinterestingworld.facing",
                    player.getDirection().getName()), false);
            player.displayClientMessage(Component.translatable("atlas.myinterestingworld.quest",
                    QuestEvents.stage(player)), false);
            player.getCooldowns().addCooldown(this, 20);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
