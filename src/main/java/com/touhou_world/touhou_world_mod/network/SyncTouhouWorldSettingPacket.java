package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncTouhouWorldSettingPacket {
    public final boolean notification;
    public final boolean compactUI;
    public final boolean offhandItem;

    public SyncTouhouWorldSettingPacket(boolean notification, boolean compactUI, boolean offhandItem) {
        this.notification = notification;
        this.compactUI = compactUI;
        this.offhandItem = offhandItem;
    }

    public static void encode(SyncTouhouWorldSettingPacket msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.notification);
        buf.writeBoolean(msg.compactUI);
        buf.writeBoolean(msg.offhandItem);
    }

    public static SyncTouhouWorldSettingPacket decode(FriendlyByteBuf buf) {
        return new SyncTouhouWorldSettingPacket(buf.readBoolean(), buf.readBoolean(), buf.readBoolean());
    }

    public static void handle(SyncTouhouWorldSettingPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
                    cap.setNotification(msg.notification);
                    cap.setCompactUI(msg.compactUI);
                    cap.setOffhandItem(msg.offhandItem);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncTouhouWorldSettingToClientPacket(msg.notification, msg.compactUI, msg.offhandItem)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
