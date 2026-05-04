package com.touhou_world.touhou_world_mod.event;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class ModFireEvents {

    @SubscribeEvent
    public static void onFirePlaced(BlockEvent.EntityPlaceEvent event) {

        // ブロックが置かれたワールド
        Level level = (Level) event.getLevel();

        // 置かれたブロックが「バニラの火」かチェック
        if (event.getPlacedBlock().getBlock() == Blocks.FIRE) {

            BlockPos pos = event.getPos();

            // フレームが完成しているかチェック
            if (isValidFrame(level, pos)) {

                // ポータル生成（Touhou_World_Blocks に統一）
                level.setBlock(
                        pos,
                        Touhou_World_Blocks.GENSOKYO_FIRE_BLOCK.get().defaultBlockState(),
                        3
                );
            }
        }
    }

    private static boolean isValidFrame(Level level, BlockPos pos) {

        // フレームブロックが周囲にあるか簡易チェック
        return level.getBlockState(pos.below()).is(Touhou_World_Blocks.GENSOKYO_PORTAL_FRAME_BLOCK.get());
    }
}