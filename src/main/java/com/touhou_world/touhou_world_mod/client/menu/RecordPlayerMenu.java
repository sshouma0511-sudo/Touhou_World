package com.touhou_world.touhou_world_mod.client.menu;

import com.touhou_world.touhou_world_mod.blockentity.RecordPlayerEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.SlotItemHandler;

public class RecordPlayerMenu extends AbstractContainerMenu {
    private final RecordPlayerEntity blockEntity;
    private final ContainerData data;

    public RecordPlayerMenu(int id, Inventory playerInventory, FriendlyByteBuf buf) {

        this(id, playerInventory, (RecordPlayerEntity) playerInventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    public RecordPlayerMenu(int id, Inventory playerInventory, RecordPlayerEntity blockEntity) {
        super(Touhou_World_Menus.RECORD_PLAYER.get(), id);

        this.blockEntity = blockEntity;
        this.data = blockEntity.getData();

        addDataSlots(data);

        addSlot(new SlotItemHandler(
                blockEntity.getInventory(),
                0,
                80,
                40
        ));

        // インベントリ
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(
                        playerInventory,
                        col + row * 9 + 9,
                        8 + col * 18,
                        84 + row * 18
                ));
            }
        }
        // ホットバー
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(
                    playerInventory,
                    col,
                    8 + col * 18,
                    142
            ));
        }
    }

    public double getDuration() {

        int duration = this.data.get(0);

        return (double)(duration / 20);
    }
    public String getTitle() {

        String title = blockEntity.getTitle();

        return title;
    }

    public void pressPlay() {
        if (blockEntity != null) {
            blockEntity.setPlaying(true);
        }
    }

    public void pressStop() {
        if (blockEntity != null) {
            blockEntity.stopPlayback();
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}