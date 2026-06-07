package com.touhou_world.touhou_world_mod.effect;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;

public class DarkSide extends MobEffect {

    public DarkSide() {
        super(MobEffectCategory.HARMFUL, 0x000000);
    }

    @Override
    public boolean isDurationEffectTick(int tickCount, int amplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        /*
        entity.level().addParticle(
                ParticleTypes.DRAGON_BREATH, // ← 黒い煙
                entity.getX(),
                entity.getY() + 1.0F,
                entity.getZ(),
                0, 0.01, 0
        );
        if (!entity.level().isClientSide()) {
            entity.setInvisible(true);
        }
         */
    }

    @Override
    public void addAttributeModifiers(LivingEntity entity, AttributeMap map, int amplifier) {
        super.addAttributeModifiers(entity, map, amplifier);

        if (!entity.level().isClientSide()) {
            entity.setInvisible(true);
        }
    }

    @Override
    public void removeAttributeModifiers(LivingEntity entity, AttributeMap map, int amplifier) {
        super.removeAttributeModifiers(entity, map, amplifier);

        if (!entity.level().isClientSide()) {
            entity.setInvisible(false);
        }
    }
}
