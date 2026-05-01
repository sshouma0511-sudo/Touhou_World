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

public class TemperamentNitiDown extends MobEffect {

    public TemperamentNitiDown() {
        super(MobEffectCategory.HARMFUL, 0xFFFFDE);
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
                cap.setEffectTemperamentMinus(0, -1 - amplifier);
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentMinusToClientPacket(0, -1 - amplifier)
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
                cap.setEffectTemperamentMinus(0, 0);
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentMinusToClientPacket(0, 0)
                );
            });

        }
    }
}