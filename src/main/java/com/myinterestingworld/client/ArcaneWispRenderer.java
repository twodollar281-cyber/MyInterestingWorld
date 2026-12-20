package com.myinterestingworld.client;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.ArcaneWispEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ArcaneWispRenderer extends MobRenderer<ArcaneWispEntity, ArcaneWispModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(MyInterestingWorld.MOD_ID, "textures/entity/arcane_wisp.png");

    public ArcaneWispRenderer(EntityRendererProvider.Context context) {
        super(context, new ArcaneWispModel(context.bakeLayer(ArcaneWispModel.LAYER_LOCATION)), 0.35F);
    }

    @Override
    public ResourceLocation getTextureLocation(ArcaneWispEntity entity) {
        return TEXTURE;
    }
}
