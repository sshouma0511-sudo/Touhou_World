package com.touhou_world.touhou_world_mod.network.Temperament;

import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusToClientPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncTemperamentToClientPacket {
    public final int slot;
    public final int value;

    public SyncTemperamentToClientPacket(int slot, int value) {
        this.slot = slot;
        this.value = value;
    }

    public static void encode(SyncTemperamentToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeInt(msg.value);
    }

    public static SyncTemperamentToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncTemperamentToClientPacket(buf.readInt(), buf.readInt());
    }

    public static void handle(SyncTemperamentToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleTemperament(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
