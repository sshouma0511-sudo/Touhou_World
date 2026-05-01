package com.touhou_world.touhou_world_mod.network.Compatibility;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilityCirnoToClientPacket {
    public final float value;

    public SyncCompatibilityCirnoToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityCirnoToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityCirnoToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityCirnoToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityCirnoToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilityCirno(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
