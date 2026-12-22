package com.touhou_world.touhou_world_mod.client.sound;

import com.touhou_world.touhou_world_mod.blockentity.RecordOggUtil;
import com.touhou_world.touhou_world_mod.blockentity.SeekableOggStream;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.RecordItem;
import net.minecraft.world.phys.Vec3;

import org.lwjgl.openal.AL;
import org.lwjgl.openal.ALC;
import org.lwjgl.openal.ALCCapabilities;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.EXTThreadLocalContext;

import javax.sound.sampled.AudioFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import static org.lwjgl.openal.AL10.*;
import static org.lwjgl.openal.AL11.AL_LINEAR_DISTANCE_CLAMPED;


public class RecordAudioPlayer {
    private static final java.util.Set<RecordAudioPlayer> ACTIVE_PLAYERS =
            java.util.concurrent.ConcurrentHashMap.newKeySet();

    private static final int BUFFER_COUNT = 4;
    private static final int BUFFER_SIZE = 16384;

    private final BlockingQueue<Runnable> commands =
            new LinkedBlockingQueue<>();

    private final Thread audioThread;

    private volatile boolean disposed = false;
    private volatile boolean paused = false;
    private volatile double playbackPosition = 0.0;

    private ItemStack currentRecord = ItemStack.EMPTY;
    private Vec3 position = Vec3.ZERO;

    private float volume = 1.0f;

    // 以下は音声スレッド専用
    private long device = 0;
    private long context = 0;

    private int source = 0;
    private final int[] buffers = new int[BUFFER_COUNT];

    private SeekableOggStream stream;
    private boolean endOfStream = false;
    private int queuedBuffers = 0;

    private double startSeconds = 0.0;
    private long startNanos = 0;
    private long pauseNanos = 0;

    public RecordAudioPlayer() {

        ACTIVE_PLAYERS.add(this);

        audioThread = new Thread(
                this::audioLoop,
                "Touhou-Record-Audio"
        );

        audioThread.setDaemon(true);
        audioThread.start();
    }

    private volatile Vec3 listenerPosition = Vec3.ZERO;
    private volatile Vec3 listenerForward = new Vec3(0, 0, -1);
    // 音声スレッド
    private void audioLoop() {

        try {
            initializeOpenAL();

            while (!disposed) {

                Runnable command =
                        commands.poll(20, TimeUnit.MILLISECONDS);

                if (command != null) {
                    command.run();
                }

                // リスナーの位置を更新
                Vec3 listener = listenerPosition;
                Vec3 forward = listenerForward;

                // プレイヤーの位置
                alListener3f(
                        AL_POSITION,
                        (float) listener.x,
                        (float) listener.y,
                        (float) listener.z
                );

                // プレイヤーの向き
                alListenerfv(
                        AL_ORIENTATION,
                        new float[] {
                                (float) forward.x,
                                (float) forward.y,
                                (float) forward.z,
                                0.0f,
                                1.0f,
                                0.0f
                        }
                );

                updateAudio();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            cleanup();
        }
    }

    // OpenAL初期化
    private void initializeOpenAL() {

        device = ALC10.alcOpenDevice((ByteBuffer) null);

        if (device == 0) {
            throw new IllegalStateException(
                    "OpenAL device initialization failed"
            );
        }

        ALCCapabilities capabilities =
                ALC.createCapabilities(device);

        if (!capabilities.ALC_EXT_thread_local_context) {
            throw new IllegalStateException(
                    "Thread-local OpenAL context is unsupported"
            );
        }

        context = ALC10.alcCreateContext(
                device,
                (IntBuffer) null
        );

        if (context == 0) {
            throw new IllegalStateException(
                    "OpenAL context creation failed"
            );
        }

        if (!EXTThreadLocalContext.alcSetThreadContext(context)) {
            throw new IllegalStateException(
                    "OpenAL context activation failed"
            );
        }

        AL.createCapabilities(capabilities);

        source = alGenSources();

        alSourcei(source, AL_SOURCE_RELATIVE, AL_FALSE);

        alDistanceModel(AL_LINEAR_DISTANCE_CLAMPED);

        alSourcef(source, AL_REFERENCE_DISTANCE, 4.0f);
        alSourcef(source, AL_MAX_DISTANCE, 32.0f);
        alSourcef(source, AL_ROLLOFF_FACTOR, 1.0f);

        alSourcef(source, AL_GAIN, volume);

        for (int i = 0; i < BUFFER_COUNT; i++) {
            buffers[i] = alGenBuffers();
        }
    }

    // 指定秒数から再生
    public void play(
            ItemStack record,
            Vec3 pos,
            double seconds) {

        if (disposed) return;

        if (!(record.getItem() instanceof RecordItem)) {
            return;
        }

        if (!Double.isFinite(seconds) || seconds < 0) {
            return;
        }

        InputStream input;

        try {
            input = RecordOggUtil.getRecordOgg(record);
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        if (input == null) return;

        ItemStack recordCopy = record.copy();

        commands.offer(() -> {

            stopInternal();

            alSource3f(
                    source,
                    AL_POSITION,
                    (float) pos.x,
                    (float) pos.y,
                    (float) pos.z
            );

            currentRecord = recordCopy;
            position = pos;

            startSeconds = seconds;
            playbackPosition = seconds;
            paused = false;

            try {
                stream = new SeekableOggStream(
                        input,
                        seconds
                );

                endOfStream = false;

                // 最初のバッファを準備
                for (int buffer : buffers) {
                    if (!fillBuffer(buffer)) {
                        break;
                    }

                    alSourceQueueBuffers(source, buffer);
                    queuedBuffers++;
                }

                if (queuedBuffers > 0) {
                    startNanos = System.nanoTime();
                    alSourcePlay(source);
                }

            } catch (Exception e) {
                e.printStackTrace();

                try {
                    input.close();
                } catch (IOException ignored) {
                }

                stopInternal();
            }
        });
    }

    public void updateListener(Vec3 listenerPos, Vec3 forward) {

        if (disposed || listenerPos == null || forward == null) {
            return;
        }

        listenerPosition = listenerPos;
        listenerForward = forward.normalize();
    }

    // PCMをOpenALバッファに書き込む
    private boolean fillBuffer(int buffer) throws IOException {

        if (stream == null || endOfStream) {
            return false;
        }

        ByteBuffer pcm = stream.read(BUFFER_SIZE);

        if (!pcm.hasRemaining()) {
            endOfStream = true;
            return false;
        }

        AudioFormat format = stream.getFormat();

        int channels = format.getChannels();

        if (channels != 1 && channels != 2) {
            throw new IOException("Unsupported channels: " + channels);
        }

        if (format.getSampleSizeInBits() != 16) {
            throw new IOException("Only 16-bit PCM is supported");
        }

        pcm.order(java.nio.ByteOrder.LITTLE_ENDIAN);

        ByteBuffer mono;

        if (channels == 2) {

            int frames = pcm.remaining() / 4;

            mono = ByteBuffer.allocateDirect(frames * 2);
            mono.order(java.nio.ByteOrder.LITTLE_ENDIAN);

            while (pcm.remaining() >= 4) {

                short left = pcm.getShort();
                short right = pcm.getShort();

                int mixed = ((int) left + (int) right) / 2;

                mono.putShort((short) mixed);
            }

            mono.flip();

        } else {
            mono = pcm;
        }

        alBufferData(
                buffer,
                AL_FORMAT_MONO16,
                mono,
                (int) format.getSampleRate()
        );

        return true;
    }

    // ストリーミング更新
    private void updateAudio() throws IOException {

        if (source == 0 || stream == null || paused) {
            return;
        }

        int processed = alGetSourcei(
                source,
                AL_BUFFERS_PROCESSED
        );

        while (processed-- > 0) {

            int buffer = alSourceUnqueueBuffers(source);
            queuedBuffers--;

            if (fillBuffer(buffer)) {
                alSourceQueueBuffers(source, buffer);
                queuedBuffers++;
            }
        }

        if (queuedBuffers == 0 && endOfStream) {
            stopInternal();
            return;
        }

        if (queuedBuffers > 0 &&
                alGetSourcei(source, AL_SOURCE_STATE) != AL_PLAYING) {

            alSourcePlay(source);
        }

        playbackPosition =
                startSeconds +
                        (System.nanoTime() - startNanos) / 1_000_000_000.0;

        double dx = position.x - listenerPosition.x;
        double dy = position.y - listenerPosition.y;
        double dz = position.z - listenerPosition.z;

        double distance = Math.sqrt(
                dx * dx + dy * dy + dz * dz
        );
        /*
        System.out.println(
                "dx=" + dx +
                        " dy=" + dy +
                        " dz=" + dz +
                        " distance=" + distance
        );
         */
    }

    // 停止
    public void stop() {
        commands.offer(this::stopInternal);
    }

    private void stopInternal() {

        if (source != 0) {

            alSourceStop(source);

            int count = alGetSourcei(
                    source,
                    AL_BUFFERS_QUEUED
            );

            for (int i = 0; i < count; i++) {
                alSourceUnqueueBuffers(source);
            }
        }

        queuedBuffers = 0;
        endOfStream = false;

        if (stream != null) {
            try {
                stream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

            stream = null;
        }

        currentRecord = ItemStack.EMPTY;
        playbackPosition = 0;
        paused = false;
    }

    // 一時停止
    public void pause() {

        commands.offer(() -> {

            if (source == 0 || stream == null || paused) {
                return;
            }

            playbackPosition =
                    startSeconds +
                            (System.nanoTime() - startNanos) / 1_000_000_000.0;

            alSourcePause(source);

            pauseNanos = System.nanoTime();
            paused = true;
        });
    }

    // 再開
    public void resume() {

        commands.offer(() -> {

            if (source == 0 || stream == null || !paused) {
                return;
            }

            startNanos += System.nanoTime() - pauseNanos;

            alSourcePlay(source);
            paused = false;
        });
    }

    // シーク
    public void seek(double seconds) {

        if (!Double.isFinite(seconds) || seconds < 0) {
            return;
        }

        commands.offer(() -> {

            if (currentRecord.isEmpty()) {
                return;
            }

            ItemStack record = currentRecord.copy();
            Vec3 pos = position;

            // 新しいストリームの取得はクライアント側で行う
            net.minecraft.client.Minecraft.getInstance()
                    .execute(() -> play(record, pos, seconds));
        });
    }

    // 音量
    public void setVolume(float volume) {

        if (!Float.isFinite(volume)) return;

        float newVolume = Math.max(
                0.0f,
                Math.min(1.0f, volume)
        );

        commands.offer(() -> {
            this.volume = newVolume;

            if (source != 0) {
                alSourcef(source, AL_GAIN, newVolume);
            }
        });
    }

    public double getPlaybackPosition() {
        return playbackPosition;
    }

    public boolean isPaused() {
        return paused;
    }

    // 終了
    public void dispose() {

        if (disposed) {
            return;
        }

        disposed = true;

        ACTIVE_PLAYERS.remove(this);

        audioThread.interrupt();
    }

    private void cleanup() {

        if (source != 0) {
            stopInternal();

            alDeleteSources(source);
            source = 0;
        }

        for (int buffer : buffers) {
            if (buffer != 0) {
                alDeleteBuffers(buffer);
            }
        }

        if (context != 0) {
            EXTThreadLocalContext.alcSetThreadContext(0);
            ALC10.alcDestroyContext(context);
            context = 0;
        }

        if (device != 0) {
            ALC10.alcCloseDevice(device);
            device = 0;
        }
    }

    public boolean isDisposed() {
        return disposed;
    }

    public static void pauseAll() {

        for (RecordAudioPlayer player : ACTIVE_PLAYERS) {
            player.pause();
        }
    }

    public static void resumeAll() {

        for (RecordAudioPlayer player : ACTIVE_PLAYERS) {
            player.resume();
        }
    }

    public static void disposeAll() {

        for (RecordAudioPlayer player : ACTIVE_PLAYERS) {
            player.dispose();
        }

        ACTIVE_PLAYERS.clear();
    }
}