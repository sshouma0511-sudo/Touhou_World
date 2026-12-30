package com.touhou_world.touhou_world_mod.entity.goal;

import com.touhou_world.touhou_world_mod.entity.maid.MaidDelivery;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.AABB;

import java.util.*;

public class ThingsPickupGoal extends Goal {

    private final MaidDelivery mob;
    private ItemEntity targetItem;

    // ディメンションごとのアイテム予約管理
    private static final Map<ServerLevel, Map<UUID, UUID>> RESERVED_ITEMS =
            new WeakHashMap<>();

    // 回収タイムアウト
    private int pickupTicks = 0;
    private static final int MAX_PICKUP_TICKS = 200;

    public ThingsPickupGoal(MaidDelivery mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    // 予約情報を取得
    private Map<UUID, UUID> getReservations() {
        return RESERVED_ITEMS.computeIfAbsent(
                (ServerLevel) mob.level(),
                level -> new HashMap<>()
        );
    }

    // 他のメイドが予約しているか
    private boolean isReserved(ItemEntity item) {
        UUID owner = getReservations().get(item.getUUID());

        return owner != null && !owner.equals(mob.getUUID());
    }

    // アイテムを予約
    private void reserve(ItemEntity item) {
        getReservations().put(item.getUUID(), mob.getUUID());
    }

    // 予約解除
    private void release(ItemEntity item) {
        if (item == null) return;

        getReservations().remove(item.getUUID(), mob.getUUID());
    }

    @Override
    public boolean canUse() {
        if (!(mob.level() instanceof ServerLevel)) return false;

        targetItem = findNearbyItem();

        if (targetItem == null) return false;

        reserve(targetItem);
        pickupTicks = 0;

        return true;
    }

    @Override
    public boolean canContinueToUse() {
        return targetItem != null
                && targetItem.isAlive()
                && !targetItem.getItem().isEmpty()
                && pickupTicks < MAX_PICKUP_TICKS;
    }

    @Override
    public void start() {
        moveToTarget();
    }

    private void moveToTarget() {
        if (targetItem == null) return;

        mob.getNavigation().moveTo(
                targetItem.getX(),
                targetItem.getY(),
                targetItem.getZ(),
                1.2D
        );
    }

    @Override
    public void tick() {
        if (targetItem == null) return;

        pickupTicks++;

        // アイテムが消えた場合
        if (!targetItem.isAlive() || targetItem.getItem().isEmpty()) {
            release(targetItem);
            targetItem = null;
            return;
        }

        // アイテムまでの距離
        double distance = mob.distanceToSqr(targetItem);

        // 1.5ブロック以内なら回収
        if (distance < 2.25D) {

            pickUpItem(targetItem);

            release(targetItem);
            targetItem = null;

            return;
        }

        // アイテムが移動した場合にも追従
        if (pickupTicks % 10 == 0 || mob.getNavigation().isDone()) {
            moveToTarget();
        }
    }

    @Override
    public void stop() {
        release(targetItem);

        targetItem = null;
        pickupTicks = 0;

        mob.getNavigation().stop();
    }

    // 最も近い未予約アイテムを検索
    private ItemEntity findNearbyItem() {

        AABB searchArea = mob.getBoundingBox().inflate(24.0);

        List<ItemEntity> items = mob.level().getEntitiesOfClass(
                ItemEntity.class,
                searchArea,
                item -> item.isAlive() && !item.getItem().isEmpty()
        );

        ItemEntity nearest = null;
        double nearestDistance = Double.MAX_VALUE;

        for (ItemEntity item : items) {

            // 他のメイドが予約済みなら無視
            if (isReserved(item)) continue;

            double distance = mob.distanceToSqr(item);

            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearest = item;
            }
        }

        return nearest;
    }

    // アイテム回収
    private void pickUpItem(ItemEntity item) {

        var stack = item.getItem();

        var remaining = mob.insertItemToInventory(stack.copy());

        if (remaining.isEmpty()) {
            item.discard();
        } else {
            item.setItem(remaining);
        }
    }
}