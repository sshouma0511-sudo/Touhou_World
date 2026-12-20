package com.touhou_world.touhou_world_mod.client.sound;

import com.mojang.blaze3d.audio.Channel;
import com.touhou_world.touhou_world_mod.blockentity.RecordOggUtil;
import com.touhou_world.touhou_world_mod.blockentity.SeekableOggStream;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.RecordItem;
import net.minecraft.world.phys.Vec3;

import net.minecraftforge.client.event.sound.PlayStreamingSourceEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.io.IOException;

public class RecordAudioPlayer {

    private final Minecraft minecraft = Minecraft.getInstance();

    private SimpleSoundInstance currentSound;
    private ItemStack currentRecord = ItemStack.EMPTY;

    private Vec3 position = Vec3.ZERO;

    private double playbackPosition = 0.0;

    private boolean paused = false;

    // 指定秒数から再生
    public void play(ItemStack record, Vec3 pos, double seconds) {

        if (!(record.getItem() instanceof RecordItem)) {
            return;
        }

        if (!Double.isFinite(seconds) || seconds < 0) {
            return;
        }

        stop();

        RecordItem recordItem = (RecordItem) record.getItem();

        // 再生情報を保存
        currentRecord = record.copy();
        position = pos;
        playbackPosition = seconds;
        paused = false;

        SoundEvent soundEvent = recordItem.getSound();

        SoundManager soundManager = minecraft.getSoundManager();

        WeighedSoundEvents sounds =
                soundManager.getSoundEvent(soundEvent.getLocation());

        if (sounds == null) {
            return;
        }

        Sound sound = sounds.getSound(RandomSource.create());

        if (sound == SoundManager.EMPTY_SOUND) {
            return;
        }

        ResourceLocation oggLocation = sound.getPath();

        // シーク位置を登録
        RecordSeekManager.requestSeek(oggLocation, seconds);

        currentSound = SimpleSoundInstance.forRecord(
                recordItem.getSound(),
                pos
        );

        minecraft.getSoundManager().play(currentSound);
    }

    // 停止
    public void stop() {

        if (currentSound != null) {
            minecraft.getSoundManager().stop(currentSound);
            currentSound = null;
        }

        currentRecord = ItemStack.EMPTY;
        playbackPosition = 0.0;
        paused = false;
    }

    // 一時停止
    public void pause() {

        if (currentSound == null || paused) {
            return;
        }

        minecraft.getSoundManager().stop(currentSound);

        currentSound = null;
        paused = true;
    }

    // 再開
    public void resume() {

        if (!paused || currentRecord.isEmpty()) {
            return;
        }

        ItemStack record = currentRecord.copy();
        Vec3 pos = position;
        double seconds = playbackPosition;

        play(record, pos, seconds);
    }

    // シーク
    public void seek(double seconds) {

        if (currentRecord.isEmpty()) {
            return;
        }

        if (!Double.isFinite(seconds) || seconds < 0) {
            return;
        }

        playbackPosition = seconds;

        if (!paused) {
            ItemStack record = currentRecord.copy();
            Vec3 pos = position;

            play(record, pos, seconds);
        }
    }

    public double getPlaybackPosition() {
        return playbackPosition;
    }

    public boolean isPaused() {
        return paused;
    }

    // プレイヤーを使わなくなったら呼ぶ
    public void dispose() {
        stop();
    }
}