package com.touhou_world.touhou_world_mod.network;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.FriendlyByteBuf;

import java.util.function.Supplier;

public class SyncSelectedBulletTypeToClientPacket {
    public final int selectedType;

    public SyncSelectedBulletTypeToClientPacket(int selectedType) {
        this.selectedType = selectedType;
    }

    public static void encode(SyncSelectedBulletTypeToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.selectedType);
    }

    public static SyncSelectedBulletTypeToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncSelectedBulletTypeToClientPacket(buf.readInt());
    }

    public static void handle(SyncSelectedBulletTypeToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleSelectedBulletType(msg)
            );
        });

        context.setPacketHandled(true);
    }
}