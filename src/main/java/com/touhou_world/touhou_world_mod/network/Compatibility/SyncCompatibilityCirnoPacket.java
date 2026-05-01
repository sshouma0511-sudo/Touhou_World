package com.touhou_world.touhou_world_mod.network.Compatibility;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncCompatibilityCirnoPacket {
    public final float value;

    public SyncCompatibilityCirnoPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityCirnoPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityCirnoPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityCirnoPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityCirnoPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                    cap.setCompatibilityCirno(msg.value);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncCompatibilityCirnoToClientPacket(msg.value)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
