package com.myinterestingworld.client;
import com.myinterestingworld.entity.DomainBossEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
public class DomainBossModel extends HumanoidModel<DomainBossEntity>{
 public DomainBossModel(ModelPart root){super(root);}
 @Override public void setupAnim(DomainBossEntity entity,float limbSwing,float limbSwingAmount,float age,float netHeadYaw,float headPitch){
  super.setupAnim(entity,limbSwing,limbSwingAmount,age,netHeadYaw,headPitch);
  float pulse=Mth.sin(age*.08F)*.07F;
  body.yRot=pulse;
  rightArm.xRot+=Mth.sin(age*.11F)*.08F;
  leftArm.xRot-=Mth.sin(age*.11F)*.08F;
  if(entity.hurtTime>0){rightArm.xRot-=.12F;leftArm.xRot-=.12F;}
 }
}