package com.myinterestingworld.client;
import com.myinterestingworld.entity.MimicEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
public final class MimicModel extends HierarchicalModel<MimicEntity> {
 public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation("myinterestingworld","the_mimic"),"main");
 private final ModelPart root,body,head,hat,collar,rightArm,leftArm,rightLeg,leftLeg,bowTie;
 public MimicModel(ModelPart root){this.root=root;body=root.getChild("body");head=root.getChild("head");hat=head.getChild("hat");collar=body.getChild("ruffle_collar");rightArm=root.getChild("right_arm");leftArm=root.getChild("left_arm");rightLeg=root.getChild("right_leg");leftLeg=root.getChild("left_leg");bowTie=body.getChild("bow_tie");}
 public static LayerDefinition createBodyLayer(){
  MeshDefinition mesh=new MeshDefinition();PartDefinition r=mesh.getRoot();
  PartDefinition b=r.addOrReplaceChild("body",CubeListBuilder.create().texOffs(0,32).addBox(-5,-7,-3,10,14,6).texOffs(0,52).addBox(-6,-5,-3.5F,12,8,1),PartPose.offset(0,5,0));
  PartDefinition h=r.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,0).addBox(-4.5F,-8,-4,9,8,8).texOffs(34,0).addBox(-4,-6,-4.5F,8,6,1),PartPose.offset(0,-5,0));
  h.addOrReplaceChild("hat",CubeListBuilder.create().texOffs(36,16).addBox(-5,-9,-4,10,2,8).addBox(-3,-17,-3,6,8,6).addBox(-1,-20,-1,2,4,2),PartPose.ZERO);
  b.addOrReplaceChild("ruffle_collar",CubeListBuilder.create().texOffs(0,18).addBox(-7,-8,-4,14,3,8).addBox(-8,-7,-3,16,2,6).addBox(-6,-9,-4,12,2,8),PartPose.ZERO);
  b.addOrReplaceChild("bow_tie",CubeListBuilder.create().texOffs(42,28).addBox(-4,-3,-4,3,4,1).addBox(1,-3,-4,3,4,1).addBox(-1,-2,-4.5F,2,2,1),PartPose.offset(0,-5,0));
  r.addOrReplaceChild("right_arm",CubeListBuilder.create().texOffs(32,32).addBox(-3,-2,-3,6,14,6).texOffs(32,52).addBox(-3,9,-3,6,4,6),PartPose.offset(-8,-3,0));
  r.addOrReplaceChild("left_arm",CubeListBuilder.create().mirror().texOffs(32,32).addBox(-3,-2,-3,6,14,6).texOffs(32,52).addBox(-3,9,-3,6,4,6),PartPose.offset(8,-3,0));
  r.addOrReplaceChild("right_leg",CubeListBuilder.create().texOffs(0,32).addBox(-2.5F,0,-2.5F,5,12,5),PartPose.offset(-3,12,0));
  r.addOrReplaceChild("left_leg",CubeListBuilder.create().mirror().texOffs(0,32).addBox(-2.5F,0,-2.5F,5,12,5),PartPose.offset(3,12,0));
  return LayerDefinition.create(mesh,64,64);
 }
 @Override public ModelPart root(){return root;}
 @Override public void setupAnim(MimicEntity e,float swing,float amount,float age,float yaw,float pitch){
  head.yRot=yaw*Mth.DEG_TO_RAD;head.xRot=pitch*Mth.DEG_TO_RAD;
  rightLeg.xRot=Mth.cos(swing*.65F)*1.2F*amount;leftLeg.xRot=-rightLeg.xRot;
  rightArm.xRot=-.12F+Mth.cos(swing*.65F+(float)Math.PI)*.65F*amount;leftArm.xRot=-.12F+Mth.cos(swing*.65F)*.65F*amount;
  body.zRot=Mth.sin(age*.08F)*.035F;hat.zRot=Mth.sin(age*.055F)*.045F;collar.y=Mth.sin(age*.12F)*.25F;bowTie.yRot=Mth.sin(age*.16F)*.08F;
  if(e.getTarget()!=null){rightArm.xRot-=.18F;leftArm.xRot-=.18F;}
  float attack=e.getAttackAnim(0);rightArm.xRot-=Mth.sin(attack*(float)Math.PI)*1.1F;leftArm.xRot-=Mth.sin(attack*(float)Math.PI)*.8F;
  body.xRot=e.isDecoy()?.08F:0;head.zRot=e.isDecoy()?Mth.sin(age*.18F)*.12F:Mth.sin(age*.07F)*.025F;
 }
}
