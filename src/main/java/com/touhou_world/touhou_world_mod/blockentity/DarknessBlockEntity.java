package com.touhou_world.touhou_world_mod.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DarknessBlockEntity extends BlockEntity {

    private int ticks = 0;

    public DarknessBlockEntity(BlockPos pos, BlockState state) {
        super(Touhou_World_BlockEntities.DARKNESS_BLOCK_ENTITY.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, DarknessBlockEntity be) {
        if (level.isClientSide) return;

        be.ticks++;

        if (be.ticks >= 30*20) { // 100tick = 5秒
            level.destroyBlock(pos, false); // ドロップなしで破壊
        }
    }
}

