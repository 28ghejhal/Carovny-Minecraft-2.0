package net.fratob.witchery.block.custom;

import javax.annotation.Nullable;

import net.fratob.witchery.block.entity.DestilleryStationBlockEntity;
import net.fratob.witchery.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;

public class DestilleryStationBlock extends BaseEntityBlock{
    public DestilleryStationBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public RenderShape getRenderShape(BlockState pState) {
        return RenderShape.MODEL;
    }

    // Check when blockstate is changed (destroyed) - drops items
    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pMovedByPiston) {
        if(pState.getBlock() != pNewState.getBlock()) {
            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
            if(blockEntity instanceof DestilleryStationBlockEntity) {
                ((DestilleryStationBlockEntity) blockEntity).drops();
            }
        }
    }

    // Open gui when clicked
    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if(!pLevel.isClientSide()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            if(entity instanceof DestilleryStationBlockEntity) {
                NetworkHooks.openScreen(((ServerPlayer) pPlayer), (DestilleryStationBlockEntity) entity, pPos);
            } else {
                throw new IllegalStateException("Our container provider is missing!");
            }

        }

        return InteractionResult.sidedSuccess(pLevel.isClientSide());
    }

    // Spawn new block entity when placed
    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new DestilleryStationBlockEntity(pPos, pState);
    }

    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState,
            BlockEntityType<T> pBlockEntityType) {
        if(pLevel.isClientSide()) {
            return null;
        }

        // Make (register somehow) a method in DestilleryStationBlockEntity
        return createTickerHelper(pBlockEntityType, ModBlockEntities.DESTILLERY_STATION_BE.get(), (pLevel1, pPos, pState1, pBlockEntity) -> pBlockEntity.tick(pLevel1, pPos, pState1));
    }

}
