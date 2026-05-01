package com.touhou_world.touhou_world_mod.entity.goal;

import com.touhou_world.touhou_world_mod.entity.maid.MaidFarmer;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.CropBlock;

import java.util.EnumSet;
import java.util.List;

public class SeedPickupGoal extends Goal {

    private final MaidFarmer mob;
    private ItemEntity targetItem;

    public SeedPickupGoal(MaidFarmer mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        // 近くの種アイテムを探す
        targetItem = findNearbySeed();
        return targetItem != null;
    }

    @Override
    public boolean canContinueToUse() {
        return targetItem != null && targetItem.isAlive();
    }

    @Override
    public void tick() {
        if (targetItem == null) return;

        // アイテムへ移動
        mob.getNavigation().moveTo(
                targetItem.getX(),
                targetItem.getY(),
                targetItem.getZ(),
                1.2
        );

        // 拾える距離に来たら拾う
        if (mob.distanceTo(targetItem) < 1.5f) {
            pickUpItem(targetItem);
            targetItem = null;
        }
    }

    private ItemEntity findNearbySeed() {
        List<ItemEntity> items = mob.level().getEntitiesOfClass(
                ItemEntity.class,
                mob.getBoundingBox().inflate(8.0) // 半径8ブロック
        );

        for (ItemEntity item : items) {
            ItemStack stack = item.getItem();
            if (isSeed(stack)) {
                return item;
            }
        }
        return null;
    }

    private boolean isSeed(ItemStack stack) {
        if (stack.getItem() instanceof BlockItem blockItem) {
            return blockItem.getBlock() instanceof CropBlock;
        }
        return false;
    }

    private void pickUpItem(ItemEntity item) {
        ItemStack stack = item.getItem();

        // インベントリに入れる
        ItemStack remaining = mob.insertItemToInventory(stack);

        if (remaining.isEmpty()) {
            item.discard(); // 完全に拾った
        } else {
            item.setItem(remaining); // 入らなかった分だけ残す
        }
    }
}
