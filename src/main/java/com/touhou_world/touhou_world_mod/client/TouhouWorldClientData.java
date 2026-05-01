package com.touhou_world.touhou_world_mod.client;

import net.minecraft.world.level.ChunkPos;

import java.util.ArrayList;
import java.util.List;

public class TouhouWorldClientData {
    public static final List<ChunkPos> CHUNKS_TO_RENDER = new ArrayList<>();

    public static void addChunkToRender(ChunkPos pos) {
        CHUNKS_TO_RENDER.add(pos);
    }
}