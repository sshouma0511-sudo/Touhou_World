package com.touhou_world.touhou_world_mod.network.Compatibility;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilityMarisaToClientPacket {
    public final float value;

    public SyncCompatibilityMarisaToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityMarisaToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityMarisaToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityMarisaToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityMarisaToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilityMarisa(msg)
            );
        });

        context.setPacketHandled(true);
    }
}