package com.touhou_world.touhou_world_mod.entity.goal;

import com.touhou_world.touhou_world_mod.entity.maid.MaidDelivery;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;

import java.util.EnumSet;
import java.util.List;

public class ThingsPickupGoal extends Goal {

    private final MaidDelivery mob;
    private ItemEntity targetItem;

    public ThingsPickupGoal(MaidDelivery mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        targetItem = findNearbyItem();
        return targetItem != null;
    }

    @Override
    public boolean canContinueToUse() {
        return targetItem != null && targetItem.isAlive();
    }

    @Override
    public void tick() {
        if (targetItem == null) return;

        mob.getNavigation().moveTo(
                targetItem.getX(),
                targetItem.getY(),
                targetItem.getZ(),
                1.2
        );

        if (mob.distanceTo(targetItem) < 1.5f) {
            pickUpItem(targetItem);
            targetItem = null;
        }
    }

    private ItemEntity findNearbyItem() {
        List<ItemEntity> items = mob.level().getEntitiesOfClass(
                ItemEntity.class,
                mob.getBoundingBox().inflate(24.0) // 半径8ブロック
        );

        for (ItemEntity item : items) {
            if (!item.getItem().isEmpty()) {
                return item;
            }
        }
        return null;
    }

    private void pickUpItem(ItemEntity item) {
        var stack = item.getItem();

        var remaining = mob.insertItemToInventory(stack);

        if (remaining.isEmpty()) {
            item.discard(); // 全部拾った
        } else {
            item.setItem(remaining); // 入らなかった分だけ残す
        }
    }
}
