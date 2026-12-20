package com.myinterestingworld.client;

import com.myinterestingworld.entity.DomainBossEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Four unmistakably different boss silhouettes built from custom 3D geometry. */
public class DomainBossModel extends HierarchicalModel<DomainBossEntity> {
 public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation("myinterestingworld","domain_boss"),"main");
 private final ModelPart root,body,head,rightArm,leftArm,rightLeg,leftLeg,crown,rootAntlers,iceCrown,demonHorns,demonWings,mantle;
 public DomainBossModel(ModelPart root){this.root=root;body=root.getChild("body");head=root.getChild("head");rightArm=root.getChild("right_arm");leftArm=root.getChild("left_arm");rightLeg=root.getChild("right_leg");leftLeg=root.getChild("left_leg");crown=head.getChild("crown");rootAntlers=head.getChild("root_antlers");iceCrown=head.getChild("ice_crown");demonHorns=head.getChild("demon_horns");demonWings=body.getChild("demon_wings");mantle=body.getChild("mantle");}
 public static LayerDefinition createBodyLayer(){
  MeshDefinition mesh=new MeshDefinition();PartDefinition r=mesh.getRoot();
  PartDefinition b=r.addOrReplaceChild("body",CubeListBuilder.create().texOffs(16,16).addBox(-6,-7,-3,12,15,6).texOffs(0,38).addBox(-7,-6,-3.5F,14,10,7),PartPose.offset(0,5,0));
  PartDefinition h=r.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,0).addBox(-4,-8,-4,8,8,8).texOffs(32,0).addBox(-3,-3,-5,6,3,1),PartPose.offset(0,-5,0));
  h.addOrReplaceChild("crown",CubeListBuilder.create().texOffs(0,48).addBox(-5,-11,-4,10,3,8).addBox(-4,-15,-1,2,5,2).addBox(2,-15,-1,2,5,2).addBox(-1,-17,-1,2,4,2),PartPose.ZERO);
  h.addOrReplaceChild("root_antlers",CubeListBuilder.create().texOffs(0,48).addBox(-7,-13,-1,2,8,2).addBox(-10,-15,-1,5,2,2).addBox(5,-13,-1,2,8,2).addBox(5,-15,-1,5,2,2).addBox(-1,-17,0,2,7,2),PartPose.ZERO);
  h.addOrReplaceChild("ice_crown",CubeListBuilder.create().texOffs(0,48).addBox(-5,-12,-4,10,3,8).addBox(-4,-18,-1,2,7,2).addBox(-1,-20,-1,2,9,2).addBox(3,-16,-1,2,5,2),PartPose.ZERO);
  h.addOrReplaceChild("demon_horns",CubeListBuilder.create().texOffs(0,48).addBox(-7,-12,-1,3,3,3).addBox(-8,-17,-1,2,6,2).addBox(4,-12,-1,3,3,3).addBox(6,-17,-1,2,6,2),PartPose.ZERO);
  r.addOrReplaceChild("right_arm",CubeListBuilder.create().texOffs(40,16).addBox(-3,-2,-3,6,15,6).texOffs(40,37).addBox(-4,8,-4,8,5,8),PartPose.offset(-8,-3,0));
  r.addOrReplaceChild("left_arm",CubeListBuilder.create().mirror().texOffs(40,16).addBox(-3,-2,-3,6,15,6).texOffs(40,37).addBox(-4,8,-4,8,5,8),PartPose.offset(8,-3,0));
  r.addOrReplaceChild("right_leg",CubeListBuilder.create().texOffs(0,16).addBox(-3,0,-3,6,12,6),PartPose.offset(-3,12,0));
  r.addOrReplaceChild("left_leg",CubeListBuilder.create().mirror().texOffs(0,16).addBox(-3,0,-3,6,12,6),PartPose.offset(3,12,0));
  b.addOrReplaceChild("mantle",CubeListBuilder.create().texOffs(0,56).addBox(-8,-5,-4,16,9,2),PartPose.ZERO);
  b.addOrReplaceChild("demon_wings",CubeListBuilder.create().texOffs(32,52).addBox(-13,-5,1,7,12,2).addBox(6,-5,1,7,12,2).addBox(-15,-8,1,3,5,2).addBox(12,-8,1,3,5,2),PartPose.ZERO);
  return LayerDefinition.create(mesh,64,64);
 }
 @Override public ModelPart root(){return root;}\n @Override public void setupAnim(DomainBossEntity e,float swing,float amount,float age,float yaw,float pitch){
  head.yRot=yaw*Mth.DEG_TO_RAD;head.xRot=pitch*Mth.DEG_TO_RAD;rightLeg.xRot=Mth.cos(swing*.65F)*1.15F*amount;leftLeg.xRot=Mth.cos(swing*.65F+(float)Math.PI)*1.15F*amount;
  body.yRot=Mth.sin(age*.055F)*.035F;rightArm.xRot=Mth.sin(age*.075F)*.09F;leftArm.xRot=-Mth.sin(age*.075F)*.09F;
  if(e.getTarget()!=null){rightArm.xRot-=.28F;leftArm.xRot-=.28F;}
  float attack=e.getAttackAnim(0);rightArm.xRot-=Mth.sin(attack*(float)Math.PI)*1.25F;leftArm.xRot-=Mth.sin(attack*(float)Math.PI)*.65F;
  if(e.hurtTime>0){rightArm.xRot-=.35F;leftArm.xRot-=.35F;}
  float bob=Mth.sin(age*.08F)*.05F;body.y=5+bob;head.y=-5-bob;
  var k=e.kind();crown.visible=k==DomainBossEntity.Kind.FALLEN_KING;rootAntlers.visible=k==DomainBossEntity.Kind.ROOT_MOTHER;iceCrown.visible=k==DomainBossEntity.Kind.FROST_TYRANT;demonHorns.visible=k==DomainBossEntity.Kind.INFERNAL_LORD;demonWings.visible=k==DomainBossEntity.Kind.INFERNAL_LORD;mantle.visible=k==DomainBossEntity.Kind.FALLEN_KING||k==DomainBossEntity.Kind.FROST_TYRANT;
  if(k==DomainBossEntity.Kind.ROOT_MOTHER){leftArm.zRot=Mth.sin(age*.045F)*.12F;rightArm.zRot=-leftArm.zRot;}else{leftArm.zRot=0;rightArm.zRot=0;}
  if(k==DomainBossEntity.Kind.INFERNAL_LORD)demonWings.xRot=Mth.sin(age*.13F)*.18F;else demonWings.xRot=0;
 }
}
