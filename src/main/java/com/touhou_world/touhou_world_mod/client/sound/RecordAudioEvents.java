package com.touhou_world.touhou_world_mod.client.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.PauseScreen;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;

public class RecordAudioEvents {


    private static ResourceKey<Level> previousDimension = null;

    private static boolean wasPaused = false;
    private static boolean registered = false;

    public static void register() {

        if (registered) {
            return;
        }

        registered = true;
        MinecraftForge.EVENT_BUS.register(RecordAudioEvents.class);
    }

    // ポーズ画面を閉じたとき
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();

        // ワールドが存在しない場合
        if (mc.level == null) {

            if (previousDimension != null) {
                RecordAudioPlayer.disposeAll();
                previousDimension = null;
            }

            return;
        }

        ResourceKey<Level> currentDimension = mc.level.dimension();

        // 初回
        if (previousDimension == null) {
            previousDimension = currentDimension;
        }

        // ディメンションが変更された場合
        if (!previousDimension.equals(currentDimension)) {

            RecordAudioPlayer.disposeAll();

            previousDimension = currentDimension;
        }

        // ポーズ処理
        boolean paused = mc.isPaused();

        if (paused != wasPaused) {

            if (paused) {
                RecordAudioPlayer.pauseAll();
            } else {
                RecordAudioPlayer.resumeAll();
            }

            wasPaused = paused;
        }
    }

    // ワールドから退出したとき
    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {

        RecordAudioPlayer.disposeAll();
        wasPaused = false;
    }
}