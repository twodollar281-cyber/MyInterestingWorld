package com.myinterestingworld.client;

import com.myinterestingworld.entity.DomainBossEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Shared renderer with six individually sculpted silhouettes. Every boss has
 * a dedicated set of geometry parts; only the rig and animation controller are shared.
 */
public class DomainBossModel extends HierarchicalModel<DomainBossEntity> {
 public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation("myinterestingworld","domain_boss"),"main");
 private final ModelPart root,body,head,rightArm,leftArm,rightLeg,leftLeg;
 private final ModelPart kingCrown,kingMantle,kingShoulders;
 private final ModelPart rootAntlers,rootVines,rootShoulders;
 private final ModelPart iceCrown,iceSpikes,iceMantle;
 private final ModelPart demonHorns,demonWings,demonTail,demonShoulders;
 private final ModelPart astralHalo,astralShoulders,astralSigil,astralOrbit;
 public DomainBossModel(ModelPart root){
  this.root=root;body=root.getChild("body");head=root.getChild("head");rightArm=root.getChild("right_arm");leftArm=root.getChild("left_arm");rightLeg=root.getChild("right_leg");leftLeg=root.getChild("left_leg");
  kingCrown=head.getChild("king_crown");rootAntlers=head.getChild("root_antlers");iceCrown=head.getChild("ice_crown");demonHorns=head.getChild("demon_horns");astralHalo=head.getChild("astral_halo");
  kingMantle=body.getChild("king_mantle");kingShoulders=body.getChild("king_shoulders");rootVines=body.getChild("root_vines");rootShoulders=body.getChild("root_shoulders");iceSpikes=body.getChild("ice_spikes");iceMantle=body.getChild("ice_mantle");demonWings=body.getChild("demon_wings");demonTail=body.getChild("demon_tail");demonShoulders=body.getChild("demon_shoulders");astralShoulders=body.getChild("astral_shoulders");astralSigil=body.getChild("astral_sigil");astralOrbit=body.getChild("astral_orbit");
 }
 public static LayerDefinition createBodyLayer(){
  MeshDefinition mesh=new MeshDefinition();PartDefinition r=mesh.getRoot();
  PartDefinition b=r.addOrReplaceChild("body",CubeListBuilder.create().texOffs(16,16).addBox(-6,-7,-3,12,15,6).texOffs(0,38).addBox(-7,-6,-3.5F,14,10,7),PartPose.offset(0,5,0));
  PartDefinition h=r.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,0).addBox(-4,-8,-4,8,8,8).texOffs(32,0).addBox(-3,-3,-5,6,3,1),PartPose.offset(0,-5,0));
  // Fallen King: angular royal crown, broad plated shoulders and a long split cloak.
  h.addOrReplaceChild("king_crown",CubeListBuilder.create().texOffs(0,48).addBox(-5,-11,-4,10,3,8).addBox(-5,-16,-1,2,6,2).addBox(3,-16,-1,2,6,2).addBox(-1,-19,-1,2,7,2).addBox(-7,-12,-1,2,3,2).addBox(5,-12,-1,2,3,2),PartPose.ZERO);
  b.addOrReplaceChild("king_mantle",CubeListBuilder.create().texOffs(0,56).addBox(-8,-5,-4,16,10,2).addBox(-7,4,-3,5,12,1).addBox(2,4,-3,5,12,1),PartPose.ZERO);
  b.addOrReplaceChild("king_shoulders",CubeListBuilder.create().texOffs(32,48).addBox(-10,-7,-3,5,5,6).addBox(5,-7,-3,5,5,6).addBox(-11,-8,-2,3,3,4).addBox(8,-8,-2,3,3,4),PartPose.ZERO);
  // Root Mother: branching antlers, knotted bark pauldrons and six curling roots.
  h.addOrReplaceChild("root_antlers",CubeListBuilder.create().texOffs(0,48).addBox(-7,-13,-1,2,8,2).addBox(-10,-15,-1,5,2,2).addBox(-12,-18,-1,2,5,2).addBox(5,-13,-1,2,8,2).addBox(5,-15,-1,5,2,2).addBox(10,-18,-1,2,5,2).addBox(-1,-17,0,2,7,2),PartPose.ZERO);
  b.addOrReplaceChild("root_vines",CubeListBuilder.create().texOffs(32,48).addBox(-10,-4,0,3,13,3).addBox(7,-4,0,3,13,3).addBox(-12,5,0,3,9,2).addBox(9,5,0,3,9,2).addBox(-5,7,2,2,10,2).addBox(3,7,2,2,10,2),PartPose.ZERO);
  b.addOrReplaceChild("root_shoulders",CubeListBuilder.create().texOffs(0,48).addBox(-10,-7,-3,5,6,6).addBox(5,-7,-3,5,6,6).addBox(-11,-10,-2,3,5,3).addBox(8,-10,-2,3,5,3),PartPose.ZERO);
  // Frost Tyrant: tall ice crown, jagged back crystals and fur mantle.
  h.addOrReplaceChild("ice_crown",CubeListBuilder.create().texOffs(0,48).addBox(-5,-12,-4,10,3,8).addBox(-5,-19,-1,2,8,2).addBox(-1,-22,-1,2,11,2).addBox(3,-18,-1,2,7,2).addBox(-8,-15,0,3,5,2).addBox(5,-15,0,3,5,2),PartPose.ZERO);
  b.addOrReplaceChild("ice_spikes",CubeListBuilder.create().texOffs(32,48).addBox(-8,-10,2,3,9,3).addBox(-4,-12,2,3,12,3).addBox(1,-11,2,3,11,3).addBox(5,-9,2,3,8,3).addBox(-1,-14,3,2,8,2),PartPose.ZERO);
  b.addOrReplaceChild("ice_mantle",CubeListBuilder.create().texOffs(0,56).addBox(-9,-5,-4,18,7,2).addBox(-9,-7,-3,3,4,2).addBox(6,-7,-3,3,4,2),PartPose.ZERO);
  // Infernal Lord: swept horns, bat wings, spined shoulders and segmented tail.
  h.addOrReplaceChild("demon_horns",CubeListBuilder.create().texOffs(0,48).addBox(-7,-12,-1,3,3,3).addBox(-9,-18,-1,2,7,2).addBox(-8,-20,-1,3,3,2).addBox(4,-12,-1,3,3,3).addBox(7,-18,-1,2,7,2).addBox(5,-20,-1,3,3,2),PartPose.ZERO);
  b.addOrReplaceChild("demon_wings",CubeListBuilder.create().texOffs(32,48).addBox(-16,-7,1,8,14,2).addBox(8,-7,1,8,14,2).addBox(-19,-10,1,4,5,2).addBox(15,-10,1,4,5,2).addBox(-15,5,1,7,5,2).addBox(8,5,1,7,5,2),PartPose.ZERO);
  b.addOrReplaceChild("demon_tail",CubeListBuilder.create().texOffs(0,48).addBox(-1,6,3,2,6,2).addBox(-1,11,4,2,5,2).addBox(-2,15,3,4,3,2),PartPose.ZERO);
  b.addOrReplaceChild("demon_shoulders",CubeListBuilder.create().texOffs(0,48).addBox(-11,-7,-3,6,6,6).addBox(5,-7,-3,6,6,6).addBox(-12,-9,-2,3,4,3).addBox(9,-9,-2,3,4,3),PartPose.ZERO);
  // Astral Warden: floating halo, star-shaped pauldrons, luminous chest crest and orbiting shards.
  h.addOrReplaceChild("astral_halo",CubeListBuilder.create().texOffs(0,48).addBox(-7,-13,-1,14,2,2).addBox(-1,-19,-1,2,14,2).addBox(-6,-17,-1,3,3,2).addBox(3,-17,-1,3,3,2).addBox(-6,-7,-1,3,3,2).addBox(3,-7,-1,3,3,2),PartPose.ZERO);
  b.addOrReplaceChild("astral_shoulders",CubeListBuilder.create().texOffs(32,48).addBox(-10,-8,-3,5,5,6).addBox(5,-8,-3,5,5,6).addBox(-12,-6,-2,3,3,3).addBox(9,-6,-2,3,3,3),PartPose.ZERO);
  b.addOrReplaceChild("astral_sigil",CubeListBuilder.create().texOffs(0,48).addBox(-3,-3,-4,6,6,1).addBox(-1,-5,-4,2,10,1).addBox(-5,-1,-4,10,2,1),PartPose.ZERO);
  b.addOrReplaceChild("astral_orbit",CubeListBuilder.create().texOffs(0,48).addBox(-12,-2,0,3,3,3).addBox(9,3,0,3,3,3).addBox(-2,-13,0,3,3,3).addBox(3,10,0,3,3,3),PartPose.ZERO);
  r.addOrReplaceChild("right_arm",CubeListBuilder.create().texOffs(40,16).addBox(-3,-2,-3,6,15,6).texOffs(40,37).addBox(-4,8,-4,8,5,8),PartPose.offset(-8,-3,0));
  r.addOrReplaceChild("left_arm",CubeListBuilder.create().mirror().texOffs(40,16).addBox(-3,-2,-3,6,15,6).texOffs(40,37).addBox(-4,8,-4,8,5,8),PartPose.offset(8,-3,0));
  r.addOrReplaceChild("right_leg",CubeListBuilder.create().texOffs(0,16).addBox(-3,0,-3,6,12,6),PartPose.offset(-3,12,0));
  r.addOrReplaceChild("left_leg",CubeListBuilder.create().mirror().texOffs(0,16).addBox(-3,0,-3,6,12,6),PartPose.offset(3,12,0));
  return LayerDefinition.create(mesh,64,64);
 }
 @Override public ModelPart root(){return root;}
 @Override public void setupAnim(DomainBossEntity e,float swing,float amount,float age,float yaw,float pitch){
  head.yRot=yaw*Mth.DEG_TO_RAD;head.xRot=pitch*Mth.DEG_TO_RAD;
  rightLeg.xRot=Mth.cos(swing*.65F)*1.15F*amount;leftLeg.xRot=Mth.cos(swing*.65F+(float)Math.PI)*1.15F*amount;
  body.yRot=Mth.sin(age*.055F)*.035F;rightArm.xRot=Mth.sin(age*.075F)*.09F;leftArm.xRot=-Mth.sin(age*.075F)*.09F;
  if(e.getTarget()!=null){rightArm.xRot-=.28F;leftArm.xRot-=.28F;}
  float attack=e.getAttackAnim(0);rightArm.xRot-=Mth.sin(attack*(float)Math.PI)*1.25F;leftArm.xRot-=Mth.sin(attack*(float)Math.PI)*.65F;
  if(e.hurtTime>0){rightArm.xRot-=.35F;leftArm.xRot-=.35F;}
  float bob=Mth.sin(age*.08F)*.05F;body.y=5+bob;head.y=-5-bob;
  var k=e.kind();
  kingCrown.visible=k==DomainBossEntity.Kind.FALLEN_KING;kingMantle.visible=k==DomainBossEntity.Kind.FALLEN_KING;kingShoulders.visible=k==DomainBossEntity.Kind.FALLEN_KING;
  rootAntlers.visible=k==DomainBossEntity.Kind.ROOT_MOTHER;rootVines.visible=k==DomainBossEntity.Kind.ROOT_MOTHER;rootShoulders.visible=k==DomainBossEntity.Kind.ROOT_MOTHER;
  iceCrown.visible=k==DomainBossEntity.Kind.FROST_TYRANT;iceSpikes.visible=k==DomainBossEntity.Kind.FROST_TYRANT;iceMantle.visible=k==DomainBossEntity.Kind.FROST_TYRANT;
  demonHorns.visible=k==DomainBossEntity.Kind.INFERNAL_LORD;demonWings.visible=k==DomainBossEntity.Kind.INFERNAL_LORD;demonTail.visible=k==DomainBossEntity.Kind.INFERNAL_LORD;demonShoulders.visible=k==DomainBossEntity.Kind.INFERNAL_LORD;
  astralHalo.visible=k==DomainBossEntity.Kind.ASTRAL_WARDEN;astralShoulders.visible=k==DomainBossEntity.Kind.ASTRAL_WARDEN;astralSigil.visible=k==DomainBossEntity.Kind.ASTRAL_WARDEN;astralOrbit.visible=k==DomainBossEntity.Kind.ASTRAL_WARDEN;
  float pulse=Mth.sin(age*.12F);
  rootVines.xRot=pulse*.045F;rootVines.zRot=Mth.sin(age*.07F)*.06F;
  iceSpikes.xRot=Mth.sin(age*.045F)*.025F;
  demonWings.xRot=Mth.sin(age*.16F)*.22F;demonWings.zRot=Mth.sin(age*.13F)*.08F;
  demonTail.xRot=.25F+Mth.sin(age*.09F)*.12F;
  astralHalo.yRot=age*.025F;astralOrbit.yRot=-age*.055F;astralOrbit.xRot=Mth.sin(age*.04F)*.15F;
  kingMantle.xRot=Mth.sin(age*.06F)*.035F;
  if(k==DomainBossEntity.Kind.ROOT_MOTHER){leftArm.zRot=Mth.sin(age*.045F)*.12F;rightArm.zRot=-leftArm.zRot;}else{leftArm.zRot=0;rightArm.zRot=0;}
 }
}
