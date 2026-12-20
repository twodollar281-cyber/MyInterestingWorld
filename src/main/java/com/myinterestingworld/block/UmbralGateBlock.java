package com.myinterestingworld.block;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.registry.ModBlocks;
import com.myinterestingworld.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.common.util.ITeleporter;

import java.util.function.Function;

public class UmbralGateBlock extends Block {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final ResourceKey<Level> UMBRAL_REALM =
            ResourceKey.create(Registries.DIMENSION, new ResourceLocation(MyInterestingWorld.MOD_ID, "umbral_realm"));
    private static final String ORIGIN_X = "MIW_UmbralOriginX";
    private static final String ORIGIN_Y = "MIW_UmbralOriginY";
    private static final String ORIGIN_Z = "MIW_UmbralOriginZ";

    public UmbralGateBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.CRYING_OBSIDIAN)
                .strength(8.0F, 1200.0F).lightLevel(state -> state.getValue(LIT) ? 15 : 4)
                .requiresCorrectToolForDrops());
        registerDefaultState(stateDefinition.any().setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, net.minecraft.world.entity.player.Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer serverPlayer)) return InteractionResult.CONSUME;

        if (!state.getValue(LIT)) {
            ItemStack held = player.getItemInHand(hand);
            if (!held.is(ModItems.ARCANE_CRYSTAL.get())) {
                player.displayClientMessage(Component.translatable("message.myinterestingworld.umbral_gate.need_crystal"), true);
                return InteractionResult.CONSUME;
            }
            if (!player.getAbilities().instabuild) held.shrink(1);
            level.setBlock(pos, state.setValue(LIT, true), Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1.2F, 0.65F);
            player.displayClientMessage(Component.translatable("message.myinterestingworld.umbral_gate.activated"), true);
            return InteractionResult.CONSUME;
        }

        ServerLevel source = (ServerLevel) level;
        ServerLevel destination;
        BlockPos target;
        boolean entering = !source.dimension().equals(UMBRAL_REALM);
        if (entering) {
            destination = source.getServer().getLevel(UMBRAL_REALM);
            if (destination == null) {
                player.displayClientMessage(Component.translatable("message.myinterestingworld.umbral_gate.dimension_missing"), true);
                return InteractionResult.CONSUME;
            }
            CompoundTag data = serverPlayer.getPersistentData();
            data.putInt(ORIGIN_X, pos.getX());
            data.putInt(ORIGIN_Y, pos.getY() + 1);
            data.putInt(ORIGIN_Z, pos.getZ());
            target = new BlockPos(0, 101, 0);
            prepareArrival(destination, target.below(2));
        } else {
            destination = source.getServer().getLevel(Level.OVERWORLD);
            if (destination == null) return InteractionResult.CONSUME;
            CompoundTag data = serverPlayer.getPersistentData();
            if (data.contains(ORIGIN_X) && data.contains(ORIGIN_Y) && data.contains(ORIGIN_Z)) {
                target = new BlockPos(data.getInt(ORIGIN_X), data.getInt(ORIGIN_Y), data.getInt(ORIGIN_Z));
            } else {
                target = new BlockPos(0, 81, 0);
                prepareArrival(destination, target.below());
            }
        }

        final BlockPos arrival = target;
        serverPlayer.displayClientMessage(Component.translatable("message.myinterestingworld.umbral_gate.travel"), true);
        serverPlayer.changeDimension(destination, new ITeleporter() {
            @Override
            public Entity placeEntity(Entity entity, ServerLevel currentWorld, ServerLevel destWorld, float yaw,
                                      Function<Boolean, Entity> repositionEntity) {
                Entity moved = repositionEntity.apply(false);
                moved.teleportTo(arrival.getX() + 0.5D, arrival.getY(), arrival.getZ() + 0.5D);
                moved.setYRot(yaw);
                return moved;
            }
        });
        source.playSound(null, pos, SoundEvents.PORTAL_TRAVEL, SoundSource.BLOCKS, 0.8F, 0.8F);
        return InteractionResult.CONSUME;
    }

    private static void prepareArrival(ServerLevel level, BlockPos floor) {
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                level.setBlock(floor.offset(x, 0, z), Blocks.OBSIDIAN.defaultBlockState(), Block.UPDATE_ALL);
                for (int y = 1; y <= 4; y++) {
                    level.setBlock(floor.offset(x, y, z), Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                }
            }
        }
        BlockPos gate = floor.above();
        level.setBlock(gate, ModBlocks.UMBRAL_GATE.get().defaultBlockState().setValue(LIT, true), Block.UPDATE_ALL);
    }
}
