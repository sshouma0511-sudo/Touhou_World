package com.touhou_world.touhou_world_mod.network;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.FriendlyByteBuf;

import java.util.function.Supplier;

public class SyncMagicalPowerPacket {
    public final int mp;

    public SyncMagicalPowerPacket(int mp) {
        this.mp = mp;
    }

    public static void encode(SyncMagicalPowerPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.mp);
    }

    public static SyncMagicalPowerPacket decode(FriendlyByteBuf buf) {
        return new SyncMagicalPowerPacket(buf.readInt());
    }

    public static void handle(SyncMagicalPowerPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleMagicalPower(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
