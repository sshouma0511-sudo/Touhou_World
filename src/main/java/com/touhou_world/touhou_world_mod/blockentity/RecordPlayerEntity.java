package com.touhou_world.touhou_world_mod.blockentity;

import com.touhou_world.touhou_world_mod.client.menu.RecordPlayerMenu;
import com.touhou_world.touhou_world_mod.client.sound.RecordAudioPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

import java.io.IOException;

public class RecordPlayerEntity extends BlockEntity implements MenuProvider {
    private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();

    private final ItemStackHandler inventory = new ItemStackHandler(1) {
                @Override
                protected void onContentsChanged(int slot) {
                    setChanged();

                    if (level != null && !level.isClientSide()) {
                        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
                    }
                }
            };

    public RecordPlayerEntity(BlockPos pos, BlockState state) {
        super(Touhou_World_BlockEntities.RECORD_PLAYER_ENTITY.get(), pos, state);
    }

    private ItemStack previousRecord = ItemStack.EMPTY;

    private RecordAudioPlayer audioPlayer;

    public static void tick(Level level, BlockPos pos, BlockState state, RecordPlayerEntity entity) {
        if (!level.isClientSide()) {
            return;
        }

        ItemStack recordStack = entity.getInventory().getStackInSlot(0);

        if (ItemStack.isSameItemSameTags(recordStack, entity.previousRecord)) {
            return;
        }

        entity.previousRecord = recordStack.copy();

        // 前の音楽を停止
        if (entity.audioPlayer != null) {
            entity.audioPlayer.stop();
        }

        if (recordStack.isEmpty()) {
            return;
        }

        // 初回のみ生成
        if (entity.audioPlayer == null) {
            entity.audioPlayer = new RecordAudioPlayer();
        }

        // 45秒から再生
        entity.audioPlayer.play(
                recordStack,
                Vec3.atCenterOf(pos),
                45.0
        );
    }


    @Override
    public Component getDisplayName() {
        return Component.literal("Recode Player");
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new RecordPlayerMenu(id, inventory, this);
    }

    @Override
    public void onLoad() {
        super.onLoad();

        lazyItemHandler = LazyOptional.of(() -> inventory);
    }
    @Override
    public void invalidateCaps() {
        super.invalidateCaps();

        lazyItemHandler.invalidate();
    }
    @Override
    public <T> LazyOptional<T> getCapability(
            Capability<T> cap,
            Direction side) {

        return super.getCapability(cap, side);
    }

    public ItemStackHandler getInventory() {
        return inventory;
    }

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {

            }
        }

        @Override
        public int getCount() {
            return 5;
        }
    };
    public ContainerData getData() {
        return data;
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);

        tag.put("inventory", inventory.serializeNBT());
    }
    @Override
    public void load(CompoundTag tag) {
        super.load(tag);

        inventory.deserializeNBT(tag.getCompound("inventory"));
    }

    @Override
    public void setRemoved() {
        super.setRemoved();

        if (level != null && level.isClientSide()) {
            if (audioPlayer != null) {
                audioPlayer.dispose();
                audioPlayer = null;
            }
        }
    }

    @Override
    public CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}