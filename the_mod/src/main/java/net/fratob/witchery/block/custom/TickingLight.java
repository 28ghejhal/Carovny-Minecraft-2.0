package net.fratob.witchery.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.state.BlockState;

//Copy methods etc. from Light
public class TickingLight extends LightBlock {

    public TickingLight(Properties pProperties) {
        super(pProperties);
    }

    // Copied from FrostedIceBlock
    @Override
    public void onPlace(BlockState pState, Level pLevel, BlockPos pPos, BlockState pOldState, boolean pMovedByPiston) {
        super.onPlace(pState, pLevel, pPos, pOldState, pMovedByPiston);
                pLevel.scheduleTick(pPos, this, Mth.nextInt(pLevel.getRandom(), 20, 40));
    }

    public void tick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        if (((pState.getValue(LEVEL) > 10) ? (pRandom.nextInt(4) == 0) : (pRandom.nextInt(2) == 0))) {
            boolean StillExists = IsLighting(pState, pLevel, pPos);
            if(StillExists) {
                pLevel.scheduleTick(pPos, this, Mth.nextInt(pRandom, 20, 40));
                }
        } else {
            pLevel.scheduleTick(pPos, this, Mth.nextInt(pRandom, 20, 40));
        }
    }
    
    private boolean IsLighting(BlockState pState, Level pLevel, BlockPos pPos) {
      int i = pState.getValue(LEVEL);
      if (i > 0) {
         pLevel.setBlock(pPos, pState.setValue(LEVEL, Integer.valueOf(i - 1)), 3);
            return true;
      } else {
        pLevel.removeBlock(pPos, false);
            return false;
      }
   }
}