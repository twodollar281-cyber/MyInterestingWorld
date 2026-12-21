package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.ArcaneWispEntity;
import com.myinterestingworld.entity.VoidSorcererEntity;
import com.myinterestingworld.entity.DomainBossEntity;
import com.myinterestingworld.entity.CitadelGuardianEntity;
import com.myinterestingworld.entity.MimicEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MyInterestingWorld.MOD_ID);
    public static final RegistryObject<EntityType<ArcaneWispEntity>> ARCANE_WISP =
            ENTITY_TYPES.register("arcane_wisp", () -> EntityType.Builder
                    .of(ArcaneWispEntity::new, MobCategory.MONSTER)
                    .sized(0.7F, 0.9F).clientTrackingRange(8).build("arcane_wisp"));
    public static final RegistryObject<EntityType<VoidSorcererEntity>> VOID_SORCERER =
            ENTITY_TYPES.register("void_sorcerer", () -> EntityType.Builder
                    .of(VoidSorcererEntity::new, MobCategory.MONSTER)
                    .sized(1.1F, 2.8F).clientTrackingRange(12).fireImmune().build("void_sorcerer"));
    public static final RegistryObject<EntityType<DomainBossEntity>> FALLEN_KING = ENTITY_TYPES.register("fallen_king", () -> EntityType.Builder.of(DomainBossEntity::new, MobCategory.MONSTER).sized(.9F,2.9F).clientTrackingRange(12).fireImmune().build("fallen_king"));
    public static final RegistryObject<EntityType<DomainBossEntity>> ROOT_MOTHER = ENTITY_TYPES.register("root_mother", () -> EntityType.Builder.of(DomainBossEntity::new, MobCategory.MONSTER).sized(1.5F,3.2F).clientTrackingRange(12).build("root_mother"));
    public static final RegistryObject<EntityType<DomainBossEntity>> FROST_TYRANT = ENTITY_TYPES.register("frost_tyrant", () -> EntityType.Builder.of(DomainBossEntity::new, MobCategory.MONSTER).sized(1.1F,3.0F).clientTrackingRange(12).build("frost_tyrant"));
    public static final RegistryObject<EntityType<DomainBossEntity>> INFERNAL_LORD = ENTITY_TYPES.register("infernal_lord", () -> EntityType.Builder.of(DomainBossEntity::new, MobCategory.MONSTER).sized(1.3F,3.1F).clientTrackingRange(12).fireImmune().build("infernal_lord"));
    public static final RegistryObject<EntityType<CitadelGuardianEntity>> KING_GUARDIAN = ENTITY_TYPES.register("king_guardian", () -> EntityType.Builder.of(CitadelGuardianEntity::new, MobCategory.MONSTER).sized(.72F,2.15F).clientTrackingRange(10).build("king_guardian"));
    public static final RegistryObject<EntityType<CitadelGuardianEntity>> ROOT_GUARDIAN = ENTITY_TYPES.register("root_guardian", () -> EntityType.Builder.of(CitadelGuardianEntity::new, MobCategory.MONSTER).sized(.82F,2.25F).clientTrackingRange(10).build("root_guardian"));
    public static final RegistryObject<EntityType<CitadelGuardianEntity>> FROST_GUARDIAN = ENTITY_TYPES.register("frost_guardian", () -> EntityType.Builder.of(CitadelGuardianEntity::new, MobCategory.MONSTER).sized(.72F,2.2F).clientTrackingRange(10).build("frost_guardian"));
    public static final RegistryObject<EntityType<CitadelGuardianEntity>> INFERNAL_GUARDIAN = ENTITY_TYPES.register("infernal_guardian", () -> EntityType.Builder.of(CitadelGuardianEntity::new, MobCategory.MONSTER).sized(.82F,2.25F).clientTrackingRange(10).fireImmune().build("infernal_guardian"));
    public static final RegistryObject<EntityType<CitadelGuardianEntity>> ASTRAL_SENTINEL = ENTITY_TYPES.register("astral_sentinel", () -> EntityType.Builder.of(CitadelGuardianEntity::new, MobCategory.MONSTER).sized(.78F,2.35F).clientTrackingRange(12).build("astral_sentinel"));
    public static final RegistryObject<EntityType<DomainBossEntity>> ASTRAL_WARDEN = ENTITY_TYPES.register("astral_warden", () -> EntityType.Builder.of(DomainBossEntity::new, MobCategory.MONSTER).sized(1.45F,3.4F).clientTrackingRange(16).build("astral_warden"));
    public static final RegistryObject<EntityType<MimicEntity>> THE_MIMIC = ENTITY_TYPES.register("the_mimic", () -> EntityType.Builder.of(MimicEntity::new, MobCategory.MONSTER).sized(0.95F, 2.75F).clientTrackingRange(16).fireImmune().build("the_mimic"));
    private ModEntities() {}
}