package com.myinterestingworld.client;

import com.myinterestingworld.entity.MimicEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** A custom ringmaster-clown silhouette for The Mimic. */
public final class MimicModel extends HierarchicalModel<MimicEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation("myinterestingworld", "the_mimic"), "main");
    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg;
    private final ModelPart hat, collar, bowTie, shoulderPuffs, grin;

    public MimicModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.hat = head.getChild("hat");
        this.grin = head.getChild("grin");
        this.collar = body.getChild("collar");
        this.bowTie = body.getChild("bow_tie");
        this.shoulderPuffs = body.getChild("shoulder_puffs");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4, -8, -4, 8, 8, 8)
                        .texOffs(32, 0).addBox(-4, -2, -4.5F, 8, 3, 1),
                PartPose.offset(0, -7, 0));
        head.addOrReplaceChild("hat",
                CubeListBuilder.create().texOffs(0, 16).addBox(-5, -1, -5, 10, 2, 10)
                        .addBox(-3, -11, -3, 6, 10, 6)
                        .addBox(-4, -12, -4, 8, 2, 8),
                PartPose.ZERO);
        head.addOrReplaceChild("grin",
                CubeListBuilder.create().texOffs(32, 5).addBox(-2, -1, -4.9F, 4, 1, 1),
                PartPose.offset(0, 0, 0));

        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 32).addBox(-5, -3, -3, 10, 13, 6)
                        .texOffs(32, 32).addBox(-5, 8, -3, 10, 3, 6),
                PartPose.offset(0, 1, 0));
        body.addOrReplaceChild("collar",
                CubeListBuilder.create().texOffs(0, 52)
                        .addBox(-7, -4, -4, 14, 3, 8)
                        .addBox(-6, -5, -3, 12, 2, 6),
                PartPose.ZERO);
        body.addOrReplaceChild("bow_tie",
                CubeListBuilder.create().texOffs(44, 16)
                        .addBox(-4, -1, -4, 3, 3, 1).addBox(1, -1, -4, 3, 3, 1)
                        .addBox(-1, 0, -4.5F, 2, 2, 2),
                PartPose.offset(0, -1, 0));
        body.addOrReplaceChild("shoulder_puffs",
                CubeListBuilder.create().texOffs(32, 40)
                        .addBox(-8, -3, -3, 4, 5, 6).addBox(4, -3, -3, 4, 5, 6),
                PartPose.ZERO);

        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(40, 20).addBox(-3, -2, -3, 6, 13, 6),
                PartPose.offset(-7, -4, 0));
        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create().mirror().texOffs(40, 20).addBox(-3, -2, -3, 6, 13, 6),
                PartPose.offset(7, -4, 0));
        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(0, 32).addBox(-3, 0, -3, 6, 12, 6),
                PartPose.offset(-3, 12, 0));
        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().mirror().texOffs(0, 32).addBox(-3, 0, -3, 6, 12, 6),
                PartPose.offset(3, 12, 0));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(MimicEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        float sway = Mth.sin(ageInTicks * 0.075F);
        rightLeg.xRot = Mth.cos(limbSwing * 0.65F) * 1.1F * limbSwingAmount;
        leftLeg.xRot = Mth.cos(limbSwing * 0.65F + (float)Math.PI) * 1.1F * limbSwingAmount;
        rightArm.xRot = Mth.cos(limbSwing * 0.55F + (float)Math.PI) * 0.8F * limbSwingAmount + sway * 0.12F;
        leftArm.xRot = Mth.cos(limbSwing * 0.55F) * 0.8F * limbSwingAmount - sway * 0.12F;
        if (entity.getTarget() != null) {
            rightArm.xRot -= 0.35F;
            leftArm.xRot -= 0.35F;
        }
        if (entity.hurtTime > 0) {
            rightArm.zRot = -0.28F;
            leftArm.zRot = 0.28F;
        } else {
            rightArm.zRot = Mth.sin(ageInTicks * 0.09F) * 0.08F;
            leftArm.zRot = -rightArm.zRot;
        }
        body.yRot = sway * 0.035F;
        hat.zRot = Mth.sin(ageInTicks * 0.06F) * 0.035F;
        collar.xRot = Mth.sin(ageInTicks * 0.08F) * 0.025F;
        bowTie.zRot = Mth.sin(ageInTicks * 0.12F) * 0.08F;
        shoulderPuffs.y = -3 + Mth.sin(ageInTicks * 0.1F) * 0.15F;
    }
}
