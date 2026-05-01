package com.touhou_world.touhou_world_mod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncBulletPowerTypeToClientPacket {
    public final int slot;
    public final String type;

    public SyncBulletPowerTypeToClientPacket(int slot, String type) {
        this.slot = slot;
        this.type = type;
    }

    public static void encode(SyncBulletPowerTypeToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeUtf(msg.type);
    }

    public static SyncBulletPowerTypeToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncBulletPowerTypeToClientPacket(buf.readInt(), buf.readUtf());
    }

    public static void handle(SyncBulletPowerTypeToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleBulletPowerType(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
