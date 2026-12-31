package com.touhou_world.touhou_world_mod.network.Compatibility;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilitySakuyaToClientPacket {
    public final float value;

    public SyncCompatibilitySakuyaToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilitySakuyaToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilitySakuyaToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilitySakuyaToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilitySakuyaToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilitySakuya(msg)
            );
        });

        context.setPacketHandled(true);
    }
}