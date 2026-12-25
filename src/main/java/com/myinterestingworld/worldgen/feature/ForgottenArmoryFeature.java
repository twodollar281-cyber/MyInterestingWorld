package com.myinterestingworld.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** A rare ruined armory that rewards exploration with useful mid- and late-game gear. */
public final class ForgottenArmoryFeature extends Feature<NoneFeatureConfiguration> {
    public ForgottenArmoryFeature() { super(NoneFeatureConfiguration.CODEC); }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        BlockPos p = level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, ctx.origin());
        if (p.getY() < level.getMinBuildHeight() + 8 || p.getY() > level.getMaxBuildHeight() - 10) return false;
        for (int[] c : new int[][]{{-5,-4},{5,-4},{-5,4},{5,4}}) {
            BlockPos ground = p.offset(c[0], -1, c[1]);
            if (!level.getBlockState(ground).isSolid() || !level.getFluidState(ground).isEmpty()) return false;
        }

        Block stone = ctx.random().nextBoolean() ? Blocks.MOSSY_STONE_BRICKS : Blocks.CRACKED_STONE_BRICKS;
        Block trim = ctx.random().nextBoolean() ? Blocks.COBBLED_DEEPSLATE : Blocks.MOSSY_COBBLESTONE;

        // Broken stone courtyard with a partly collapsed armory.
        for (int x=-5; x<=5; x++) for (int z=-4; z<=4; z++) {
            if (ctx.random().nextFloat() > .13F) put(level, p.offset(x,0,z), stone);
            if ((Math.abs(x)==5 || Math.abs(z)==4) && ctx.random().nextFloat() > .34F)
                put(level, p.offset(x,1,z), trim);
        }
        for (int[] c : new int[][]{{-4,-3},{4,-3},{-4,3},{4,3}}) {
            for (int y=1; y<=3; y++) put(level,p.offset(c[0],y,c[1]),Blocks.CHISELED_STONE_BRICKS);
            put(level,p.offset(c[0],4,c[1]),Blocks.LANTERN);
        }

        // A roofed inner room, with a deliberately broken roofline.
        for (int x=-2; x<=2; x++) for (int z=-2; z<=2; z++) {
            if (Math.abs(x)==2 || Math.abs(z)==2) {
                for (int y=1; y<=3; y++) {
                    boolean doorway = z==2 && x==0 && y<=2;
                    if (!doorway && ctx.random().nextFloat() > .08F)
                        put(level,p.offset(x,y,z), y==3 ? stone : trim);
                }
            }
            if (ctx.random().nextFloat() > .27F)
                put(level,p.offset(x,4,z),Blocks.STONE_BRICK_SLAB);
        }
        put(level,p.offset(-1,1,0),Blocks.SMITHING_TABLE);
        put(level,p.offset(1,1,0),Blocks.GRINDSTONE);
        put(level,p.offset(0,1,-1),Blocks.CHEST);
        if (level.getBlockEntity(p.offset(0,1,-1)) instanceof ChestBlockEntity chest) {
            chest.setLootTable(new ResourceLocation("myinterestingworld","chests/forgotten_armory"),ctx.random().nextLong());
        }
        return true;
    }

    private static void put(WorldGenLevel level, BlockPos pos, Block block) {
        if (!level.isOutsideBuildHeight(pos)) {
            var old = level.getBlockState(pos);
            if (old.isAir() || old.canBeReplaced()) level.setBlock(pos,block.defaultBlockState(),2);
        }
    }
}