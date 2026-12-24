package com.touhou_world.touhou_world_mod.blockentity;

import com.touhou_world.touhou_world_mod.client.menu.RecordPlayerMenu;
import com.touhou_world.touhou_world_mod.client.sound.RecordAudioPlayer;
import com.touhou_world.touhou_world_mod.client.sound.RecordPlayerClientHandler;
import net.minecraft.client.Minecraft;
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


    private boolean playing = false;
    private double playbackSeconds = 0.0;

    private String title = "";
    private String titleD = "";
    private int duration = 0;
    private double durationD = 0;

    public static void tick(Level level, BlockPos pos, BlockState state, RecordPlayerEntity entity) {
        // サーバー側では音声処理を実行しない
        if (!level.isClientSide()) {
            return;
        }
        entity.title = entity.titleD;
        entity.duration = (int) (entity.durationD * 20);

        RecordPlayerClientHandler.tick(level, pos, state, entity);
    }

    public ItemStack getPreviousRecord() {
        return previousRecord;
    }

    public void setPreviousRecord(ItemStack stack) {
        previousRecord = stack;
    }

    public RecordAudioPlayer getAudioPlayer() {
        return audioPlayer;
    }

    public void setAudioPlayer(RecordAudioPlayer player) {
        audioPlayer = player;
    }

    public void setRecordInfo(String title, double durationSeconds) {
        this.titleD = title;

        this.durationD = durationSeconds;
    }

    public boolean isPlaying() {
        return playing;
    }

    public double getPlaybackSeconds() {
        return playbackSeconds;
    }

    public void setPlaying(boolean playing) {
        this.playing = playing;
        setChanged();

        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(
                    worldPosition,
                    getBlockState(),
                    getBlockState(),
                    3
            );
        }
    }

    public void stopPlayback() {
        this.playing = false;
        this.playbackSeconds = 0.0;
        setChanged();

        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(
                    worldPosition,
                    getBlockState(),
                    getBlockState(),
                    3
            );
        }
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

    //Data
    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> duration;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> duration = value;
            }
        }

        @Override
        public int getCount() {
            return 1;
        }
    };
    public ContainerData getData() {
        return data;
    }
    public String getTitle() {
        return title;
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);

        tag.put("inventory", inventory.serializeNBT());
        tag.putString("title", title);
        tag.putDouble("duration", duration);
        tag.putBoolean("playing", playing);
        tag.putDouble("playbackSeconds", playbackSeconds);
    }
    @Override
    public void load(CompoundTag tag) {
        super.load(tag);

        inventory.deserializeNBT(tag.getCompound("inventory"));
        title = tag.getString("title");
        duration = tag.getInt("duration");
        playing = tag.getBoolean("playing");
        playbackSeconds = tag.getDouble("playbackSeconds");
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
    public void onChunkUnloaded() {
        super.onChunkUnloaded();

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