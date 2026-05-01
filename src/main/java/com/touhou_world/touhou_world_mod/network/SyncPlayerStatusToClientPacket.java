package com.touhou_world.touhou_world_mod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncPlayerStatusToClientPacket {
    public final int slot;
    public final int value;

    public SyncPlayerStatusToClientPacket(int slot, int value) {
        this.slot = slot;
        this.value = value;
    }

    public static void encode(SyncPlayerStatusToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeInt(msg.value);
    }

    public static SyncPlayerStatusToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncPlayerStatusToClientPacket(buf.readInt(), buf.readInt());
    }

    public static void handle(SyncPlayerStatusToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handlePlayerStatus(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
