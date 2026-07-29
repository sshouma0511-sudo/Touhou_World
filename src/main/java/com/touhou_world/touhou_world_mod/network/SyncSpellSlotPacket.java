package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SyncSpellSlotPacket {
    public final int spellSlot;

    public SyncSpellSlotPacket(int spellSlot) {
        this.spellSlot = spellSlot;
    }

    public static void encode(SyncSpellSlotPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.spellSlot);
    }

    public static SyncSpellSlotPacket decode(FriendlyByteBuf buf) {
        return new SyncSpellSlotPacket(buf.readInt());
    }

    public static void handle(SyncSpellSlotPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {

                // ✅ サーバー側 Capability を更新
                player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                    cap.setSpellSlot(msg.spellSlot);
                });

                // ✅ サーバー → クライアントへ同期（ここが重要）
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncSpellSlotToClientPacket(msg.spellSlot)
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
