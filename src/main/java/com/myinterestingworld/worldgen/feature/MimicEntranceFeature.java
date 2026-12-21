package com.myinterestingworld.worldgen.feature;

import com.myinterestingworld.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class MimicEntranceFeature extends Feature<NoneFeatureConfiguration> {
    public MimicEntranceFeature() { super(NoneFeatureConfiguration.CODEC); }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        var level = context.level();
        BlockPos origin = context.origin();
        int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, origin.getX(), origin.getZ());
        BlockPos base = new BlockPos(origin.getX(), surfaceY, origin.getZ());
        if (!level.getBlockState(base.below()).isSolid()) return false;

        for (int x = -4; x <= 4; x++) {
            for (int z = -2; z <= 2; z++) {
                BlockPos floor = base.offset(x, -1, z);
                level.setBlock(floor, Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), Block.UPDATE_ALL);
            }
        }
        for (int y = 0; y <= 6; y++) {
            level.setBlock(base.offset(-3, y, 0), Blocks.CRYING_OBSIDIAN.defaultBlockState(), Block.UPDATE_ALL);
            level.setBlock(base.offset(3, y, 0), Blocks.CRYING_OBSIDIAN.defaultBlockState(), Block.UPDATE_ALL);
        }
        for (int x = -3; x <= 3; x++)
            level.setBlock(base.offset(x, 7, 0), Blocks.CRYING_OBSIDIAN.defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(base, ModBlocks.MIMIC_GATE.get().defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(base.offset(-4, 1, 0), Blocks.SOUL_LANTERN.defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(base.offset(4, 1, 0), Blocks.SOUL_LANTERN.defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(base.offset(0, 8, 0), Blocks.CHAIN.defaultBlockState(), Block.UPDATE_ALL);
        return true;
    }
}
