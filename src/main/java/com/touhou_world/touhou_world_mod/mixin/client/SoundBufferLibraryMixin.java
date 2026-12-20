package com.touhou_world.touhou_world_mod.mixin.client;

import com.touhou_world.touhou_world_mod.blockentity.SeekableOggStream;
import com.touhou_world.touhou_world_mod.client.sound.RecordSeekManager;

import net.minecraft.client.Minecraft;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.resources.ResourceLocation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.InputStream;
import java.util.concurrent.CompletableFuture;

@Mixin(SoundBufferLibrary.class)
public abstract class SoundBufferLibraryMixin {

    @Inject(
            method = "getStream",
            at = @At("HEAD"),
            cancellable = true
    )
    private void touhouWorld$seekStream(
            ResourceLocation location,
            boolean loop,
            CallbackInfoReturnable<CompletableFuture<AudioStream>> cir) {

        Double seconds = RecordSeekManager.consumeSeek(location);

        if (seconds == null) {
            return;
        }

        CompletableFuture<AudioStream> future =
                CompletableFuture.supplyAsync(() -> {

                    try {
                        InputStream input = Minecraft.getInstance()
                                .getResourceManager()
                                .open(location);

                        return new SeekableOggStream(input, seconds);

                    } catch (Exception e) {
                        throw new RuntimeException(
                                "Failed to seek OGG: " + location,
                                e
                        );
                    }
                });

        cir.setReturnValue(future);
    }
}