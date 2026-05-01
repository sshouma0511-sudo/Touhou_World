package com.touhou_world.touhou_world_mod.block;

import com.touhou_world.touhou_world_mod.blockentity.ChunkLoaderBlockEntity;
import com.touhou_world.touhou_world_mod.blockentity.Touhou_World_BlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class ChunkLoaderBlock extends Block implements EntityBlock {

    public ChunkLoaderBlock(Properties props) {
        super(props);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ChunkLoaderBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {

        return level.isClientSide ? null :
                (lvl, pos, st, be) -> {
                    if (be instanceof ChunkLoaderBlockEntity loader) {
                        ChunkLoaderBlockEntity.tick(lvl, pos, st, loader);
                    }
                };
    }

}
