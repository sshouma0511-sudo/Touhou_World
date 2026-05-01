package com.touhou_world.touhou_world_mod.effect;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentMinusToClientPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraftforge.network.PacketDistributor;

public class TemperamentKaDown extends MobEffect {

    public TemperamentKaDown() {
        super(MobEffectCategory.HARMFUL, 0xFD9200);
    }

    @Override
    public boolean isDurationEffectTick(int tickCount, int amplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.level().isClientSide()) {
            return;
        }
        if (entity instanceof ServerPlayer player) {

            entity.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                cap.setEffectTemperamentMinus(2, -1 - amplifier);
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentMinusToClientPacket(2, -1 - amplifier)
                );
            });

        }
    }

    @Override
    public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
        super.removeAttributeModifiers(entity, attributeMap, amplifier);
        if (entity.level().isClientSide()) {
            return;
        }
        if (entity instanceof ServerPlayer player) {

            entity.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                cap.setEffectTemperamentMinus(2, 0);
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentMinusToClientPacket(2, 0)
                );
            });

        }
    }
}