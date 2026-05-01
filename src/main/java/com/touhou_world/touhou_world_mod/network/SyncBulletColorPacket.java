package com.touhou_world.touhou_world_mod.network;

import java.util.function.Supplier; // ✅ これが正しい

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

public class SyncBulletColorPacket {
    public final int slot;
    public final String color;

    public SyncBulletColorPacket(int slot, String color) {
        this.slot = slot;
        this.color = color;
    }

    public static void encode(SyncBulletColorPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeUtf(msg.color);
    }

    public static SyncBulletColorPacket decode(FriendlyByteBuf buf) {
        return new SyncBulletColorPacket(buf.readInt(), buf.readUtf());
    }

    public static void handle(SyncBulletColorPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
                    cap.setColor(msg.slot, msg.color);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncBulletColorToClientPacket(msg.slot, msg.color)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}