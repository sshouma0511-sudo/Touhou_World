package com.touhou_world.touhou_world_mod;

import java.util.function.Supplier;
import com.touhou_world.touhou_world_mod.spell_card.SpellCardAttack;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

public class UseSpellCardPacket {
    public UseSpellCardPacket() {
        // データなしパケットなので空でOK
    }

    public static void encode(UseSpellCardPacket msg, FriendlyByteBuf buf) {
        // 何も書かない
    }

    public static UseSpellCardPacket decode(FriendlyByteBuf buf) {
        // データなしなので、そのまま新しいインスタンスを返すだけ
        return new UseSpellCardPacket();
    }

    public static void handle(UseSpellCardPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                SpellCardAttack.performSpellcardAttack(player);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
