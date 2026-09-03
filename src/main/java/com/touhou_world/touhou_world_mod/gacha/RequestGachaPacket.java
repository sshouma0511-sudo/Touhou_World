package com.touhou_world.touhou_world_mod.gacha;

import com.google.common.base.Supplier;
import com.touhou_world.touhou_world_mod.TacticalAbility.CirnoAbility;
import com.touhou_world.touhou_world_mod.TacticalAbility.MeirinAbility;
import com.touhou_world.touhou_world_mod.TacticalAbility.RumiaAbility;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import com.touhou_world.touhou_world_mod.network.TacticalAbilityPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;

public class RequestGachaPacket {
    public RequestGachaPacket() {}

    public static void encode(RequestGachaPacket msg, FriendlyByteBuf buf) {}

    public static RequestGachaPacket decode(FriendlyByteBuf buf) {
        return new RequestGachaPacket();
    }

    public static void handle(RequestGachaPacket msg, java.util.function.Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player == null) return;  // ← これ必須！

            ItemStack mainHand = player.getMainHandItem();
            ItemStack ticket = new ItemStack(Touhou_World_Items.TICKETOFGACHA.get());

            if (ItemStack.isSameItemSameTags(mainHand, ticket)) {
                Gacha_TheEmbodimentOfScarletDevil.ActiveGacha(player, "");
                player.getAdvancements().award(
                        player.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "lets_gacha")
                        ),
                        "triggered"
                );
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
