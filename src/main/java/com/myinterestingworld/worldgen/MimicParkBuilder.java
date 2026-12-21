package com.myinterestingworld.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class MimicParkBuilder {
    private MimicParkBuilder() {}

    public static void build(ServerLevel level) {
        BlockPos center = new BlockPos(0, 99, 0);
        if (!level.getBlockState(center).isAir()) return;

        // A broad, abandoned midway with cracked paths and a ruined ticket plaza.
        for (int x = -64; x <= 64; x++) for (int z = -64; z <= 64; z++) {
            level.setBlock(new BlockPos(x, 98, z), ((x + z) & 7) == 0
                    ? Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState()
                    : Blocks.DEEPSLATE_TILES.defaultBlockState(), Block.UPDATE_ALL);
        }
        for (int z = -64; z <= 64; z++) for (int x = -3; x <= 3; x++)
            level.setBlock(new BlockPos(x, 99, z), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), Block.UPDATE_ALL);

        // Broken ticket booth and entrance arch.
        for (int x : new int[]{-9, 9}) for (int y = 0; y <= 8; y++)
            level.setBlock(new BlockPos(x, 99 + y, -18), y == 8 ? Blocks.CHAIN.defaultBlockState() : Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), Block.UPDATE_ALL);
        for (int x = -9; x <= 9; x++) level.setBlock(new BlockPos(x, 107, -18), Blocks.CHAIN.defaultBlockState(), Block.UPDATE_ALL);
        booth(level, -18, -8);
        booth(level, 18, -8);

        // Circus tent and central stage.
        for (int y = 0; y < 12; y++) {
            int radius = 15 - y;
            for (int x = -radius; x <= radius; x++) for (int z = 18 - radius; z <= 18 + radius; z++) {
                if (Math.max(Math.abs(x), Math.abs(z - 18)) == radius)
                    level.setBlock(new BlockPos(x, 99 + y, z), ((x + z) & 1) == 0
                            ? Blocks.RED_WOOL.defaultBlockState() : Blocks.BLACK_WOOL.defaultBlockState(), Block.UPDATE_ALL);
            }
        }
        for (int x = -4; x <= 4; x++) for (int z = 14; z <= 22; z++)
            level.setBlock(new BlockPos(x, 99, z), Blocks.POLISHED_BLACKSTONE.defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(new BlockPos(0, 100, 18), Blocks.JACK_O_LANTERN.defaultBlockState(), Block.UPDATE_ALL);

        // Ferris wheel silhouette: dark iron frame, redstone lamps and a broken hub.
        for (int degree = 0; degree < 360; degree += 10) {
            double a = Math.toRadians(degree);
            int x = 30 + (int)Math.round(Math.cos(a) * 19);
            int y = 99 + 24 + (int)Math.round(Math.sin(a) * 19);
            level.setBlock(new BlockPos(x, y, 0), degree % 30 == 0
                    ? Blocks.REDSTONE_LAMP.defaultBlockState() : Blocks.CHAIN.defaultBlockState(), Block.UPDATE_ALL);
        }
        for (int y = 99; y <= 123; y++) {
            level.setBlock(new BlockPos(30, y, 0), Blocks.CHAIN.defaultBlockState(), Block.UPDATE_ALL);
            level.setBlock(new BlockPos(30, y, 1), Blocks.CHAIN.defaultBlockState(), Block.UPDATE_ALL);
        }
        level.setBlock(new BlockPos(30, 123, 0), Blocks.CRYING_OBSIDIAN.defaultBlockState(), Block.UPDATE_ALL);

        // Mirror maze: narrow corridors with glass panes and blind corners.
        for (int x = -42; x <= -20; x++) for (int z = -12; z <= 12; z++) {
            if (x == -42 || x == -20 || z == -12 || z == 12 || (x % 5 == 0 && z % 3 != 0))
                level.setBlock(new BlockPos(x, 99, z), Blocks.IRON_BARS.defaultBlockState(), Block.UPDATE_ALL);
            if (x == -42 || x == -20 || z == -12 || z == 12)
                level.setBlock(new BlockPos(x, 100, z), Blocks.TINTED_GLASS.defaultBlockState(), Block.UPDATE_ALL);
        }
        for (int x = -60; x <= 60; x += 12) for (int z : new int[]{-48, 48}) {
            level.setBlock(new BlockPos(x, 99, z), Blocks.SOUL_LANTERN.defaultBlockState(), Block.UPDATE_ALL);
            level.setBlock(new BlockPos(x, 100, z), Blocks.CHAIN.defaultBlockState(), Block.UPDATE_ALL);
        }
        level.setBlock(new BlockPos(0, 99, 0), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), Block.UPDATE_ALL);
    }

    private static void booth(ServerLevel level, int x, int z) {
        for (int dx = -3; dx <= 3; dx++) for (int dz = -2; dz <= 2; dz++) {
            level.setBlock(new BlockPos(x + dx, 99, z + dz), Blocks.DARK_OAK_PLANKS.defaultBlockState(), Block.UPDATE_ALL);
            if (Math.abs(dx) == 3 || Math.abs(dz) == 2)
                for (int y = 1; y <= 4; y++) level.setBlock(new BlockPos(x + dx, 99 + y, z + dz), Blocks.DARK_OAK_PLANKS.defaultBlockState(), Block.UPDATE_ALL);
        }
        level.setBlock(new BlockPos(x, 100, z), Blocks.BARREL.defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(new BlockPos(x, 104, z), Blocks.REDSTONE_LAMP.defaultBlockState(), Block.UPDATE_ALL);
    }
}
