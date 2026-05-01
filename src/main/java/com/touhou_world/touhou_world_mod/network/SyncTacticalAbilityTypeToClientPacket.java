package com.touhou_world.touhou_world_mod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncTacticalAbilityTypeToClientPacket {
    public final int type;

    public SyncTacticalAbilityTypeToClientPacket(int type) {
        this.type = type;
    }

    public static void encode(SyncTacticalAbilityTypeToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.type);
    }

    public static SyncTacticalAbilityTypeToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncTacticalAbilityTypeToClientPacket(buf.readInt());
    }

    public static void handle(SyncTacticalAbilityTypeToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleTacticalAbilityType(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
