package com.touhou_world.touhou_world_mod.network.Compatibility;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilityMeirinToClientPacket {
    public final float value;

    public SyncCompatibilityMeirinToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityMeirinToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityMeirinToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityMeirinToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityMeirinToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilityMeirin(msg)
            );
        });

        context.setPacketHandled(true);
    }
}