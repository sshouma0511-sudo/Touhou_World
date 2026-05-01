package com.touhou_world.touhou_world_mod.network;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.FriendlyByteBuf;

import java.util.function.Supplier;

public class SyncPointPacket {
    public final int point;

    public SyncPointPacket(int point) {
        this.point = point;
    }

    public static void encode(SyncPointPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.point);
    }

    public static SyncPointPacket decode(FriendlyByteBuf buf) {
        return new SyncPointPacket(buf.readInt());
    }

    public static void handle(SyncPointPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handlePoint(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
