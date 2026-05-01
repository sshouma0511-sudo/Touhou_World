package com.touhou_world.touhou_world_mod.blockentity;

import com.touhou_world.touhou_world_mod.entity.IFairy;
import com.touhou_world.touhou_world_mod.entity.fairy.FairyGreen;
import com.touhou_world.touhou_world_mod.entity.fairy.FairyYellow;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class BanknoteFairyBlockEntity extends BlockEntity {

    private int tickCounter = 0;

    public BanknoteFairyBlockEntity(BlockPos pos, BlockState state) {
        super(Touhou_World_BlockEntities.BANKNOTE_FAIRY.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, BanknoteFairyBlockEntity be) {
        if (level.isClientSide) return;

        be.tickCounter++;

        if (be.tickCounter % 10 != 0) return;

        AABB box = new AABB(pos).inflate(25);

        List<LivingEntity> targets = level.getEntitiesOfClass(
                LivingEntity.class,
                box,
                e -> e instanceof IFairy
        );

        for (LivingEntity entity : targets) {
            entity.hurt(level.damageSources().magic(), 5.0F);
            // パーティクル（例：HAPPY_VILLAGER）
            level.addParticle(
                    net.minecraft.core.particles.ParticleTypes.WITCH,
                    entity.getX(),
                    entity.getY() + entity.getBbHeight() * 0.5,
                    entity.getZ(),
                    0, 0.1, 0
            );
            // 発光エフェクト（2秒）
            entity.addEffect(new MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.GLOWING,
                    10, // 40tick = 2秒
                    0,
                    false,
                    false
            ));
        }

        be.tickCounter = 0;
    }
}
