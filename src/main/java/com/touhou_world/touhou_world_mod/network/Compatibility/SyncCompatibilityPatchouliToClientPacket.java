package com.touhou_world.touhou_world_mod.network.Compatibility;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilityPatchouliToClientPacket {
    public final float value;

    public SyncCompatibilityPatchouliToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityPatchouliToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityPatchouliToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityPatchouliToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityPatchouliToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilityPatchouli(msg)
            );
        });

        context.setPacketHandled(true);
    }
}