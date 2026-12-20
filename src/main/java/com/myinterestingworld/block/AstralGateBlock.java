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

/** A crystal-powered gateway to the Astral Sanctuary. */
public final class AstralGateBlock extends Block {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final ResourceKey<Level> ASTRAL_SANCTUM = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(MyInterestingWorld.MOD_ID, "astral_sanctum"));
    private static final String X = "MIW_AstralOriginX", Y = "MIW_AstralOriginY", Z = "MIW_AstralOriginZ";

    public AstralGateBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).strength(7.0F, 1200.0F)
                .lightLevel(s -> s.getValue(LIT) ? 15 : 5).requiresCorrectToolForDrops());
        registerDefaultState(stateDefinition.any().setValue(LIT, false));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(LIT); }

    @Override public InteractionResult use(BlockState state, Level level, BlockPos pos,
            net.minecraft.world.entity.player.Player player, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer sp)) return InteractionResult.CONSUME;
        if (!state.getValue(LIT)) {
            ItemStack held = player.getItemInHand(hand);
            if (!held.is(ModItems.CRYSTAL_SHARD.get())) {
                player.displayClientMessage(Component.translatable("message.myinterestingworld.astral_gate.need_shard"), true);
                return InteractionResult.CONSUME;
            }
            if (!player.getAbilities().instabuild) held.shrink(1);
            level.setBlock(pos, state.setValue(LIT, true), Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1.1F, 1.25F);
            player.displayClientMessage(Component.translatable("message.myinterestingworld.astral_gate.activated"), true);
            return InteractionResult.CONSUME;
        }
        ServerLevel source = (ServerLevel) level;
        boolean entering = !source.dimension().equals(ASTRAL_SANCTUM);
        ServerLevel destination = source.getServer().getLevel(entering ? ASTRAL_SANCTUM : Level.OVERWORLD);
        if (destination == null) {
            sp.displayClientMessage(Component.translatable("message.myinterestingworld.astral_gate.dimension_missing"), true);
            return InteractionResult.CONSUME;
        }
        BlockPos arrival;
        CompoundTag data = sp.getPersistentData();
        if (entering) {
            data.putInt(X, pos.getX()); data.putInt(Y, pos.getY() + 1); data.putInt(Z, pos.getZ());
            arrival = new BlockPos(0, 101, 0);
            prepareArrival(destination, arrival.below(1));
        } else if (data.contains(X) && data.contains(Y) && data.contains(Z)) {
            arrival = new BlockPos(data.getInt(X), data.getInt(Y), data.getInt(Z));
        } else {
            arrival = new BlockPos(0, 81, 0);
            prepareArrival(destination, arrival.below(1));
        }
        final BlockPos target = arrival;
        sp.displayClientMessage(Component.translatable("message.myinterestingworld.astral_gate.travel"), true);
        sp.changeDimension(destination, new ITeleporter() {
            @Override public Entity placeEntity(Entity entity, ServerLevel current, ServerLevel dest, float yaw,
                    Function<Boolean, Entity> reposition) {
                Entity moved = reposition.apply(false);
                moved.teleportTo(target.getX() + .5D, target.getY(), target.getZ() + .5D);
                moved.setYRot(yaw);
                return moved;
            }
        });
        source.playSound(null, pos, SoundEvents.PORTAL_TRAVEL, SoundSource.BLOCKS, .8F, 1.25F);
        return InteractionResult.CONSUME;
    }

    private static void prepareArrival(ServerLevel level, BlockPos floor) {
        for (int x=-3;x<=3;x++) for (int z=-3;z<=3;z++) {
            level.setBlock(floor.offset(x,0,z), Blocks.QUARTZ_BLOCK.defaultBlockState(), Block.UPDATE_ALL);
            for (int y=1;y<=4;y++) level.setBlock(floor.offset(x,y,z), Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        }
        level.setBlock(floor.above(), ModBlocks.ASTRAL_GATE.get().defaultBlockState().setValue(LIT,true), Block.UPDATE_ALL);
    }
}
