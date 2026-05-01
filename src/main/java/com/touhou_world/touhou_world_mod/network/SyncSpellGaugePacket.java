package com.touhou_world.touhou_world_mod.network;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.FriendlyByteBuf;

import java.util.function.Supplier;

public class SyncSpellGaugePacket {
    public final int gauge;

    public SyncSpellGaugePacket(int gauge) {
        this.gauge = gauge;
    }

    public static void encode(SyncSpellGaugePacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.gauge);
    }

    public static SyncSpellGaugePacket decode(FriendlyByteBuf buf) {
        return new SyncSpellGaugePacket(buf.readInt());
    }

    public static void handle(SyncSpellGaugePacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleSpellGauge(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
