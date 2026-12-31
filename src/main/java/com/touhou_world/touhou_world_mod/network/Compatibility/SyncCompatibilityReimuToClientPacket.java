package com.touhou_world.touhou_world_mod.network.Compatibility;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilityReimuToClientPacket {
    public final float value;

    public SyncCompatibilityReimuToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityReimuToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityReimuToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityReimuToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityReimuToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilityReimu(msg)
            );
        });

        context.setPacketHandled(true);
    }
}