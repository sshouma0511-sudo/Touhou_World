package com.touhou_world.touhou_world_mod.network;

import java.util.function.Supplier;
import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

public class RequestSetSpellPointPacket {
    public final int value;

    public RequestSetSpellPointPacket(int value) {
        this.value = value;
    }

    public static void encode(RequestSetSpellPointPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.value);
    }

    public static RequestSetSpellPointPacket decode(FriendlyByteBuf buf) {
        return new RequestSetSpellPointPacket(buf.readInt());
    }

    public static void handle(RequestSetSpellPointPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player == null) return;

            player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                cap.setSpellPoint(msg.value);

                // サーバー → クライアントへ同期
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncSpellPointPacket(cap.getSpellPoint())
                );
            });
        });
        ctx.get().setPacketHandled(true);
    }
}
