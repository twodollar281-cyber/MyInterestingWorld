package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.ArcaneWispEntity;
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
                    .sized(0.7F, 0.9F)
                    .clientTrackingRange(8)
                    .build("arcane_wisp"));
    private ModEntities() {}
}
