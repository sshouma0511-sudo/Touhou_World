package com.touhou_world.touhou_world_mod.network.Compatibility;

import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentPlusToClientPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncCompatibilityRumiaToClientPacket {
    public final float value;

    public SyncCompatibilityRumiaToClientPacket(float value) {
        this.value = value;
    }

    public static void encode(SyncCompatibilityRumiaToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.value);
    }

    public static SyncCompatibilityRumiaToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncCompatibilityRumiaToClientPacket(buf.readFloat());
    }

    public static void handle(SyncCompatibilityRumiaToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleCompatibilityRumia(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
