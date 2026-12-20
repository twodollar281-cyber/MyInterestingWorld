package com.myinterestingworld.client;
import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.DomainBossEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class DomainBossRenderer extends MobRenderer<DomainBossEntity,DomainBossModel>{
 private static ResourceLocation texture(String name){return new ResourceLocation(MyInterestingWorld.MOD_ID,"textures/entity/"+name+".png");}
 private static final ResourceLocation KING=texture("fallen_king"),ROOT=texture("root_mother"),FROST=texture("frost_tyrant"),FIRE=texture("infernal_lord"),ASTRAL=texture("astral_warden");
 public DomainBossRenderer(EntityRendererProvider.Context c){super(c,new DomainBossModel(c.bakeLayer(DomainBossModel.LAYER_LOCATION)),.75F);}
 @Override public ResourceLocation getTextureLocation(DomainBossEntity e){return switch(e.kind()){case ROOT_MOTHER->ROOT;case FROST_TYRANT->FROST;case INFERNAL_LORD->FIRE;case ASTRAL_WARDEN->ASTRAL;default->KING;};}
}