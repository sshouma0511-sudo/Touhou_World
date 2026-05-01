package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.BulletPowerType.BulletPowerTypeCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncBulletPowerTypePacket {
    public final int slot;
    public final String type;

    public SyncBulletPowerTypePacket(int slot, String type) {
        this.slot = slot;
        this.type = type;
    }

    public static void encode(SyncBulletPowerTypePacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeUtf(msg.type);
    }

    public static SyncBulletPowerTypePacket decode(FriendlyByteBuf buf) {
        return new SyncBulletPowerTypePacket(buf.readInt(), buf.readUtf());
    }

    public static void handle(SyncBulletPowerTypePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(cap -> {
                    cap.setBulletPowerType(msg.slot, msg.type);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncBulletPowerTypeToClientPacket(msg.slot, msg.type)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
