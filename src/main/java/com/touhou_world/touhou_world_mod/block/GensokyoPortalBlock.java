package com.touhou_world.touhou_world_mod.block;

import com.touhou_world.touhou_world_mod.world.Touhou_World_Dimensions;
import com.touhou_world.touhou_world_mod.world.Touhou_World_Teleporters;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GensokyoPortalBlock extends Block {

    public GensokyoPortalBlock(Properties props) {
        super(props);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!level.isClientSide && entity instanceof ServerPlayer player) {

            if (player.level().dimension() == Level.OVERWORLD) {
                // オーバーワールド → 幻想郷
                Touhou_World_Teleporters.teleportToMyDimension(player);

            } else if (player.level().dimension() == Touhou_World_Dimensions.GENSOKYO_DIMENSION_KEY) {
                // 幻想郷 → オーバーワールド
                Touhou_World_Teleporters.teleportToOverworld(player);
            }
        }
    }

}
