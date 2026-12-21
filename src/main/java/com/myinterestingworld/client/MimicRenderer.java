package com.myinterestingworld.client;

import com.myinterestingworld.entity.MimicEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public final class MimicRenderer extends MobRenderer<MimicEntity, HumanoidModel<MimicEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("minecraft", "textures/entity/illager/evoker.png");
    public MimicRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.65F);
    }
    @Override
    public ResourceLocation getTextureLocation(MimicEntity entity) { return TEXTURE; }
}
