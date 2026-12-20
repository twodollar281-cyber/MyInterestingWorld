package com.myinterestingworld.registry;

import com.myinterestingworld.MyInterestingWorld;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, MyInterestingWorld.MOD_ID);

    public static final RegistryObject<SoundEvent> VOID_SORCERER_AMBIENT = register("void_sorcerer.ambient");
    public static final RegistryObject<SoundEvent> VOID_SORCERER_INTRO = register("void_sorcerer.intro");
    public static final RegistryObject<SoundEvent> VOID_SORCERER_CAST = register("void_sorcerer.cast");
    public static final RegistryObject<SoundEvent> VOID_SORCERER_PHASE = register("void_sorcerer.phase");
    public static final RegistryObject<SoundEvent> VOID_SORCERER_HURT = register("void_sorcerer.hurt");
    public static final RegistryObject<SoundEvent> VOID_SORCERER_DEATH = register("void_sorcerer.death");

    private static RegistryObject<SoundEvent> register(String name) {
        ResourceLocation id = new ResourceLocation(MyInterestingWorld.MOD_ID, name);
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    private ModSounds() {}
}