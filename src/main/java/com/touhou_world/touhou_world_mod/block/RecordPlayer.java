package com.touhou_world.touhou_world_mod.block;

import com.touhou_world.touhou_world_mod.blockentity.RecordPlayerEntity;
import com.touhou_world.touhou_world_mod.blockentity.Touhou_World_BlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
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
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.network.NetworkHooks;

public class RecordPlayer extends BaseEntityBlock {
    public RecordPlayer(Properties props) {
        super(props);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new RecordPlayerEntity(pos, state);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if(!level.isClientSide()) {

            BlockEntity be = level.getBlockEntity(pos);

            if(be instanceof RecordPlayerEntity machine) {
                NetworkHooks.openScreen((ServerPlayer) player, machine, pos);
            }
        }

        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {

        return createTickerHelper(
                type,
                Touhou_World_BlockEntities.RECORD_PLAYER_ENTITY.get(),
                RecordPlayerEntity::tick);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (state.getBlock() != newState.getBlock()) {

            BlockEntity blockEntity = level.getBlockEntity(pos);

            if (blockEntity instanceof RecordPlayerEntity generator) {

                ItemStackHandler inventory = generator.getInventory();

                for (int i = 0; i < inventory.getSlots(); i++) {

                    Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), inventory.getStackInSlot(i));
                }
            }

            super.onRemove(state, level, pos, newState, movedByPiston);
        }
    }
}