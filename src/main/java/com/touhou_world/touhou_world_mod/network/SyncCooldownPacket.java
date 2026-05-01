package com.touhou_world.touhou_world_mod.network;

import java.util.function.Supplier;

import com.touhou_world.touhou_world_mod.HUDOverlay;
import com.touhou_world.touhou_world_mod.TacticalAbility;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.spell_card.SpellCardAttack;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

public class SyncCooldownPacket {
    private final int cd1;
    private final int cd2;
    private final int cd3;
    private final int cd4;

    public SyncCooldownPacket(int cd1, int cd2, int cd3, int cd4) {
        this.cd1 = cd1;
        this.cd2 = cd2;
        this.cd3 = cd3;
        this.cd4 = cd4;
    }

    public static void encode(SyncCooldownPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.cd1);
        buf.writeInt(msg.cd2);
        buf.writeInt(msg.cd3);
        buf.writeInt(msg.cd4);
    }

    public static SyncCooldownPacket decode(FriendlyByteBuf buf) {
        return new SyncCooldownPacket(buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt());
    }

    public static void handle(SyncCooldownPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            HUDOverlay.cooldown1 = msg.cd1;
            HUDOverlay.cooldown2 = msg.cd2;
            HUDOverlay.cooldown3 = msg.cd3;
            HUDOverlay.cooldown4 = msg.cd4;
        });
        ctx.get().setPacketHandled(true);
    }
}
