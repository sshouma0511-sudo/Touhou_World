package com.touhou_world.touhou_world_mod.network.AllPacket;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncBulletColorAllPacket {
    public final String[] color;
    public final int selectedType;

    public SyncBulletColorAllPacket(String[] color, int selectedType) {
        this.color = color;
        this.selectedType = selectedType;
    }

    public static void encode(SyncBulletColorAllPacket msg, FriendlyByteBuf buf) {
        for (int i = 0; i < 4; i++) buf.writeUtf(msg.color[i]);
        buf.writeInt(msg.selectedType);
    }

    public static SyncBulletColorAllPacket decode(FriendlyByteBuf buf) {
        String[] color = new String[4];
        int selectedType;

        for (int i = 0; i < 4; i++) color[i] = buf.readUtf();
        selectedType = buf.readInt();

        return new SyncBulletColorAllPacket(color, selectedType);
    }

    public static void handle(SyncBulletColorAllPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleBulletColorAll(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
