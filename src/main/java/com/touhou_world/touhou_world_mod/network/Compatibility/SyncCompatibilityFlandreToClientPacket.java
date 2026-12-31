package com.touhou_world.touhou_world_mod.network.Compatibility;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilityFlandreToClientPacket {
    public final float value;

    public SyncCompatibilityFlandreToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityFlandreToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityFlandreToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityFlandreToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityFlandreToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilityFlandre(msg)
            );
        });

        context.setPacketHandled(true);
    }
}