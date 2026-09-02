package com.touhou_world.touhou_world_mod.network.AllPacket;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncBulletPowerAllPacket {
    public final String[] power;

    public SyncBulletPowerAllPacket(String[] power) {
        this.power = power;
    }

    public static void encode(SyncBulletPowerAllPacket msg, FriendlyByteBuf buf) {
        for (int i = 0; i < 4; i++) buf.writeUtf(msg.power[i]);
    }

    public static SyncBulletPowerAllPacket decode(FriendlyByteBuf buf) {
        String[] power = new String[4];

        for (int i = 0; i < 4; i++) power[i] = buf.readUtf();

        return new SyncBulletPowerAllPacket(power);
    }

    public static void handle(SyncBulletPowerAllPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleBulletPowerAll(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
