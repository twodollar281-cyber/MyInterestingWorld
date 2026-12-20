package com.myinterestingworld.client;
import com.myinterestingworld.entity.CitadelGuardianEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class CitadelGuardianRenderer extends MobRenderer<CitadelGuardianEntity,HumanoidModel<CitadelGuardianEntity>>{
 private static final ResourceLocation KING=new ResourceLocation("minecraft","textures/entity/skeleton/wither_skeleton.png");
 private static final ResourceLocation ROOT=new ResourceLocation("minecraft","textures/entity/illager/vindicator.png");
 private static final ResourceLocation FROST=new ResourceLocation("minecraft","textures/entity/skeleton/stray.png");
 private static final ResourceLocation FIRE=new ResourceLocation("minecraft","textures/entity/piglin/piglin_brute.png");
 public CitadelGuardianRenderer(EntityRendererProvider.Context c){super(c,new HumanoidModel<>(c.bakeLayer(ModelLayers.PLAYER)),.45F);}
 @Override public ResourceLocation getTextureLocation(CitadelGuardianEntity e){return switch(e.kind()){case ROOT->ROOT;case FROST->FROST;case INFERNAL->FIRE;default->KING;};}
}
