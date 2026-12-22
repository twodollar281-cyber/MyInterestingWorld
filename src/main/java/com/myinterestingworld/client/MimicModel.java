package com.myinterestingworld.client;

import com.myinterestingworld.entity.MimicEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** A lanky, hunched carnival predator with a crooked jester silhouette. */
public final class MimicModel extends HierarchicalModel<MimicEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation("myinterestingworld", "the_mimic"), "main");

    private final ModelPart root, body, head, hat, collar, jaw;
    private final ModelPart rightArm, leftArm, rightLeg, leftLeg, bowTie;
    private final ModelPart rightHand, leftHand;

    public MimicModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        head = root.getChild("head");
        hat = head.getChild("hat");
        jaw = head.getChild("jaw");
        collar = body.getChild("ruffle_collar");
        bowTie = body.getChild("bow_tie");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        rightHand = rightArm.getChild("hand");
        leftHand = leftArm.getChild("hand");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();

        PartDefinition b = r.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 32).addBox(-4.5F, -8, -3, 9, 15, 6)
                        .texOffs(0, 53).addBox(-5.5F, -5, -3.5F, 11, 7, 1),
                PartPose.offset(0, 5, 0));

        PartDefinition h = r.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5, -9, -4.5F, 10, 9, 9)
                        .texOffs(38, 0).addBox(-4.5F, -6, -5, 9, 5, 1)
                        .texOffs(38, 7).addBox(-5.5F, -7, -2, 1, 4, 4)
                        .texOffs(48, 7).addBox(4.5F, -7, -2, 1, 4, 4),
                PartPose.offset(0, -7, 0));

        h.addOrReplaceChild("jaw",
                CubeListBuilder.create().texOffs(38, 16)
                        .addBox(-4, -1, -4.8F, 8, 3, 1)
                        .texOffs(38, 21).addBox(-3, 1, -4.7F, 6, 1, 1),
                PartPose.offset(0, -1, 0));

        // A crooked two-point jester cap, with dangling bells.
        h.addOrReplaceChild("hat",
                CubeListBuilder.create()
                        .texOffs(36, 27).addBox(-6, -10, -5, 12, 2, 10)
                        .texOffs(36, 39).addBox(-4, -17, -3, 8, 8, 7)
                        .texOffs(52, 39).addBox(-8, -19, -2, 4, 3, 4)
                        .texOffs(52, 46).addBox(4, -16, -2, 4, 3, 4)
                        .texOffs(56, 27).addBox(-7, -21, -1, 2, 4, 2)
                        .texOffs(56, 33).addBox(5, -18, -1, 2, 4, 2),
                PartPose.ZERO);

        // Wide, jagged collar makes the shoulders look unnaturally broad.
        b.addOrReplaceChild("ruffle_collar",
                CubeListBuilder.create()
                        .texOffs(0, 18).addBox(-7, -9, -4, 14, 3, 8)
                        .texOffs(0, 18).addBox(-8, -8, -3, 16, 2, 6)
                        .texOffs(0, 18).addBox(-6, -11, -4, 12, 2, 8),
                PartPose.ZERO);
        b.addOrReplaceChild("bow_tie",
                CubeListBuilder.create().texOffs(42, 53)
                        .addBox(-4, -3, -4, 3, 4, 1)
                        .addBox(1, -3, -4, 3, 4, 1)
                        .addBox(-1, -2, -4.5F, 2, 2, 1),
                PartPose.offset(0, -5, 0));

        PartDefinition ra = r.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(32, 32)
                        .addBox(-2.5F, -2, -2.5F, 5, 17, 5),
                PartPose.offset(-7, -2, 0));
        ra.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(32, 54)
                        .addBox(-3, 0, -3, 6, 5, 6)
                        .texOffs(48, 54).addBox(-3, 4, -2, 2, 3, 2)
                        .addBox(1, 4, -2, 2, 3, 2),
                PartPose.offset(0, 13, 0));

        PartDefinition la = r.addOrReplaceChild("left_arm",
                CubeListBuilder.create().mirror().texOffs(32, 32)
                        .addBox(-2.5F, -2, -2.5F, 5, 17, 5),
                PartPose.offset(7, -2, 0));
        la.addOrReplaceChild("hand", CubeListBuilder.create().mirror().texOffs(32, 54)
                        .addBox(-3, 0, -3, 6, 5, 6)
                        .texOffs(48, 54).addBox(-3, 4, -2, 2, 3, 2)
                        .addBox(1, 4, -2, 2, 3, 2),
                PartPose.offset(0, 13, 0));

        r.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(0, 32).addBox(-2, 0, -2, 4, 14, 4),
                PartPose.offset(-2.8F, 12, 0));
        r.addOrReplaceChild("left_leg",
                CubeListBuilder.create().mirror().texOffs(0, 32).addBox(-2, 0, -2, 4, 14, 4),
                PartPose.offset(2.8F, 12, 0));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(MimicEntity e, float swing, float amount, float age, float yaw, float pitch) {
        head.yRot = yaw * Mth.DEG_TO_RAD;
        head.xRot = pitch * Mth.DEG_TO_RAD;
        float walk = Mth.cos(swing * .62F) * amount;
        rightLeg.xRot = walk * 1.05F;
        leftLeg.xRot = -walk * 1.05F;
        rightArm.xRot = -.18F - walk * .55F;
        leftArm.xRot = -.18F + walk * .55F;

        float pulse = Mth.sin(age * .09F);
        body.y = 5 + Mth.sin(age * .07F) * .22F;
        body.zRot = pulse * .055F;
        body.xRot = .08F + Mth.sin(age * .045F) * .035F;
        head.zRot = Mth.sin(age * .065F) * .055F;
        hat.zRot = -.08F + Mth.sin(age * .08F) * .09F;
        hat.xRot = Mth.sin(age * .055F) * .04F;
        collar.y = -Mth.sin(age * .13F) * .22F;
        bowTie.yRot = Mth.sin(age * .17F) * .16F;
        jaw.xRot = e.getTarget() != null ? .16F + Mth.sin(age * .22F) * .08F : .025F;

        if (e.getTarget() != null) {
            rightArm.xRot -= .32F;
            leftArm.xRot -= .22F;
            rightArm.zRot = -.16F;
            leftArm.zRot = .16F;
        } else {
            rightArm.zRot = -.08F + Mth.sin(age * .11F) * .07F;
            leftArm.zRot = .08F - Mth.sin(age * .12F) * .07F;
        }

        float slash = Mth.sin(e.getAttackAnim(0) * (float) Math.PI);
        rightArm.xRot -= slash * 1.45F;
        leftArm.xRot -= slash * .9F;
        rightHand.xRot = -.18F + slash * .45F;
        leftHand.xRot = -.18F + slash * .35F;

        if (e.isDecoy()) {
            body.xRot = .18F + Mth.sin(age * .29F) * .09F;
            body.zRot = Mth.sin(age * .23F) * .14F;
            head.zRot = Mth.sin(age * .25F) * .23F;
            head.xRot += Mth.sin(age * .18F) * .11F;
            rightArm.xRot = -.42F + Mth.sin(age * .2F) * .32F;
            leftArm.xRot = -.42F - Mth.sin(age * .22F) * .32F;
            rightArm.zRot = -.22F;
            leftArm.zRot = .22F;
            rightLeg.xRot = Mth.sin(age * .17F) * .16F;
            leftLeg.xRot = -rightLeg.xRot;
        }
    }
}