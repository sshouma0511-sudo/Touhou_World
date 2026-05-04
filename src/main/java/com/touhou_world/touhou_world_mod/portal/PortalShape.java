package com.touhou_world.touhou_world_mod.portal;

import com.touhou_world.touhou_world_mod.block.GensokyoPortalBlock;
import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class PortalShape {

    private final Level level;
    private final Direction.Axis axis;
    private final BlockPos bottomLeft;
    private final int width;
    private final int height;

    public PortalShape(Level level, BlockPos firePos) {
        this.level = level;
        System.out.println("PortalShape");
        // X軸かZ軸か判定
        boolean xFrame =
                isFrame(firePos.relative(Direction.EAST)) ||
                        isFrame(firePos.relative(Direction.WEST));

        boolean zFrame =
                isFrame(firePos.relative(Direction.NORTH)) ||
                        isFrame(firePos.relative(Direction.SOUTH));

        if (xFrame && !zFrame) {
            this.axis = Direction.Axis.X;
            System.out.println("axis X");
        } else if (zFrame && !xFrame) {
            this.axis = Direction.Axis.Z;
            System.out.println("axis Z");
        } else {
            // 両方ある or 両方ない → バニラ同様に X を優先
            this.axis = Direction.Axis.X;
            System.out.println("axis XZ");
        }

        // 左下を探す
        this.bottomLeft = findBottomLeft(firePos);

        // 幅と高さを測る
        this.width = countWidth();
        this.height = countHeight();
    }

    private boolean isFrame(BlockPos pos) {
        return level.getBlockState(pos)
                .is(Touhou_World_Blocks.GENSOKYO_PORTAL_FRAME_BLOCK.get());
    }

    private BlockPos findBottomLeft(BlockPos firePos) {
        BlockPos pos = firePos;

        // 下へ
        while (isFrame(pos.below())) {
            pos = pos.below();
        }

        // 左へ
        Direction left = axis == Direction.Axis.X ? Direction.WEST : Direction.NORTH;
        while (isFrame(pos.relative(left))) {
            pos = pos.relative(left);
        }
        System.out.println("BottomLeft: " + pos);
        return pos;
    }

    private int countWidth() {
        int count = 0;
        Direction right = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;

        while (isFrame(bottomLeft.relative(right, count + 1))) {
            count++;
        }
        System.out.println("Width: " + count);
        return count;
    }

    private int countHeight() {
        int count = 0;

        while (isFrame(bottomLeft.above(count + 1))) {
            count++;
        }
        System.out.println("Height: " + count);
        return count;
    }

    public boolean isValid() {
        // 最小サイズ（Aether と同じく自由だが最低 2×3）
        if (width < 2 || height < 3) {
            return false;
        }
        System.out.println("Allow");
        Direction right = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;

        // 内側が空気 or 火 ならOK
        for (int x = 1; x < width; x++) {
            for (int y = 1; y < height; y++) {
                BlockPos inside = bottomLeft.relative(right, x).above(y);

                if (!level.getBlockState(inside).isAir()
                        && !level.getBlockState(inside).is(net.minecraft.world.level.block.Blocks.FIRE)
                        && !level.getBlockState(inside).is(Touhou_World_Blocks.GENSOKYO_FIRE_BLOCK.get())
                ) {
                    return false;
                }
                System.out.println("X: " + x + " Y: " + y + " Com");
            }
        }

        return true;
    }

    public void createPortal() {
        Direction right = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;

        // ★ ポータルの向きを決定（バニラと同じ）
        Direction facing = (axis == Direction.Axis.X)
                ? Direction.NORTH   // X軸ポータル → 南北向き
                : Direction.EAST;   // Z軸ポータル → 東西向き

        BlockState portalState =
                Touhou_World_Blocks.GENSOKYO_PORTAL_BLOCK.get()
                        .defaultBlockState()
                        .setValue(GensokyoPortalBlock.FACING, facing);

        for (int x = 1; x < width; x++) {
            for (int y = 1; y < height; y++) {
                BlockPos portalPos = bottomLeft.relative(right, x).above(y);

                level.setBlock(portalPos, portalState, 3);
            }
        }
    }

}
