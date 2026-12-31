package com.touhou_world.touhou_world_mod.network.Compatibility;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilityRemiliaToClientPacket {
    public final float value;

    public SyncCompatibilityRemiliaToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityRemiliaToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityRemiliaToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityRemiliaToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityRemiliaToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilityRemilia(msg)
            );
        });

        context.setPacketHandled(true);
    }
}