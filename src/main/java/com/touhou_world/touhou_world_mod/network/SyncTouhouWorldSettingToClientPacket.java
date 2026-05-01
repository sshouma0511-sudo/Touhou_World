package com.touhou_world.touhou_world_mod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncTouhouWorldSettingToClientPacket {
    public final boolean notification;
    public final boolean compactUI;
    public final boolean offhandItem;

    public SyncTouhouWorldSettingToClientPacket(boolean notification, boolean compactUI, boolean offhandItem) {
        this.notification = notification;
        this.compactUI = compactUI;
        this.offhandItem = offhandItem;
    }

    public static void encode(SyncTouhouWorldSettingToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.notification);
        buf.writeBoolean(msg.compactUI);
        buf.writeBoolean(msg.offhandItem);
    }

    public static SyncTouhouWorldSettingToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncTouhouWorldSettingToClientPacket(buf.readBoolean(), buf.readBoolean() , buf.readBoolean());
    }

    public static void handle(SyncTouhouWorldSettingToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleTouhouWorldSetting(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
