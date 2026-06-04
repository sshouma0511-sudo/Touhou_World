package com.touhou_world.touhou_world_mod.effect;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.network.SyncMagicalPowerPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentPlusToClientPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraftforge.network.PacketDistributor;

public class RecoveryMagicalPower extends MobEffect {

    public RecoveryMagicalPower() {
        super(MobEffectCategory.HARMFUL, 0x00FFFF);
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

            entity.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(cap -> {
                cap.setMagicalPower(cap.getMagicalPower()+1+amplifier);
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncMagicalPowerPacket(cap.getMagicalPower())
                );
            });
        }
    }
}