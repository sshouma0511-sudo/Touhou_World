package com.touhou_world.touhou_world_mod.block.scarlet_devil_mansion;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

public class ScarletDevilMansionBrickStairBlock extends StairBlock {

    public ScarletDevilMansionBrickStairBlock(BlockState baseState, Properties properties) {
        // これだけで FACING, HALF, SHAPE(階段の形) のすべてが自動で有効になります
        super(baseState, properties);
    }

    // 他のメソッド（getShape, createBlockStateDefinitionなど）は
    // 特殊なことをしない限り、一切書かないでください。

    @Override
    public MapColor getMapColor(BlockState state, BlockGetter level, BlockPos pos, MapColor defaultColor) {
        return MapColor.COLOR_RED;
    }
}