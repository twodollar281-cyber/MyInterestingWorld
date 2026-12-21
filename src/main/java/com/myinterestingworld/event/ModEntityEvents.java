package com.myinterestingworld.event;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.ArcaneWispEntity;
import com.myinterestingworld.entity.VoidSorcererEntity;
import com.myinterestingworld.entity.DomainBossEntity;
import com.myinterestingworld.entity.CitadelGuardianEntity;
import com.myinterestingworld.entity.MimicEntity;
import com.myinterestingworld.registry.ModEntities;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MyInterestingWorld.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEntityEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.ARCANE_WISP.get(), ArcaneWispEntity.createAttributes().build());
        event.put(ModEntities.VOID_SORCERER.get(), VoidSorcererEntity.createAttributes().build());
        event.put(ModEntities.FALLEN_KING.get(), DomainBossEntity.createAttributes().build());
        event.put(ModEntities.ROOT_MOTHER.get(), DomainBossEntity.createAttributes().build());
        event.put(ModEntities.FROST_TYRANT.get(), DomainBossEntity.createAttributes().build());
        event.put(ModEntities.INFERNAL_LORD.get(), DomainBossEntity.createAttributes().build());
        event.put(ModEntities.ASTRAL_WARDEN.get(), DomainBossEntity.createAttributes().build());
        event.put(ModEntities.KING_GUARDIAN.get(), CitadelGuardianEntity.createAttributes().build());
        event.put(ModEntities.ROOT_GUARDIAN.get(), CitadelGuardianEntity.createAttributes().build());
        event.put(ModEntities.FROST_GUARDIAN.get(), CitadelGuardianEntity.createAttributes().build());
        event.put(ModEntities.INFERNAL_GUARDIAN.get(), CitadelGuardianEntity.createAttributes().build());
        event.put(ModEntities.ASTRAL_SENTINEL.get(), CitadelGuardianEntity.createAttributes().build());
        event.put(ModEntities.THE_MIMIC.get(), MimicEntity.createAttributes().build());
    }
    private ModEntityEvents() {}
}