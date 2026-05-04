package com.touhou_world.touhou_world_mod.block;

import com.touhou_world.touhou_world_mod.portal.PortalShape;
import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;

public class GensokyoFireBlock extends FireBlock {

    public GensokyoFireBlock(Properties props) {
        super(props);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        super.onPlace(state, level, pos, oldState, isMoving);
        if (level.isClientSide) return;

        // ★ PortalShape を使ってフレーム判定
        PortalShape shape = new PortalShape(level, pos);

        if (shape.isValid()) {
            // ★ 内側にだけポータルを生成
            shape.createPortal();

            // 火のブロックは不要になるので削除
            level.removeBlock(pos, false);
        }
    }
}
