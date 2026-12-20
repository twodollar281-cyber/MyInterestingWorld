package com.myinterestingworld.client;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.ArcaneWispEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity封.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class ArcaneWispModel extends EntityModel<ArcaneWispEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(MyInterestingWorld.MOD_ID, "arcane_wisp"), "main");
    private final ModelPart body;

    public ArcaneWispModel(ModelPart root) {
        this.body = root.getChild("body");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-5.0F, -5.0F, -3.0F, 10.0F, 10.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 18).addBox(-3.0F, 4.0F, -2.0F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(ArcaneWispEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        body.y = (float)Math.sin(ageInTicks * 0.08F) * 1.5F;
        body.yRot = (float)Math.sin(ageInTicks * 0.04F) * 0.12F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight,
                               int packedOverlay, float red, float green, float blue, float alpha) {
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
