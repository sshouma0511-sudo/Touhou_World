package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncSelectedBulletTypePacket {
    public final int selectedType;

    public SyncSelectedBulletTypePacket(int selectedType) {
        this.selectedType = selectedType;
    }

    public static void encode(SyncSelectedBulletTypePacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.selectedType);
    }

    public static SyncSelectedBulletTypePacket decode(FriendlyByteBuf buf) {
        return new SyncSelectedBulletTypePacket(buf.readInt());
    }

    public static void handle(SyncSelectedBulletTypePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
                    cap.setSelectedBulletType(msg.selectedType);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncSelectedBulletTypeToClientPacket(msg.selectedType)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
