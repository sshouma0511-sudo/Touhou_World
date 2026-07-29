package com.touhou_world.touhou_world_mod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncSpellSlotToClientPacket {
    public final int spellSlot;

    public SyncSpellSlotToClientPacket(int spellSlot) {
        this.spellSlot = spellSlot;
    }

    public static void encode(SyncSpellSlotToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.spellSlot);
    }

    public static SyncSpellSlotToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncSpellSlotToClientPacket(buf.readInt());
    }

    public static void handle(SyncSpellSlotToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleSpellSlot(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
