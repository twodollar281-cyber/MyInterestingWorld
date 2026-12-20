package com.myinterestingworld.client;
import com.myinterestingworld.entity.DomainBossEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class DomainBossRenderer extends MobRenderer<DomainBossEntity,DomainBossModel>{
 private static final ResourceLocation KING=new ResourceLocation("minecraft","textures/entity/zombie/husk.png"),ROOT=new ResourceLocation("minecraft","textures/entity/illager/evoker.png"),FROST=new ResourceLocation("minecraft","textures/entity/skeleton/stray.png"),FIRE=new ResourceLocation("minecraft","textures/entity/piglin/piglin_brute.png"),ASTRAL=new ResourceLocation("minecraft","textures/entity/guardian.png");
 public DomainBossRenderer(EntityRendererProvider.Context c){super(c,new DomainBossModel(c.bakeLayer(DomainBossModel.LAYER_LOCATION)),.75F);}
 @Override public ResourceLocation getTextureLocation(DomainBossEntity e){return switch(e.kind()){case ROOT_MOTHER->ROOT;case FROST_TYRANT->FROST;case INFERNAL_LORD->FIRE;case ASTRAL_WARDEN->ASTRAL;default->KING;};}
}