package com.myinterestingworld.client;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.VoidSorcererEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class VoidSorcererRenderer extends MobRenderer<VoidSorcererEntity, VoidSorcererModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(MyInterestingWorld.MOD_ID, "textures/entity/void_sorcerer.png");

    public VoidSorcererRenderer(EntityRendererProvider.Context context) {
        super(context, new VoidSorcererModel(context.bakeLayer(VoidSorcererModel.LAYER_LOCATION)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(VoidSorcererEntity entity) {
        return TEXTURE;
    }
}
