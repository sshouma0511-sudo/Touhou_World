package com.touhou_world.touhou_world_mod;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SendPrivateMessage {
    private final String text;

    public SendPrivateMessage(String text) {
        this.text = text;
    }

    public SendPrivateMessage(FriendlyByteBuf buf) {
        this.text = buf.readUtf();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUtf(text);
    }

    public static void handle(SendPrivateMessage msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                player.sendSystemMessage(Component.literal(msg.text));
            }
        });
        ctx.get().setPacketHandled(true);
    }
}

