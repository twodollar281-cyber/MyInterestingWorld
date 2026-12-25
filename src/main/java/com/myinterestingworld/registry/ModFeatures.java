package com.myinterestingworld.registry;
import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.worldgen.feature.UmbralRuinFeature;
import com.myinterestingworld.worldgen.feature.AstralTempleFeature;
import com.myinterestingworld.worldgen.feature.SettlerHamletFeature;
import com.myinterestingworld.worldgen.feature.MimicEntranceFeature;
import com.myinterestingworld.worldgen.feature.WayfarerShrineFeature;
import com.myinterestingworld.worldgen.feature.RangerWatchtowerFeature;
import com.myinterestingworld.worldgen.feature.WandererCampFeature;
import com.myinterestingworld.worldgen.feature.FrontierCacheFeature;
import com.myinterestingworld.worldgen.feature.ForgottenArmoryFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public final class ModFeatures {
 public static final DeferredRegister<Feature<?>> FEATURES=DeferredRegister.create(ForgeRegistries.FEATURES,MyInterestingWorld.MOD_ID);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> UMBRAL_RUIN=FEATURES.register("umbral_ruin",UmbralRuinFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> ASTRAL_TEMPLE=FEATURES.register("astral_temple",AstralTempleFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> SETTLER_HAMLET=FEATURES.register("settler_hamlet",SettlerHamletFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> MIMIC_ENTRANCE=FEATURES.register("mimic_entrance",MimicEntranceFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> WAYFARER_SHRINE=FEATURES.register("wayfarer_shrine",WayfarerShrineFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> RANGER_WATCHTOWER=FEATURES.register("ranger_watchtower",RangerWatchtowerFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> WANDERER_CAMP=FEATURES.register("wanderer_camp",WandererCampFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> FRONTIER_CACHE=FEATURES.register("frontier_cache",FrontierCacheFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> FORGOTTEN_ARMORY=FEATURES.register("forgotten_armory",ForgottenArmoryFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> BIOME_GROUND=FEATURES.register("biome_ground",com.myinterestingworld.worldgen.feature.BiomeGroundFeature::new);
 public static final RegistryObject<Feature<NoneFeatureConfiguration>> BIOME_FLORA=FEATURES.register("biome_flora",com.myinterestingworld.worldgen.feature.BiomeFloraFeature::new);
 private ModFeatures(){}
}