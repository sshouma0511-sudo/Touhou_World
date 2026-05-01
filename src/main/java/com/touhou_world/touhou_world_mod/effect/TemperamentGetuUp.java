package com.touhou_world.touhou_world_mod.effect;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.network.SyncTacticalAbilityTypeToClientPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentPlusPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentPlusToClientPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncTemperamentPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraftforge.network.PacketDistributor;

public class TemperamentGetuUp extends MobEffect {

    public TemperamentGetuUp() {
        super(MobEffectCategory.HARMFUL, 0xAA00FF);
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
                cap.setEffectTemperamentPlus(1, 1 + amplifier);
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentPlusToClientPacket(1, 1 + amplifier)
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
                cap.setEffectTemperamentPlus(1, 0);
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentPlusToClientPacket(1, 0)
                );
            });

        }
    }
}