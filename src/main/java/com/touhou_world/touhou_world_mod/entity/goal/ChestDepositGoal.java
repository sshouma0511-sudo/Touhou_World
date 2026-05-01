package com.touhou_world.touhou_world_mod.entity.goal;

import com.touhou_world.touhou_world_mod.entity.maid.MaidDelivery;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.EnumSet;

public class ChestDepositGoal extends Goal {

    private final MaidDelivery mob;
    private BlockPos barrelPos;

    public ChestDepositGoal(MaidDelivery mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        barrelPos = findNearbyBarrel();
        return barrelPos != null && mob.hasItemsInInventory();
    }

    @Override
    public boolean canContinueToUse() {
        return barrelPos != null && mob.hasItemsInInventory();
    }

    @Override
    public void tick() {
        if (barrelPos == null) return;

        mob.getNavigation().moveTo(
                barrelPos.getX() + 0.5,
                barrelPos.getY() + 1,
                barrelPos.getZ() + 0.5,
                1.0
        );

        if (mob.distanceToSqr(
                barrelPos.getX() + 0.5,
                barrelPos.getY() + 1,
                barrelPos.getZ() + 0.5
        ) < 2.0) {
            depositItems();
        }
    }

    private BlockPos findNearbyBarrel() {
        BlockPos mobPos = mob.blockPosition();
        int r = 24;

        for (BlockPos pos : BlockPos.betweenClosed(
                mobPos.offset(-r, -4, -r),
                mobPos.offset(r, 4, r)
        )) {
            if (mob.level().getBlockState(pos).getBlock() instanceof BarrelBlock) {
                return pos;
            }
        }
        return null;
    }

    private void depositItems() {
        BlockEntity be = mob.level().getBlockEntity(barrelPos);
        if (!(be instanceof Container container)) return;

        var inv = mob.getInventory();

        for (int i = 0; i < inv.getSlots(); i++) {
            ItemStack stack = inv.getStackInSlot(i);
            if (stack.isEmpty()) continue;

            ItemStack remaining = insertIntoContainer(container, stack);

            inv.setStackInSlot(i, remaining);
        }

        be.setChanged();
    }

    private ItemStack insertIntoContainer(Container barrel, ItemStack stack) {
        for (int slot = 0; slot < barrel.getContainerSize(); slot++) {
            stack = tryInsert(barrel, slot, stack);
            if (stack.isEmpty()) break;
        }
        return stack;
    }

    private ItemStack tryInsert(Container barrel, int slot, ItemStack stack) {
        ItemStack barrelStack = barrel.getItem(slot);

        // 空スロット
        if (barrelStack.isEmpty()) {
            barrel.setItem(slot, stack.copy());
            return ItemStack.EMPTY;
        }

        // 同じアイテムならスタック可能
        if (ItemStack.isSameItemSameTags(barrelStack, stack)) {
            int space = barrelStack.getMaxStackSize() - barrelStack.getCount();
            int move = Math.min(space, stack.getCount());

            barrelStack.grow(move);
            stack.shrink(move);
        }

        return stack;
    }
}
