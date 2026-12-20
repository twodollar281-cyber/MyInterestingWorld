package com.myinterestingworld.client;

import com.myinterestingworld.MyInterestingWorld;
import com.myinterestingworld.entity.VoidSorcererEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class VoidSorcererModel extends EntityModel<VoidSorcererEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(MyInterestingWorld.MOD_ID, "void_sorcerer"), "main");
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart leftArm;
    private final ModelPart rightArm;

    public VoidSorcererModel(ModelPart root) {
        body = root.getChild("body");
        head = root.getChild("head");
        leftArm = root.getChild("left_arm");
        rightArm = root.getChild("right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16)
                .addBox(-5, 0, -3, 10, 14, 6), PartPose.ZERO);
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-4, -10, -4, 8, 8, 8), PartPose.offset(0, 1, 0));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(40, 16)
                .addBox(-1, -2, -2, 4, 12, 4), PartPose.offset(5, 3, 0));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16)
                .addBox(-3, -2, -2, 4, 12, 4), PartPose.offset(-5, 3, 0));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(VoidSorcererEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * (Mth.PI / 180F);
        head.xRot = headPitch * (Mth.PI / 180F);

        float idle = Mth.sin(ageInTicks * 0.08F) * 0.16F;
        body.y = Mth.sin(ageInTicks * 0.06F) * 0.35F;
        leftArm.xRot = idle - 0.25F;
        rightArm.xRot = -idle - 0.25F;
        leftArm.zRot = 0.08F;
        rightArm.zRot = -0.08F;

        int intro = VoidSorcererEntity.clientIntroAnimationFrames;
        if (intro > 0) {
            float progress = 1.0F - intro / 100.0F;
            float raise = Mth.sin(progress * Mth.PI);
            leftArm.xRot = -0.25F - 1.35F * raise;
            rightArm.xRot = -0.25F - 1.35F * raise;
            leftArm.zRot = 0.18F + 0.12F * raise;
            rightArm.zRot = -0.18F - 0.12F * raise;
            body.y = -0.25F * raise;
        }

        int cast = VoidSorcererEntity.clientCastAnimationFrames;
        if (cast > 0) {
            float progress = 1.0F - cast / 28.0F;
            float pulse = Mth.sin(progress * Mth.PI);
            rightArm.xRot = -2.1F + 0.35F * pulse;
            rightArm.zRot = -0.22F;
            leftArm.xRot = -0.75F * pulse;
            body.yRot = 0.18F * pulse;
        } else {
            body.yRot = 0.0F;
        }

        int phase = VoidSorcererEntity.clientPhaseAnimationFrames;
        if (phase > 0) {
            float progress = 1.0F - phase / 65.0F;
            float flare = Mth.sin(progress * Mth.PI);
            leftArm.xRot = -1.2F * flare;
            rightArm.xRot = -1.2F * flare;
            leftArm.zRot = 0.95F * flare;
            rightArm.zRot = -0.95F * flare;
            body.y = -0.4F * flare;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int light,
                               int overlay, float red, float green, float blue, float alpha) {
        body.render(poseStack, consumer, light, overlay, red, green, blue, alpha);
        head.render(poseStack, consumer, light, overlay, red, green, blue, alpha);
        leftArm.render(poseStack, consumer, light, overlay, red, green, blue, alpha);
        rightArm.render(poseStack, consumer, light, overlay, red, green, blue, alpha);
    }
}