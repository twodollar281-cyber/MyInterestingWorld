package com.myinterestingworld.event;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.tags.BiomeTags;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Rare forest-night encounter: a wandering Arcane Wisp appears once per player per night. */
@Mod.EventBusSubscriber(modid = MyInterestingWorld.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class NightEncounterEvents {
    private static final String LAST_ENCOUNTER_DAY = "MIWLastForestEncounterDay";

    private NightEncounterEvents() {}

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        Level level = player.level();
        if (level.isClientSide || !level.dimension().equals(Level.OVERWORLD)) return;
        if (!level.isNight() || !level.getBiome(player.blockPosition()).is(BiomeTags.IS_FOREST)) return;

        long day = level.getDayTime() / 24000L;
        if (player.getPersistentData().getLong(LAST_ENCOUNTER_DAY) == day) return;
        if (level.random.nextInt(1200) != 0) return;

        int x = player.blockPosition().getX() + level.random.nextInt(25) - 12;
        int z = player.blockPosition().getZ() + level.random.nextInt(25) - 12;
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
        BlockPos spawnPos = new BlockPos(x, y, z);
        if (!level.isEmptyBlock(spawnPos) || !level.getBlockState(spawnPos.below()).isSolid()) return;

        Entity wisp = ModEntities.ARCANE_WISP.get().create(level);
        if (wisp == null) return;
        wisp.moveTo(x + 0.5D, y, z + 0.5D, level.random.nextFloat() * 360.0F, 0.0F);
        if (level.addFreshEntity(wisp)) {
            player.getPersistentData().putLong(LAST_ENCOUNTER_DAY, day);
            player.displayClientMessage(net.minecraft.network.chat.Component.translatable("event.myinterestingworld.forest_wisp"), true);
        }
    }
}
