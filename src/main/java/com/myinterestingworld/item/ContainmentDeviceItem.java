package com.myinterestingworld.item;

import com.myinterestingworld.entity.MimicEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;

public class ContainmentDeviceItem extends Item {
    public ContainmentDeviceItem() {
        super(new Item.Properties().stacksTo(1).durability(1));
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!(target instanceof MimicEntity mimic)) return InteractionResult.PASS;
        if (!mimic.canBeContained()) {
            player.displayClientMessage(Component.translatable("message.myinterestingworld.mimic.weaken_first"), true);
            return InteractionResult.SUCCESS;
        }
        if (!player.level().isClientSide) {
            mimic.finishContainment(player);
            stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
        }
        return InteractionResult.sidedSuccess(player.level().isClientSide);
    }
}
