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

/** Custom hooded void mage rig with layered robes, shoulder armor and floating rune rings. */
public class VoidSorcererModel extends EntityModel<VoidSorcererEntity> {
 public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(MyInterestingWorld.MOD_ID,"void_sorcerer"),"main");
 private final ModelPart body,head,leftArm,rightArm,hood,robePanels,shoulders,runeHalo,waistSigil;
 public VoidSorcererModel(ModelPart root){body=root.getChild("body");head=root.getChild("head");leftArm=root.getChild("left_arm");rightArm=root.getChild("right_arm");hood=head.getChild("hood");robePanels=body.getChild("robe_panels");shoulders=body.getChild("shoulders");runeHalo=body.getChild("rune_halo");waistSigil=body.getChild("waist_sigil");}
 public static LayerDefinition createBodyLayer(){
  MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
  PartDefinition body=root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(16,16).addBox(-5,0,-3,10,14,6).texOffs(0,36).addBox(-6,7,-3.5F,12,8,7),PartPose.ZERO);
  PartDefinition head=root.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,0).addBox(-4,-10,-4,8,8,8).texOffs(32,0).addBox(-3,-4,-5,6,3,1),PartPose.offset(0,1,0));
  head.addOrReplaceChild("hood",CubeListBuilder.create().texOffs(0,48).addBox(-5,-11,-4,10,4,9).addBox(-6,-8,-3,2,7,7).addBox(4,-8,-3,2,7,7).addBox(-4,-13,-2,8,3,6),PartPose.ZERO);
  body.addOrReplaceChild("robe_panels",CubeListBuilder.create().texOffs(32,36).addBox(-6,11,-4,5,9,1).addBox(1,11,-4,5,9,1).addBox(-5,14,3,10,7,1),PartPose.ZERO);
  body.addOrReplaceChild("shoulders",CubeListBuilder.create().texOffs(0,48).addBox(-8,0,-3,4,5,6).addBox(4,0,-3,4,5,6).addBox(-9,-2,-2,3,3,4).addBox(6,-2,-2,3,3,4),PartPose.ZERO);
  body.addOrReplaceChild("rune_halo",CubeListBuilder.create().texOffs(0,48).addBox(-10,2,2,2,2,2).addBox(8,2,2,2,2,2).addBox(-1,-4,2,2,2,2).addBox(-1,11,2,2,2,2),PartPose.ZERO);
  body.addOrReplaceChild("waist_sigil",CubeListBuilder.create().texOffs(40,0).addBox(-2,6,-4,4,4,1).addBox(-1,5,-4,2,6,1),PartPose.ZERO);
  root.addOrReplaceChild("left_arm",CubeListBuilder.create().texOffs(40,16).addBox(-1,-2,-2,4,12,4).texOffs(40,36).addBox(-2,7,-3,6,5,6),PartPose.offset(5,3,0));
  root.addOrReplaceChild("right_arm",CubeListBuilder.create().texOffs(40,16).addBox(-3,-2,-2,4,12,4).texOffs(40,36).addBox(-4,7,-3,6,5,6),PartPose.offset(-5,3,0));
  return LayerDefinition.create(mesh,64,64);
 }
 @Override public void setupAnim(VoidSorcererEntity e,float swing,float amount,float age,float yaw,float pitch){
  head.yRot=yaw*Mth.DEG_TO_RAD;head.xRot=pitch*Mth.DEG_TO_RAD;
  float idle=Mth.sin(age*.08F)*.16F;body.y=Mth.sin(age*.06F)*.35F;
  leftArm.xRot=idle-.25F;rightArm.xRot=-idle-.25F;leftArm.zRot=.08F;rightArm.zRot=-.08F;
  hood.yRot=Mth.sin(age*.035F)*.025F;robePanels.xRot=Mth.sin(age*.055F)*.035F;
  runeHalo.yRot=age*.035F;runeHalo.xRot=Mth.sin(age*.045F)*.12F;waistSigil.yRot=-age*.06F;
  int intro=VoidSorcererEntity.clientIntroAnimationFrames;
  if(intro>0){float progress=1.0F-intro/100.0F;float raise=Mth.sin(progress*Mth.PI);leftArm.xRot=-.25F-1.35F*raise;rightArm.xRot=-.25F-1.35F*raise;leftArm.zRot=.18F+.12F*raise;rightArm.zRot=-.18F-.12F*raise;body.y=-.25F*raise;}
  int cast=VoidSorcererEntity.clientCastAnimationFrames;
  if(cast>0){float progress=1.0F-cast/28.0F;float pulse=Mth.sin(progress*Mth.PI);rightArm.xRot=-2.1F+.35F*pulse;rightArm.zRot=-.22F;leftArm.xRot=-.75F*pulse;body.yRot=.18F*pulse;}else body.yRot=0;
  int phase=VoidSorcererEntity.clientPhaseAnimationFrames;
  if(phase>0){float progress=1.0F-phase/65.0F;float flare=Mth.sin(progress*Mth.PI);leftArm.xRot=-1.2F*flare;rightArm.xRot=-1.2F*flare;leftArm.zRot=.95F*flare;rightArm.zRot=-.95F*flare;body.y=-.4F*flare;}
 }
 @Override public void renderToBuffer(PoseStack pose,VertexConsumer consumer,int light,int overlay,float red,float green,float blue,float alpha){body.render(pose,consumer,light,overlay,red,green,blue,alpha);head.render(pose,consumer,light,overlay,red,green,blue,alpha);leftArm.render(pose,consumer,light,overlay,red,green,blue,alpha);rightArm.render(pose,consumer,light,overlay,red,green,blue,alpha);}
}
