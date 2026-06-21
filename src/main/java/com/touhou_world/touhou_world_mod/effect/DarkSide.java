package com.touhou_world.touhou_world_mod.effect;

import com.touhou_world.touhou_world_mod.network.PacketHandler;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;

public class DarkSide extends MobEffect {

    public DarkSide() {
        super(MobEffectCategory.HARMFUL, 0x000000);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity instanceof ServerPlayer player) {
            // 周囲のプレイヤー（と自分）に「透明化ON」を同期
            PacketHandler.sendToTrackingPlayers(player, player.getUUID(), true);
        }
    }

    @Override
    public void removeAttributeModifiers(LivingEntity entity, AttributeMap map, int amplifier) {
        if (entity instanceof ServerPlayer player) {
            // 周囲のプレイヤー（と自分）に「透明化OFF」を同期
            super.removeAttributeModifiers(entity, map, amplifier); // 本来の処理を呼ぶ
            PacketHandler.sendToTrackingPlayers(player, player.getUUID(), false);
        }
    }

    // ★これを忘れると applyEffectTick が動きません！
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}