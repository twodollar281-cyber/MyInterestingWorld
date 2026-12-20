package com.myinterestingworld.worldgen.feature;

import com.myinterestingworld.MyInterestingWorld;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

/** Small buried/overgrown shrine ruins for the Umbral Wastes. */
public final class UmbralRuinFeature extends Feature<NoneFeatureConfiguration> {
    private static final ResourceLocation LOOT = new ResourceLocation(MyInterestingWorld.MOD_ID, "chests/umbral_ruin");
    public UmbralRuinFeature() { super(NoneFeatureConfiguration.CODEC); }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        BlockPos ground = level.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.WORLD_SURFACE_WG, origin);
        if (ground.getY() < level.getMinBuildHeight() + 8 || ground.getY() > level.getMaxBuildHeight() - 12) return false;
        if (!level.getBlockState(ground.below()).isSolid()) return false;

        BlockState brick = Blocks.DEEPSLATE_BRICKS.defaultBlockState();
        BlockState cracked = Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState();
        BlockState accent = Blocks.CRYING_OBSIDIAN.defaultBlockState();
        BlockPos base = ground;
        // A broken 13x13 perimeter with a deliberate entrance.
        for (int x = -6; x <= 6; x++) for (int z = -6; z <= 6; z++) {
            boolean edge = Math.abs(x) == 6 || Math.abs(z) == 6;
            if (!edge) {
                if ((Math.abs(x) + Math.abs(z)) % 5 == 0) safeSet(level, base.offset(x, -1, z), Blocks.POLISHED_DEEPSLATE.defaultBlockState());
                continue;
            }
            safeSet(level, base.offset(x, -1, z), accent);
            if (!(z == 6 && Math.abs(x) <= 1) && !(x == -6 && z > 2)) {
                int height = ((x * 13 + z * 7) & 3) == 0 ? 2 : 4;
                for (int y = 0; y < height; y++) safeSet(level, base.offset(x, y, z), y == height - 1 ? cracked : brick);
            }
        }
        // Four fractured corner pillars and a central altar.
        for (int x : new int[]{-4, 4}) for (int z : new int[]{-4, 4}) {
            int height = 3 + Math.floorMod(x + z, 3);
            for (int y = 0; y < height; y++) safeSet(level, base.offset(x, y, z), y == height - 1 ? accent : brick);
        }
        for (int y = 0; y < 3; y++) safeSet(level, base.offset(0, y, 0), y == 2 ? accent : Blocks.POLISHED_DEEPSLATE.defaultBlockState());
        safeSet(level, base.offset(0, 0, 6), Blocks.SOUL_LANTERN.defaultBlockState());
        safeSet(level, base.offset(-5, 0, -5), Blocks.CHAIN.defaultBlockState());
        safeSet(level, base.offset(5, 0, 5), Blocks.CHAIN.defaultBlockState());

        BlockPos chestPos = base.offset(2, 0, -2);
        safeSet(level, chestPos, Blocks.CHEST.defaultBlockState());
        BlockEntity chest = level.getBlockEntity(chestPos);
        if (chest instanceof ChestBlockEntity chestEntity) chestEntity.setLootTable(LOOT, context.random().nextLong());

        BlockPos spawnerPos = base.offset(-2, 0, 2);
        safeSet(level, spawnerPos, Blocks.SPAWNER.defaultBlockState());
        BlockEntity spawner = level.getBlockEntity(spawnerPos);
        if (spawner instanceof SpawnerBlockEntity spawnerEntity) spawnerEntity.setEntityId(EntityType.SKELETON, context.random());

        return true;
    }

    private static void safeSet(WorldGenLevel level, BlockPos pos, BlockState state) {
        if (level.isOutsideBuildHeight(pos)) return;
        if (level.getBlockState(pos).isAir() || level.getBlockState(pos).canBeReplaced()) {
            level.setBlock(pos, state, 2);
        }
    }
}
