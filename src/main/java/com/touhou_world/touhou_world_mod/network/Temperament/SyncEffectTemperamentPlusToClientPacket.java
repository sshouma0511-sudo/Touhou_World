package com.touhou_world.touhou_world_mod.network.Temperament;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncEffectTemperamentPlusToClientPacket {
    public final int slot;
    public final int value;

    public SyncEffectTemperamentPlusToClientPacket(int slot, int value) {
        this.slot = slot;
        this.value = value;
    }

    public static void encode(SyncEffectTemperamentPlusToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeInt(msg.value);
    }

    public static SyncEffectTemperamentPlusToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncEffectTemperamentPlusToClientPacket(buf.readInt(), buf.readInt());
    }

    public static void handle(SyncEffectTemperamentPlusToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleEffectTemperamentPlus(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
