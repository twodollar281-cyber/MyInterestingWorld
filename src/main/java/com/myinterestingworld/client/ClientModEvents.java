package com.myinterestingworld.client;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.registry.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MyInterestingWorld.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ArcaneWispModel.LAYER_LOCATION, ArcaneWispModel::createBodyLayer);
        event.registerLayerDefinition(VoidSorcererModel.LAYER_LOCATION, VoidSorcererModel::createBodyLayer);
        event.registerLayerDefinition(DomainBossModel.LAYER_LOCATION, DomainBossModel::createBodyLayer);
        event.registerLayerDefinition(MimicModel.LAYER_LOCATION, MimicModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.ARCANE_WISP.get(), ArcaneWispRenderer::new);
        event.registerEntityRenderer(ModEntities.VOID_SORCERER.get(), VoidSorcererRenderer::new);
        event.registerEntityRenderer(ModEntities.FALLEN_KING.get(), DomainBossRenderer::new);
        event.registerEntityRenderer(ModEntities.ROOT_MOTHER.get(), DomainBossRenderer::new);
        event.registerEntityRenderer(ModEntities.FROST_TYRANT.get(), DomainBossRenderer::new);
        event.registerEntityRenderer(ModEntities.INFERNAL_LORD.get(), DomainBossRenderer::new);
        event.registerEntityRenderer(ModEntities.ASTRAL_WARDEN.get(), DomainBossRenderer::new);
        event.registerEntityRenderer(ModEntities.THE_MIMIC.get(), MimicRenderer::new);
        event.registerEntityRenderer(ModEntities.KING_GUARDIAN.get(), CitadelGuardianRenderer::new);
        event.registerEntityRenderer(ModEntities.ROOT_GUARDIAN.get(), CitadelGuardianRenderer::new);
        event.registerEntityRenderer(ModEntities.FROST_GUARDIAN.get(), CitadelGuardianRenderer::new);
        event.registerEntityRenderer(ModEntities.INFERNAL_GUARDIAN.get(), CitadelGuardianRenderer::new);
        event.registerEntityRenderer(ModEntities.ASTRAL_SENTINEL.get(), CitadelGuardianRenderer::new);
    }
    private ClientModEvents() {}
}