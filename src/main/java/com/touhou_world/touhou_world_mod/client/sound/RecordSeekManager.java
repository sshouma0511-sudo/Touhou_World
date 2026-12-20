package com.touhou_world.touhou_world_mod.client.sound;

import net.minecraft.resources.ResourceLocation;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RecordSeekManager {

    private static final Map<ResourceLocation, Double> SEEK_REQUESTS =
            new ConcurrentHashMap<>();

    public static void requestSeek(
            ResourceLocation oggLocation,
            double seconds) {

        if (!Double.isFinite(seconds) || seconds < 0) {
            return;
        }

        SEEK_REQUESTS.put(oggLocation, seconds);
    }

    public static Double consumeSeek(ResourceLocation oggLocation) {
        return SEEK_REQUESTS.remove(oggLocation);
    }
}