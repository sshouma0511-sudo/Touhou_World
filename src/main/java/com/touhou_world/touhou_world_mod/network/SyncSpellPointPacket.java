package com.touhou_world.touhou_world_mod.network;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.FriendlyByteBuf;

import java.util.function.Supplier;

public class SyncSpellPointPacket {
    public final int sp;

    public SyncSpellPointPacket(int sp) {
        this.sp = sp;
    }

    public static void encode(SyncSpellPointPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.sp);
    }

    public static SyncSpellPointPacket decode(FriendlyByteBuf buf) {
        return new SyncSpellPointPacket(buf.readInt());
    }

    public static void handle(SyncSpellPointPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleSpellPoint(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
