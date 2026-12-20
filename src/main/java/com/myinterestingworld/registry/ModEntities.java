package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.ArcaneWispEntity;
import com.myinterestingworld.entity.VoidSorcererEntity;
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
    private ModEntities() {}
}