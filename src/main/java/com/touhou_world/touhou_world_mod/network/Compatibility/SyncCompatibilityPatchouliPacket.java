package com.touhou_world.touhou_world_mod.network.Compatibility;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncCompatibilityPatchouliPacket {
    public final float value;

    public SyncCompatibilityPatchouliPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityPatchouliPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityPatchouliPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityPatchouliPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityPatchouliPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                    cap.setCompatibilityPatchouli(msg.value);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncCompatibilityPatchouliToClientPacket(msg.value)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}