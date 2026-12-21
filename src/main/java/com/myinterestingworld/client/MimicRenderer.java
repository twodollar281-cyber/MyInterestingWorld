package com.myinterestingworld.client;

import com.myinterestingworld.entity.MimicEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public final class MimicRenderer extends MobRenderer<MimicEntity, MimicModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("myinterestingworld", "textures/entity/the_mimic.png");

    public MimicRenderer(EntityRendererProvider.Context context) {
        super(context, new MimicModel(context.bakeLayer(MimicModel.LAYER_LOCATION)), 0.72F);
    }

    @Override
    public ResourceLocation getTextureLocation(MimicEntity entity) {
        return TEXTURE;
    }
}
