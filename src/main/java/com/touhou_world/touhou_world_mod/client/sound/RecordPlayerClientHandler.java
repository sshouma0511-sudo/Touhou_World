package com.touhou_world.touhou_world_mod.client.sound;

import com.touhou_world.touhou_world_mod.blockentity.RecordPlayerEntity;
import com.touhou_world.touhou_world_mod.blockentity.RecordOggUtil;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.io.IOException;

public class RecordPlayerClientHandler {

    public static void tick(
            Level level,
            BlockPos pos,
            BlockState state,
            RecordPlayerEntity entity) {

        Minecraft mc = Minecraft.getInstance();

        if (mc.isPaused()) {
            return;
        }

        // レコード取得
        ItemStack recordStack =
                entity.getInventory().getStackInSlot(0);

        RecordAudioPlayer audioPlayer = entity.getAudioPlayer();

        // 破棄されたプレイヤーを検出
        if (audioPlayer != null && audioPlayer.isDisposed()) {
            entity.setAudioPlayer(null);
            audioPlayer = null;
        }

        // リスナー位置と向きを毎tick更新
        if (audioPlayer != null && mc.player != null) {
            audioPlayer.updateListener(
                    mc.player.getEyePosition(),
                    mc.player.getLookAngle()
            );
        }

        // レコードが変更されていなければ終了
        if (ItemStack.isSameItemSameTags(
                recordStack,
                entity.getPreviousRecord())) {
            return;
        }

        // レコード変更を記録
        entity.setPreviousRecord(recordStack.copy());

        // 前の音声を停止
        if (audioPlayer != null) {
            audioPlayer.stop();
        }

        // 空ならタイトルと時間をリセット
        if (recordStack.isEmpty()) {

            entity.setRecordInfo("", 0);
            return;
        }

        // タイトル取得
        String title = RecordOggUtil.getRecordTitle(recordStack);

        // 曲の長さ取得
        double duration = 0;

        duration = RecordOggUtil.getOggDuration(recordStack);

        // BlockEntityに反映
        entity.setRecordInfo(title, duration);

        System.out.println("タイトル: " + title);
        System.out.println("時間: " + duration);

        // 音声プレイヤー作成
        if (audioPlayer == null) {

            audioPlayer = new RecordAudioPlayer();
            entity.setAudioPlayer(audioPlayer);
        }

        // リスナー位置の初期設定
        if (mc.player != null) {
            audioPlayer.updateListener(
                    mc.player.getEyePosition(),
                    mc.player.getLookAngle()
            );
        }

        // 45秒から再生
        boolean shouldPlay = entity.isPlaying();

        if (!shouldPlay) {

            if (audioPlayer != null) {
                audioPlayer.stop();
            }

            return;
        }

        if (audioPlayer == null || audioPlayer.isDisposed()) {
            audioPlayer = new RecordAudioPlayer();
            entity.setAudioPlayer(audioPlayer);
        }

        audioPlayer.play(
                recordStack,
                Vec3.atCenterOf(pos),
                entity.getPlaybackSeconds()
        );
    }
}