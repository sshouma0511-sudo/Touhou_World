package com.touhou_world.touhou_world_mod.network;

import java.util.function.Supplier; // ✅ これが正しい

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatus;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

public class SyncPlayerStatusPacket {
    public final int slot;
    public final int value;

    public SyncPlayerStatusPacket(int slot, int value) {
        this.slot = slot;
        this.value = value;
    }

    public static void encode(SyncPlayerStatusPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.slot);
        buf.writeInt(msg.value);
    }

    public static SyncPlayerStatusPacket decode(FriendlyByteBuf buf) {
        return new SyncPlayerStatusPacket(buf.readInt(), buf.readInt());
    }

    public static void handle(SyncPlayerStatusPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                    cap.setStatus(msg.slot, msg.value);
                    //HP設定
                    if (msg.slot == 4) {
                        AttributeInstance maxHealth = player.getAttribute(Attributes.MAX_HEALTH);
                        if (maxHealth != null) {
                            maxHealth.setBaseValue(msg.value);
                        }
                    }
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncPlayerStatusToClientPacket(msg.slot, msg.value)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
