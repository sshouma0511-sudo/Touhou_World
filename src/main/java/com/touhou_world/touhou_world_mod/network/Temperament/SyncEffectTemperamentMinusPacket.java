package com.touhou_world.touhou_world_mod.network.Temperament;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncEffectTemperamentMinusPacket {
    public final int slot;
    public final int value;

    public SyncEffectTemperamentMinusPacket(int slot, int value) {
        this.slot = slot;
        this.value = value;
    }

    public static void encode(SyncEffectTemperamentMinusPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeInt(msg.value);
    }

    public static SyncEffectTemperamentMinusPacket decode(FriendlyByteBuf buf) {
        return new SyncEffectTemperamentMinusPacket(buf.readInt(), buf.readInt());
    }

    public static void handle(SyncEffectTemperamentMinusPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                    cap.setEffectTemperamentMinus(msg.slot, msg.value);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentMinusToClientPacket(msg.slot, msg.value)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
