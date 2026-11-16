package com.touhou_world.touhou_world_mod.entity.goal;

import com.touhou_world.touhou_world_mod.entity.maid.MaidFarmer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;

public class FarmWorkGoal extends Goal {

    private final PathfinderMob mob;
    private BlockPos targetPos;

    public FarmWorkGoal(PathfinderMob mob) {
        this.mob = mob;
    }

    @Override
    public boolean canUse() {
        // 近くの畑を探す
        targetPos = findFarmBlock();
        return targetPos != null;
    }

    @Override
    public void tick() {
        if (targetPos == null) return;

        // 畑へ移動
        mob.getNavigation().moveTo(
                targetPos.getX() + 0.5,
                targetPos.getY(),
                targetPos.getZ() + 0.5,
                1.0
        );

        // 近づいたら作業
        if (mob.distanceToSqr(
                targetPos.getX() + 0.5,
                targetPos.getY(),
                targetPos.getZ() + 0.5
        ) < 2.0) {
            workOnFarm(targetPos);
        }
    }

    private BlockPos findFarmBlock() {
        BlockPos mobPos = mob.blockPosition();
        int r = 24;

        // ★ 種を持っているか確認
        boolean hasSeed = ((MaidFarmer) mob).findSeed().isEmpty() == false;

        for (BlockPos pos : BlockPos.betweenClosed(
                mobPos.offset(-r, -4, -r),
                mobPos.offset(r, 4, r)
        )) {
            BlockState state = mob.level().getBlockState(pos);

            // ① 収穫可能な作物（これは種が無くてもOK）
            if (state.getBlock() instanceof CropBlock crop) {
                if (crop.isMaxAge(state)) {
                    return pos;
                }
            }
            // スイートベリー
            if (state.getBlock() instanceof SweetBerryBushBlock) {
                int age = state.getValue(SweetBerryBushBlock.AGE);

                // AGE 2以上で実が収穫可能
                if (age >= 2) {
                    return pos;
                }
            }

            // ② 種を植える → ★ 種が無いならスキップ
            if (hasSeed &&
                    state.isAir() &&
                    mob.level().getBlockState(pos.below()).is(Blocks.FARMLAND)) {
                return pos;
            }
        }
        return null;
    }


    private void workOnFarm(BlockPos pos) {
        Level level = mob.level();
        BlockState state = level.getBlockState(pos);

        // 収穫
        if (state.getBlock() instanceof CropBlock crop && crop.isMaxAge(state)) {
            level.destroyBlock(pos, true);

            return;
        }
        if (state.getBlock() instanceof SweetBerryBushBlock berryBush) {
            int age = state.getValue(SweetBerryBushBlock.AGE);

            if (age >= 2) {
                Block.popResource(level, pos,
                        new ItemStack(Items.SWEET_BERRIES, age == 3 ? 3 : 2));

                level.setBlock(pos,
                        state.setValue(SweetBerryBushBlock.AGE, 1),
                        2);
            }
        }

        // 種を植える
        if (state.isAir() && level.getBlockState(pos.below()).is(Blocks.FARMLAND)) {

            ItemStack seed = ((MaidFarmer) mob).findSeed();
            if (!seed.isEmpty() && seed.getItem() instanceof BlockItem blockItem) {

                BlockState plant = blockItem.getBlock().defaultBlockState();
                level.setBlock(pos, plant, 3);

                seed.shrink(1); // 種を1つ消費
            }
            if (seed.isEmpty()) {
                return;
            }
        }
    }

}
