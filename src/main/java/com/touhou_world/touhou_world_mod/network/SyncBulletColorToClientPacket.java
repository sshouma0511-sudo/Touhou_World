package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.HUDOverlay;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.FriendlyByteBuf;

import java.util.function.Supplier;

public class SyncBulletColorToClientPacket {
    public final int slot;
    public final String color;

    public SyncBulletColorToClientPacket(int slot, String color) {
        this.slot = slot;
        this.color = color;
    }

    public static void encode(SyncBulletColorToClientPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeUtf(msg.color);
    }

    public static SyncBulletColorToClientPacket decode(FriendlyByteBuf buf) {
        return new SyncBulletColorToClientPacket(buf.readInt(), buf.readUtf());
    }

    public static void handle(SyncBulletColorToClientPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
                // Capability 更新
                com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleBulletColor(msg);

                // ★ HUD の色更新（クライアント側のみ）
                HUDOverlay.setBulletRGB();
            });
        });

        context.setPacketHandled(true);
    }
}