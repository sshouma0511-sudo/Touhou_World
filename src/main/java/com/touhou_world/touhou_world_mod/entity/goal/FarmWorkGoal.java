package com.touhou_world.touhou_world_mod.entity.goal;

import com.touhou_world.touhou_world_mod.entity.maid.MaidFarmer;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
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

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class FarmWorkGoal extends Goal {

    private final PathfinderMob mob;
    private BlockPos targetPos;

    private static final Map<ServerLevel, Map<BlockPos, UUID>> RESERVED_BLOCKS = new WeakHashMap<>();

    private Map<BlockPos, UUID> getReservations() {
        return RESERVED_BLOCKS.computeIfAbsent(
                (ServerLevel) mob.level(),
                level -> new HashMap<>()
        );
    }

    private boolean isReserved(BlockPos pos) {
        UUID owner = getReservations().get(pos);

        return owner != null && !owner.equals(mob.getUUID());
    }

    private void reserve(BlockPos pos) {
        getReservations().put(pos.immutable(), mob.getUUID());
    }

    private void release(BlockPos pos) {
        if (pos == null) return;

        getReservations().remove(pos, mob.getUUID());
    }



    public FarmWorkGoal(PathfinderMob mob) {
        this.mob = mob;
    }

    @Override
    public boolean canUse() {
        if (!(mob.level() instanceof ServerLevel)) return false;

        targetPos = findFarmBlock();

        if (targetPos == null) return false;

        // 作業対象を予約
        reserve(targetPos);

        return true;
    }

    @Override
    public boolean canContinueToUse() {
        return targetPos != null && isWorkTarget(targetPos);
    }

    @Override
    public void start() {
        moveToTarget();
    }

    private void moveToTarget() {
        if (targetPos == null) return;

        mob.getNavigation().moveTo(
                targetPos.getX() + 0.5,
                targetPos.getY() + 1.0,
                targetPos.getZ() + 0.5,
                1.0D
        );
    }

    @Override
    public void tick() {
        if (targetPos == null) return;

        double distance = mob.distanceToSqr(
                targetPos.getX() + 0.5,
                targetPos.getY() + 1.0,
                targetPos.getZ() + 0.5
        );

        if (distance < 4.0D) {

            workOnFarm(targetPos);

            // 作業完了したので予約解除
            release(targetPos);

            targetPos = null;
            return;
        }

        // 経路がなくなった場合だけ再設定
        if (mob.getNavigation().isDone()) {
            moveToTarget();
        }
    }

    @Override
    public void stop() {

        // 予約解除
        release(targetPos);

        targetPos = null;

        mob.getNavigation().stop();
    }

    private boolean isWorkTarget(BlockPos pos) {
        BlockState state = mob.level().getBlockState(pos);

        if (state.getBlock() instanceof CropBlock crop) {
            return crop.isMaxAge(state);
        }

        if (state.getBlock() instanceof SweetBerryBushBlock) {
            return state.getValue(SweetBerryBushBlock.AGE) >= 2;
        }

        return state.isAir()
                && mob.level().getBlockState(pos.below()).is(Blocks.FARMLAND)
                && !((MaidFarmer) mob).findSeed().isEmpty();
    }

    private BlockPos findFarmBlock() {
        BlockPos mobPos = mob.blockPosition();
        int r = 24;

        boolean hasSeed = !((MaidFarmer) mob).findSeed().isEmpty();

        BlockPos nearest = null;
        double nearestDistance = Double.MAX_VALUE;

        for (BlockPos pos : BlockPos.betweenClosed(
                mobPos.offset(-r, -4, -r),
                mobPos.offset(r, 4, r)
        )) {

            // 他のメイドが予約済みなら無視
            if (isReserved(pos)) continue;

            BlockState state = mob.level().getBlockState(pos);

            boolean canWork = false;

            // 成長済み作物
            if (state.getBlock() instanceof CropBlock crop) {
                canWork = crop.isMaxAge(state);
            }

            // スイートベリー
            else if (state.getBlock() instanceof SweetBerryBushBlock) {
                canWork = state.getValue(SweetBerryBushBlock.AGE) >= 2;
            }

            // 種植え
            else if (hasSeed &&
                    state.isAir() &&
                    mob.level().getBlockState(pos.below()).is(Blocks.FARMLAND)) {
                canWork = true;
            }

            if (!canWork) continue;

            double distance = mob.distanceToSqr(
                    pos.getX() + 0.5,
                    pos.getY() + 1.0,
                    pos.getZ() + 0.5
            );

            // 最も近い作業対象を選択
            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearest = pos.immutable();
            }
        }

        return nearest;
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
