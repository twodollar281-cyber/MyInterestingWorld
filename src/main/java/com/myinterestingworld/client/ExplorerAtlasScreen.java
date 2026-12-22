package com.myinterestingworld.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.biome.Biome;
import com.myinterestingworld.entity.DomainBossEntity;
import com.myinterestingworld.entity.VoidSorcererEntity;
import com.myinterestingworld.entity.MimicEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.Structure;
import java.util.Map;

public final class ExplorerAtlasScreen extends Screen {
    private static final int CELLS = 25;
    private static final int CELL_SIZE = 10;
    private static final int MAP_SIZE = CELLS * CELL_SIZE;

    public ExplorerAtlasScreen() {
        super(Component.translatable("atlas.myinterestingworld.header"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            super.render(graphics, mouseX, mouseY, partialTick);
            return;
        }

        int left = (this.width - MAP_SIZE - 44) / 2;
        int top = Math.max(42, (this.height - MAP_SIZE - 90) / 2);
        int mapLeft = left + 22;
        int mapTop = top + 38;
        BlockPos origin = minecraft.player.blockPosition();
        int scale = 8;

        graphics.fill(left, top, left + MAP_SIZE + 44, mapTop + MAP_SIZE + 68, 0xE9161B25);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, top + 12, 0xFFFFD36A);

        for (int row = 0; row < CELLS; row++) {
            for (int col = 0; col < CELLS; col++) {
                int dx = (col - CELLS / 2) * scale;
                int dz = (row - CELLS / 2) * scale;
                int x = origin.getX() + dx;
                int z = origin.getZ() + dz;
                Biome biome = minecraft.level.getBiome(new BlockPos(x, origin.getY(), z)).value();
                int color = biome.getGrassColor(x, z);
                int height = minecraft.level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.WORLD_SURFACE, x, z);
                int shade = Math.max(0, Math.min(35, (height - origin.getY()) / 2));
                int red = Math.min(255, ((color >> 16) & 255) + shade);
                int green = Math.min(255, ((color >> 8) & 255) + shade);
                int blue = Math.min(255, (color & 255) + shade);
                int argb = 0xFF000000 | (red << 16) | (green << 8) | blue;
                int px = mapLeft + col * CELL_SIZE;
                int py = mapTop + row * CELL_SIZE;
                graphics.fill(px, py, px + CELL_SIZE - 1, py + CELL_SIZE - 1, argb);
                Map<Structure, ?> structures = minecraft.level.structureManager()
                        .getAllStructuresAt(new BlockPos(x, height, z));
                if (!structures.isEmpty()) {
                    String id = minecraft.level.registryAccess().registryOrThrow(Registries.STRUCTURE)
                            .getKey(structures.keySet().iterator().next()).getPath();
                    int markerColor = id.contains("village") || id.contains("hamlet") ? 0xFFFFD34D
                            : id.contains("castle") || id.contains("citadel") ? 0xFFE65B5B
                            : id.contains("dungeon") || id.contains("ruin") || id.contains("crypt") ? 0xFFB78BFF
                            : id.contains("gate") || id.contains("portal") ? 0xFF55DDE0
                            : 0xFFF2F2F2;
                    graphics.fill(px + 2, py + 2, px + CELL_SIZE - 2, py + CELL_SIZE - 2, markerColor);
                }
            }
        }


        // Boss markers are drawn from live boss entities in the nearby loaded area.
        // This avoids falsely marking a lair before its boss has actually spawned.
        AABB searchArea = minecraft.player.getBoundingBox().inflate(scale * CELLS / 2.0);
        for (DomainBossEntity boss : minecraft.level.getEntitiesOfClass(DomainBossEntity.class, searchArea)) {
            int color = switch (boss.kind()) {
                case FALLEN_KING -> 0xFFFF4D4D;
                case ROOT_MOTHER -> 0xFF65D46E;
                case FROST_TYRANT -> 0xFF65D8FF;
                case INFERNAL_LORD -> 0xFFFF8A32;
                case ASTRAL_WARDEN -> 0xFFE1A1FF;
            };
            drawBossMarker(graphics, mapLeft, mapTop, origin, boss, scale, color);
        }
        for (VoidSorcererEntity boss : minecraft.level.getEntitiesOfClass(VoidSorcererEntity.class, searchArea)) {
            drawBossMarker(graphics, mapLeft, mapTop, origin, boss, scale, 0xFFB28CFF);
        }
        for (MimicEntity boss : minecraft.level.getEntitiesOfClass(MimicEntity.class, searchArea)) {
            drawBossMarker(graphics, mapLeft, mapTop, origin, boss, scale, 0xFFFF62C8);
        }

        int centerX = mapLeft + (CELLS / 2) * CELL_SIZE;
        int centerY = mapTop + (CELLS / 2) * CELL_SIZE;
        graphics.fill(centerX - 4, centerY - 1, centerX + 5, centerY + 2, 0xFFFFE34D);
        graphics.fill(centerX - 1, centerY - 4, centerX + 2, centerY + 5, 0xFFFFE34D);
        graphics.drawCenteredString(this.font,
                Component.translatable("atlas.myinterestingworld.coordinates", origin.getX(), origin.getY(), origin.getZ()),
                this.width / 2, mapTop + MAP_SIZE + 8, 0xFFE8E8E8);
        graphics.drawCenteredString(this.font,
                Component.translatable("atlas.myinterestingworld.scale", scale * CELLS, minecraft.level.dimension().location()),
                this.width / 2, mapTop + MAP_SIZE + 22, 0xFFB8C7D9);
        graphics.drawCenteredString(this.font,
                Component.translatable("atlas.myinterestingworld.legend"), this.width / 2,
                mapTop + MAP_SIZE + 34, 0xFFFFD36A);
        graphics.drawCenteredString(this.font,
                Component.translatable("atlas.myinterestingworld.marker_legend"), this.width / 2,
                mapTop + MAP_SIZE + 46, 0xFFE8E8E8);
        graphics.drawCenteredString(this.font,
                Component.translatable("atlas.myinterestingworld.boss_legend"), this.width / 2,
                mapTop + MAP_SIZE + 58, 0xFFFF8ACB);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private void drawBossMarker(GuiGraphics graphics, int mapLeft, int mapTop, BlockPos origin,
                                Entity boss, int scale, int color) {
        int col = CELLS / 2 + (int) Math.round((boss.getX() - origin.getX()) / scale);
        int row = CELLS / 2 + (int) Math.round((boss.getZ() - origin.getZ()) / scale);
        if (col < 0 || col >= CELLS || row < 0 || row >= CELLS) return;
        int x = mapLeft + col * CELL_SIZE;
        int y = mapTop + row * CELL_SIZE;
        graphics.fill(x, y, x + CELL_SIZE, y + CELL_SIZE, 0xFF17121B);
        graphics.fill(x + 2, y + 2, x + CELL_SIZE - 2, y + CELL_SIZE - 2, color);
        graphics.fill(x + 4, y + 1, x + 6, y + CELL_SIZE - 1, 0xFFFFFFFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
