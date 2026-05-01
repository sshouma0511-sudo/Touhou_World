package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncTacticalAbilityTypePacket {
    public final int type;

    public SyncTacticalAbilityTypePacket(int type) {
        this.type = type;
    }

    public static void encode(SyncTacticalAbilityTypePacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.type);
    }

    public static SyncTacticalAbilityTypePacket decode(FriendlyByteBuf buf) {
        return new SyncTacticalAbilityTypePacket(buf.readInt());
    }

    public static void handle(SyncTacticalAbilityTypePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
                    cap.setType(msg.type);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncTacticalAbilityTypeToClientPacket(msg.type)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
