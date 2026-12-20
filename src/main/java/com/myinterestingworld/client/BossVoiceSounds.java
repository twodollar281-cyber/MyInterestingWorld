package com.myinterestingworld.client;
import com.myinterestingworld.entity.DomainBossEntity;
import com.myinterestingworld.registry.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.RegistryObject;
/** Chooses the locally generated voice track using the player's selected game language. */
public final class BossVoiceSounds {
 private BossVoiceSounds(){}
 public static SoundEvent voice(DomainBossEntity.Kind boss){
  String locale=Minecraft.getInstance().getLanguageManager().getSelected();
  return switch(boss){
   case FALLEN_KING->pick(locale,ModSounds.FALLEN_KING_AZ_AZ,ModSounds.FALLEN_KING_TR_TR,ModSounds.FALLEN_KING_EN_US,ModSounds.FALLEN_KING_RU_RU);
   case ROOT_MOTHER->pick(locale,ModSounds.ROOT_MOTHER_AZ_AZ,ModSounds.ROOT_MOTHER_TR_TR,ModSounds.ROOT_MOTHER_EN_US,ModSounds.ROOT_MOTHER_RU_RU);
   case FROST_TYRANT->pick(locale,ModSounds.FROST_TYRANT_AZ_AZ,ModSounds.FROST_TYRANT_TR_TR,ModSounds.FROST_TYRANT_EN_US,ModSounds.FROST_TYRANT_RU_RU);
   case INFERNAL_LORD->pick(locale,ModSounds.INFERNAL_LORD_AZ_AZ,ModSounds.INFERNAL_LORD_TR_TR,ModSounds.INFERNAL_LORD_EN_US,ModSounds.INFERNAL_LORD_RU_RU);
   case ASTRAL_WARDEN->pick(locale,ModSounds.ASTRAL_WARDEN_AZ_AZ,ModSounds.ASTRAL_WARDEN_TR_TR,ModSounds.ASTRAL_WARDEN_EN_US,ModSounds.ASTRAL_WARDEN_RU_RU);
  };
 }
 public static SoundEvent voidVoice(){String locale=Minecraft.getInstance().getLanguageManager().getSelected();return switch(locale){case "az_az"->ModSounds.VOID_SORCERER_AZ_AZ.get();case "tr_tr"->ModSounds.VOID_SORCERER_TR_TR.get();case "ru_ru"->ModSounds.VOID_SORCERER_RU_RU.get();default->ModSounds.VOID_SORCERER_EN_US.get();};}
 private static SoundEvent pick(String locale,RegistryObject<SoundEvent> az,RegistryObject<SoundEvent> tr,RegistryObject<SoundEvent> en,RegistryObject<SoundEvent> ru){
  return switch(locale){case "az_az"->az.get();case "tr_tr"->tr.get();case "ru_ru"->ru.get();default->en.get();};
 }
}
