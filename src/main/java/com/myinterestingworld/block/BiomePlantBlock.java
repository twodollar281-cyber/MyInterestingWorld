package com.myinterestingworld.block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
public final class BiomePlantBlock extends Block {
 public BiomePlantBlock(BlockBehaviour.Properties properties){super(properties);}
 @Override public boolean canSurvive(BlockState state,LevelReader level,BlockPos pos){
  BlockState below=level.getBlockState(pos.below());
  return below.isSolid() && below.getFluidState().isEmpty();
 }
}