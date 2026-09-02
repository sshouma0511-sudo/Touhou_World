package com.touhou_world.touhou_world_mod.network.AllPacket;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncPlayerStatusAllPacket {
    public final int[] status;

    public SyncPlayerStatusAllPacket(int[] status) {
        this.status = status;
    }

    public static void encode(SyncPlayerStatusAllPacket msg, FriendlyByteBuf buf) {
        for (int i = 0; i < 8; i++) buf.writeInt(msg.status[i]);
    }

    public static SyncPlayerStatusAllPacket decode(FriendlyByteBuf buf) {
        int[] status = new int[8];

        for (int i = 0; i < 8; i++) status[i] = buf.readInt();

        return new SyncPlayerStatusAllPacket(status);
    }

    public static void handle(SyncPlayerStatusAllPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handlePlayerStatusAll(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
