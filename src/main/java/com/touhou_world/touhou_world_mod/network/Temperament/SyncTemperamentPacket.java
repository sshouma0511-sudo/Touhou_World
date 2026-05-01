package com.touhou_world.touhou_world_mod.network.Temperament;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusPacket;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusToClientPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncTemperamentPacket {
    public final int slot;
    public final int value;

    public SyncTemperamentPacket(int slot, int value) {
        this.slot = slot;
        this.value = value;
    }

    public static void encode(SyncTemperamentPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeInt(msg.value);
    }

    public static SyncTemperamentPacket decode(FriendlyByteBuf buf) {
        return new SyncTemperamentPacket(buf.readInt(), buf.readInt());
    }

    public static void handle(SyncTemperamentPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                    cap.setTemperament(msg.slot, msg.value);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncTemperamentToClientPacket(msg.slot, msg.value)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
