package com.touhou_world.touhou_world_mod.network;

import java.util.function.Supplier;

import com.touhou_world.touhou_world_mod.TacticalAbility.*;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;

public class TacticalAbilityPacket {
    public TacticalAbilityPacket() {}

    public static void encode(TacticalAbilityPacket msg, FriendlyByteBuf buf) {}

    public static TacticalAbilityPacket decode(FriendlyByteBuf buf) {
        return new TacticalAbilityPacket();
    }

    public static void handle(TacticalAbilityPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer user = ctx.get().getSender();
            if (user == null) return; // クライアント側でクラッシュ防止

            UUID id = user.getUUID();
            Level world = user.level();

            user.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                String soul = cap.getSoul();
                if ("Rumia".equals(soul)) {
                    RumiaAbility.TacticalAbility(user, world, id);
                }
                if ("Cirno".equals(soul)) {
                    CirnoAbility.TacticalAbility(user, world, id);
                }
                if ("Meirin".equals(soul)) {
                    MeirinAbility.TacticalAbility(user, world, id);
                }
                if ("Patchouli".equals(soul)) {
                    PatchouliAbility.TacticalAbility(user, world, id);
                }
                if ("Sakuya".equals(soul)) {
                    SakuyaAbility.TacticalAbility(user, world, id);
                }
                if ("Remilia".equals(soul)) {
                    RemiliaAbility.TacticalAbility(user, world, id);
                }
                if ("Flandre".equals(soul)) {
                    FlanderAbility.TacticalAbility(user, world, id);
                }
            });
        });
        ctx.get().setPacketHandled(true);
    }
}