package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncSoulPacket {

    private final String soul;

    public SyncSoulPacket(String soul) {
        this.soul = soul;
    }

    public static void encode(SyncSoulPacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.soul);
    }

    public static SyncSoulPacket decode(FriendlyByteBuf buf) {
        return new SyncSoulPacket(buf.readUtf());
    }

    public static void handle(SyncSoulPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            // クライアント側でのみ実行
            if (context.getDirection().getReceptionSide().isClient()) {
                ClientHandler.handle(msg);
            }
        });

        context.setPacketHandled(true);
    }

    // ★ クライアント専用処理はここに分離
    private static class ClientHandler {
        static void handle(SyncSoulPacket msg) {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null) {
                player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                    cap.setSoul(msg.soul);
                });
            }
        }
    }
}