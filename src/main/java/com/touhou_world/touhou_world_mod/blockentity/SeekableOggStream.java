package com.touhou_world.touhou_world_mod.blockentity;

import com.mojang.blaze3d.audio.OggAudioStream;
import net.minecraft.client.sounds.AudioStream;

import javax.sound.sampled.AudioFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public class SeekableOggStream implements AudioStream {

    private final OggAudioStream stream;
    private ByteBuffer pending = ByteBuffer.allocate(0);

    public SeekableOggStream(InputStream input, double seconds)
            throws IOException {

        if (!Double.isFinite(seconds) || seconds < 0) {
            throw new IllegalArgumentException("Invalid seek position");
        }

        stream = new OggAudioStream(input);

        try {
            skipSeconds(seconds);
        } catch (IOException | RuntimeException e) {
            stream.close();
            throw e;
        }
    }

    private void skipSeconds(double seconds) throws IOException {

        AudioFormat format = stream.getFormat();

        int frameSize = format.getFrameSize();
        double sampleRate = format.getSampleRate();

        long frames = (long) (seconds * sampleRate);
        long bytesToSkip = frames * frameSize;

        while (bytesToSkip > 0) {

            int request = (int) Math.min(bytesToSkip, 8192);

            ByteBuffer buffer = stream.read(request);

            if (!buffer.hasRemaining()) {
                break;
            }

            int skip = (int) Math.min(
                    bytesToSkip,
                    buffer.remaining()
            );

            buffer.position(buffer.position() + skip);
            bytesToSkip -= skip;

            if (buffer.hasRemaining()) {
                pending = buffer.slice();
                break;
            }
        }
    }

    @Override
    public AudioFormat getFormat() {
        return stream.getFormat();
    }

    @Override
    public ByteBuffer read(int size) throws IOException {

        if (size <= 0) {
            return ByteBuffer.allocateDirect(0);
        }

        ByteBuffer result = ByteBuffer.allocateDirect(size);

        while (result.hasRemaining()) {

            if (!pending.hasRemaining()) {

                pending = stream.read(result.remaining());

                if (!pending.hasRemaining()) {
                    break;
                }
            }

            int count = Math.min(
                    result.remaining(),
                    pending.remaining()
            );

            int oldLimit = pending.limit();

            pending.limit(pending.position() + count);
            result.put(pending);
            pending.limit(oldLimit);
        }

        result.flip();
        return result;
    }

    @Override
    public void close() throws IOException {
        stream.close();
    }
}