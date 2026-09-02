package com.touhou_world.touhou_world_mod.network.AllPacket;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.network.SyncSoulPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncSpellPointAllPacket {
    public final String soul;
    public final int gauge;
    public final int spellPoint;
    public final int point;
    public final int spellSlot;

    public SyncSpellPointAllPacket(String soul, int gauge, int spellPoint, int point, int spellSlot) {
        this.soul = soul;
        this.gauge = gauge;
        this.spellPoint = spellPoint;
        this.point = point;
        this.spellSlot = spellSlot;
    }

    public static void encode(SyncSpellPointAllPacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.soul);
        buf.writeInt(msg.gauge);
        buf.writeInt(msg.spellPoint);
        buf.writeInt(msg.point);
        buf.writeInt(msg.spellSlot);
    }

    public static SyncSpellPointAllPacket decode(FriendlyByteBuf buf) {
        return new SyncSpellPointAllPacket(buf.readUtf(), buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt());
    }

    public static void handle(SyncSpellPointAllPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleSpellPointAll(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
