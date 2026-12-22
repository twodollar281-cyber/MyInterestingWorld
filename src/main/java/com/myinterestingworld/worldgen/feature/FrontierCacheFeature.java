package com.myinterestingworld.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Small Overworld combat-and-loot sites. They contain only low-tier guards, never bosses. */
public final class FrontierCacheFeature extends Feature<NoneFeatureConfiguration> {
    public FrontierCacheFeature() { super(NoneFeatureConfiguration.CODEC); }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        BlockPos p = level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, ctx.origin());
        if (p.getY() < level.getMinBuildHeight() + 8 || p.getY() > level.getMaxBuildHeight() - 12) return false;
        for (int[] corner : new int[][]{{-6,-5},{6,-5},{-6,5},{6,5}}) {
            BlockPos ground = p.offset(corner[0], -1, corner[1]);
            if (!level.getBlockState(ground).isSolid() || !level.getFluidState(ground).isEmpty()) return false;
        }

        int style = ctx.random().nextInt(3);
        Block floor = style == 0 ? Blocks.MOSSY_COBBLESTONE : style == 1 ? Blocks.COBBLED_DEEPSLATE : Blocks.MOSSY_STONE_BRICKS;
        Block wall = style == 0 ? Blocks.SPRUCE_PLANKS : style == 1 ? Blocks.CRACKED_STONE_BRICKS : Blocks.STONE_BRICKS;
        Block pillar = style == 0 ? Blocks.SPRUCE_LOG : style == 1 ? Blocks.COBBLED_DEEPSLATE_WALL : Blocks.MOSSY_STONE_BRICK_WALL;

        // A broken perimeter and a small central courtyard.
        for (int x = -6; x <= 6; x++) for (int z = -5; z <= 5; z++) {
            if (Math.abs(x) == 6 || Math.abs(z) == 5) {
                if (ctx.random().nextFloat() > .16F) put(level, p.offset(x, -1, z), floor);
                if (ctx.random().nextFloat() > .22F && ((x + z) & 1) == 0)
                    put(level, p.offset(x, 0, z), wall);
            } else if (ctx.random().nextFloat() > .12F) {
                put(level, p.offset(x, -1, z), floor);
            }
        }
        for (int[] c : new int[][]{{-5,-4},{5,-4},{-5,4},{5,4}}) {
            for (int y = 0; y <= 3; y++) put(level, p.offset(c[0], y, c[1]), pillar);
            put(level, p.offset(c[0], 4, c[1]), Blocks.LANTERN);
        }

        // Small shelter / ruined supply hut.
        for (int x = -3; x <= 3; x++) for (int z = -3; z <= 3; z++) {
            if (Math.abs(x) == 3 || Math.abs(z) == 3) {
                for (int y = 0; y <= 2; y++) {
                    boolean doorway = z == 3 && x == 0 && y < 2;
                    if (!doorway && ctx.random().nextFloat() > .12F) put(level, p.offset(x, y, z), wall);
                }
            }
        }
        for (int x = -3; x <= 3; x++) for (int z = -3; z <= 3; z++)
            if (Math.abs(x) + Math.abs(z) <= 4) put(level, p.offset(x, 3, z), style == 0 ? Blocks.SPRUCE_SLAB : Blocks.STONE_BRICK_SLAB);

        BlockPos chestPos = p.offset(0, 0, -1);
        put(level, chestPos, Blocks.CHEST);
        if (level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest) {
            chest.setLootTable(new ResourceLocation("myinterestingworld", "chests/frontier_cache"), ctx.random().nextLong());
        }

        // Two or three deliberately weak guards, placed around the cache.
        int guards = 2 + ctx.random().nextInt(2);
        for (int i = 0; i < guards; i++) {
            int gx = i == 0 ? -4 : i == 1 ? 4 : 0;
            int gz = i == 2 ? 4 : 1;
            Zombie guard = EntityType.ZOMBIE.create(level.getLevel());
            if (guard == null) continue;
            guard.moveTo(p.getX() + gx + .5D, p.getY(), p.getZ() + gz + .5D, ctx.random().nextFloat() * 360F, 0);
            guard.setCustomName(Component.literal("Ruin Guard"));
            guard.setCustomNameVisible(true);
            guard.setPersistenceRequired();
            guard.getAttribute(Attributes.MAX_HEALTH).setBaseValue(14.0D);
            guard.setHealth(14.0F);
            guard.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(2.0D);
            guard.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(.19D);
            guard.getAttribute(Attributes.ARMOR).setBaseValue(1.0D);
            guard.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.LEATHER_HELMET));
            guard.setItemSlot(EquipmentSlot.CHEST, new ItemStack(style == 0 ? Items.LEATHER_CHESTPLATE : Items.CHAINMAIL_CHESTPLATE));
            guard.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.STONE_SWORD));
            guard.setDropChance(EquipmentSlot.HEAD, 0.0F);
            guard.setDropChance(EquipmentSlot.CHEST, 0.0F);
            guard.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
            level.getLevel().addFreshEntity(guard);
        }
        return true;
    }

    private static void put(WorldGenLevel level, BlockPos pos, Block block) {
        if (!level.isOutsideBuildHeight(pos)) level.setBlock(pos, block.defaultBlockState(), 2);
    }
}