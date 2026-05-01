package com.touhou_world.touhou_world_mod.client.renderer;

import com.google.common.base.Supplier;
import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.TouhouWorldClientData;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ChunkBorderRenderer {

    @SubscribeEvent
    public static void onRenderWorld(RenderLevelStageEvent event) {
        if (!net.minecraft.client.Minecraft.getInstance().options.renderDebug) return;
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES) return;

        PoseStack pose = event.getPoseStack();
        Camera camera = event.getCamera();
        Vec3 camPos = camera.getPosition();

        // ★ 修正ポイント: Minecraft インスタンスから renderBuffers() メソッドを呼ぶ
        var bufferSource = net.minecraft.client.Minecraft.getInstance().renderBuffers().bufferSource();
        var buffer = bufferSource.getBuffer(RenderType.lines());

        List<ChunkPos> copy = new ArrayList<>(TouhouWorldClientData.CHUNKS_TO_RENDER);

        for (ChunkPos chunk : copy) {
            // ... (以下、描画処理)
            AABB box = new AABB(
                    chunk.getMinBlockX(), -64, chunk.getMinBlockZ(),
                    chunk.getMaxBlockX() + 1, 320, chunk.getMaxBlockZ() + 1
            ).move(-camPos.x, -camPos.y, -camPos.z);

            LevelRenderer.renderLineBox(
                    pose,
                    buffer,
                    box,
                    1f, 0f, 1f, 1f
            );
        }

        // 描画を確定させるために最後に追加
        bufferSource.endBatch(RenderType.lines());

        TouhouWorldClientData.CHUNKS_TO_RENDER.clear();
    }

    private final ChunkPos pos;

    public ChunkBorderRenderer(ChunkPos pos) { this.pos = pos; }

    // エンコード・デコード処理は省略（SimpleChannelの設定が必要）

    public static void handle(ChunkBorderRenderer msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            // ★ここが重要：受け取った人のPCのリストに座標を追加する
            TouhouWorldClientData.addChunkToRender(msg.pos);
        });
        ctx.get().setPacketHandled(true);
    }
}