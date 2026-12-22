package com.touhou_world.touhou_world_mod.blockentity;

import com.mojang.blaze3d.audio.OggAudioStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.RecordItem;

import javax.sound.sampled.AudioFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public class RecordOggUtil {

    public static InputStream getRecordOgg(ItemStack stack)
            throws IOException {

        // レコードか確認
        if (!(stack.getItem() instanceof RecordItem)) {
            return null;
        }

        RecordItem record = (RecordItem) stack.getItem();

        Minecraft minecraft = Minecraft.getInstance();

        // レコードのSoundEvent
        SoundEvent soundEvent = record.getSound();

        // SoundManagerを取得
        SoundManager soundManager = minecraft.getSoundManager();

        // SoundEventから音声を取得
        WeighedSoundEvents sounds =
                soundManager.getSoundEvent(
                        soundEvent.getLocation()
                );

        if (sounds == null) {
            return null;
        }

        Sound sound = sounds.getSound(RandomSource.create());

        if (sound == SoundManager.EMPTY_SOUND) {
            return null;
        }

        // OGGのリソースパス
        ResourceLocation oggLocation = sound.getPath();

        // OGGをInputStreamとして取得
        return minecraft.getResourceManager()
                .getResource(oggLocation)
                .orElseThrow(() ->
                        new IOException(
                                "OGG not found: " + oggLocation
                        )
                )
                .open();
    }

    public static void logRecordOgg(ItemStack stack) {

        if (!(stack.getItem() instanceof RecordItem)) {
            return;
        }

        RecordItem record = (RecordItem) stack.getItem();

        Minecraft mc = Minecraft.getInstance();

        SoundEvent soundEvent = record.getSound();

        WeighedSoundEvents sounds = mc.getSoundManager()
                .getSoundEvent(soundEvent.getLocation());

        if (sounds == null) {
            System.out.println("SoundEventが見つかりません");
            return;
        }

        Sound sound = sounds.getSound(RandomSource.create());

        if (sound == SoundManager.EMPTY_SOUND) {
            System.out.println("音声が見つかりません");
            return;
        }

        ResourceLocation oggLocation = sound.getPath();

        System.out.println("Record OGG: " + oggLocation);
    }
    public static void logRecordInfo(ItemStack stack) {

        if (!(stack.getItem() instanceof RecordItem)) {
            return;
        }

        String title = getRecordTitle(stack);

        try {
            InputStream ogg = getRecordOgg(stack);

            if (ogg == null) {
                return;
            }

            //double duration = getOggDuration(ogg);

            System.out.println("曲名: " + title);
            //System.out.println("再生時間: " + duration + "秒");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getRecordTitle(ItemStack stack) {

        if (!(stack.getItem() instanceof RecordItem)) {
            return "";
        }

        RecordItem record = (RecordItem) stack.getItem();

        return record.getDisplayName().getString();
    }

    public static double getOggDuration(ItemStack stack) {
        if (!(stack.getItem() instanceof RecordItem)) {
            return 0.0;
        }
        double duration = 0.0;
        try {
            InputStream ogg = getRecordOgg(stack);

            if (ogg == null) {
                return 0.0;
            }

            duration = mathOggDuration(ogg);

        } catch (IOException e) {
            e.printStackTrace();
        }
        return duration;
    }
    public static double mathOggDuration(InputStream input)
            throws IOException {
        try (OggAudioStream stream = new OggAudioStream(Objects.requireNonNull(input))) {

            AudioFormat format = stream.getFormat();

            long totalBytes = 0;

            while (true) {

                ByteBuffer buffer = stream.read(8192);

                if (!buffer.hasRemaining()) {
                    break;
                }

                totalBytes += buffer.remaining();
            }

            // PCMの1秒あたりのバイト数
            double bytesPerSecond =
                    format.getFrameRate() * format.getFrameSize();

            if (bytesPerSecond <= 0) {
                throw new IOException("Invalid audio format");
            }

            return totalBytes / bytesPerSecond;
        }
    }

    public static SeekableOggStream createStream(
            ItemStack recordStack,
            double seconds) throws IOException {

        InputStream ogg = RecordOggUtil.getRecordOgg(recordStack);

        if (ogg == null) {
            return null;
        }

        try {
            return new SeekableOggStream(ogg, seconds);
        } catch (IOException | RuntimeException e) {
            ogg.close();
            throw e;
        }
    }
}