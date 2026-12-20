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

    public static final RegistryObject<SoundEvent> FALLEN_KING_AZ_AZ = register("bosses.fallen_king.az_az");
    public static final RegistryObject<SoundEvent> FALLEN_KING_TR_TR = register("bosses.fallen_king.tr_tr");
    public static final RegistryObject<SoundEvent> FALLEN_KING_EN_US = register("bosses.fallen_king.en_us");
    public static final RegistryObject<SoundEvent> FALLEN_KING_RU_RU = register("bosses.fallen_king.ru_ru");
    public static final RegistryObject<SoundEvent> ROOT_MOTHER_AZ_AZ = register("bosses.root_mother.az_az");
    public static final RegistryObject<SoundEvent> ROOT_MOTHER_TR_TR = register("bosses.root_mother.tr_tr");
    public static final RegistryObject<SoundEvent> ROOT_MOTHER_EN_US = register("bosses.root_mother.en_us");
    public static final RegistryObject<SoundEvent> ROOT_MOTHER_RU_RU = register("bosses.root_mother.ru_ru");
    public static final RegistryObject<SoundEvent> FROST_TYRANT_AZ_AZ = register("bosses.frost_tyrant.az_az");
    public static final RegistryObject<SoundEvent> FROST_TYRANT_TR_TR = register("bosses.frost_tyrant.tr_tr");
    public static final RegistryObject<SoundEvent> FROST_TYRANT_EN_US = register("bosses.frost_tyrant.en_us");
    public static final RegistryObject<SoundEvent> FROST_TYRANT_RU_RU = register("bosses.frost_tyrant.ru_ru");
    public static final RegistryObject<SoundEvent> INFERNAL_LORD_AZ_AZ = register("bosses.infernal_lord.az_az");
    public static final RegistryObject<SoundEvent> INFERNAL_LORD_TR_TR = register("bosses.infernal_lord.tr_tr");
    public static final RegistryObject<SoundEvent> INFERNAL_LORD_EN_US = register("bosses.infernal_lord.en_us");
    public static final RegistryObject<SoundEvent> INFERNAL_LORD_RU_RU = register("bosses.infernal_lord.ru_ru");

    public static final RegistryObject<SoundEvent> VOID_SORCERER_AZ_AZ = register("bosses.void_sorcerer.az_az");
    public static final RegistryObject<SoundEvent> VOID_SORCERER_TR_TR = register("bosses.void_sorcerer.tr_tr");
    public static final RegistryObject<SoundEvent> VOID_SORCERER_EN_US = register("bosses.void_sorcerer.en_us");
    public static final RegistryObject<SoundEvent> VOID_SORCERER_RU_RU = register("bosses.void_sorcerer.ru_ru");\n\n    public static final RegistryObject<SoundEvent> ASTRAL_WARDEN_AZ_AZ = register("bosses.astral_warden.az_az");\n    public static final RegistryObject<SoundEvent> ASTRAL_WARDEN_TR_TR = register("bosses.astral_warden.tr_tr");\n    public static final RegistryObject<SoundEvent> ASTRAL_WARDEN_EN_US = register("bosses.astral_warden.en_us");\n    public static final RegistryObject<SoundEvent> ASTRAL_WARDEN_RU_RU = register("bosses.astral_warden.ru_ru");

    private static RegistryObject<SoundEvent> register(String name) {
        ResourceLocation id = new ResourceLocation(MyInterestingWorld.MOD_ID, name);
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    private ModSounds() {}
}