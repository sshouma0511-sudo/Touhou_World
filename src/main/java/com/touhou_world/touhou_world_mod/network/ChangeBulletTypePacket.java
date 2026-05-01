package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class ChangeBulletTypePacket {
    public final int type;

    public ChangeBulletTypePacket(int type) {
        this.type = type;
    }

    public static void encode(ChangeBulletTypePacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.type);
    }

    public static ChangeBulletTypePacket decode(FriendlyByteBuf buf) {
        return new ChangeBulletTypePacket(buf.readInt());
    }

    public static void handle(ChangeBulletTypePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player == null) return;

            // ★ サーバー側 Capability を更新
            player.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
                cap.setSelectedBulletType(msg.type);
            });

            // ★ クライアントへ同期
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncSelectedBulletTypeToClientPacket(msg.type)
            );
        });

        ctx.get().setPacketHandled(true);
    }

}
