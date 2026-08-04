package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.entity.DarkAura;
import com.touhou_world.touhou_world_mod.entity.Freeze;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.UUID;

import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.*;

public class CirnoAbility {
    public static void TacticalAbility(LivingEntity user, Level level, UUID id) {
        cooldown1.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        cooldown3.putIfAbsent(id, 0);
        cooldown4.putIfAbsent(id, 0);
        user.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            int type = cap.getType();
            BlockPos center = user.blockPosition();
            //
            if (type == 1 && cooldown1.get(id) <= 0) {
                Block blockICE = Blocks.ICE;
                Block blockOBSIDIAN = Blocks.OBSIDIAN;
                Block blockCOBBLESTONE = Blocks.COBBLESTONE;
                Block blockAIR = Blocks.AIR;
                int radius = 10;
                for (int x = -radius; x <= radius; x++) {
                    for (int y = -radius; y <= radius; y++) {
                        for (int z = -radius; z <= radius; z++) {

                            BlockPos pos = center.offset(x, y, z);
                            if (level.getBlockState(pos).is(Blocks.WATER)) level.setBlock(pos, blockICE.defaultBlockState(), 3);
                            if (level.getBlockState(pos).is(Blocks.LAVA)) level.setBlock(pos, blockOBSIDIAN.defaultBlockState(), 3);
                            if (level.getBlockState(pos).is(Blocks.MAGMA_BLOCK)) level.setBlock(pos, blockCOBBLESTONE.defaultBlockState(), 3);
                            if (level.getBlockState(pos).is(Blocks.FIRE)) level.setBlock(pos, blockAIR.defaultBlockState(), 3);
                        }
                    }
                }
                cooldown1.put(id, 3*20);
            }
            //
            if (type == 2 && cooldown2.get(id) <= 0) {
                Vec3 look = user.getLookAngle();
                Freeze freeze = new Freeze(Touhou_World_Entities.FREEZE.get(), level);
                freeze.moveTo(user.getX() + look.x * 0.5F, user.getEyeY() - 1.0F, user.getZ() + look.z * 0.5F, user.getYRot(), user.getXRot());
                freeze.setDeltaMovement(look.scale(2.0));
                freeze.setOwner(user);
                level.addFreshEntity(freeze);
                cooldown2.put(id, 10*20);
            }
            //
            if (type == 3 && cooldown3.get(id) <= 0) {
                Block blockPACKED_ICE = Blocks.PACKED_ICE;
                int radius = 10;
                for (int x = -radius; x <= radius; x++) {
                    for (int y = -radius; y <= -1; y++) {
                        for (int z = -radius; z <= radius; z++) {

                            BlockPos pos = center.offset(x, y, z);
                            if (level.getBlockState(pos).is(Blocks.AIR)) level.setBlock(pos, blockPACKED_ICE.defaultBlockState(), 3);
                        }
                    }
                }
                cooldown3.put(id, 15*20);
            }
            //
            if (type == 4 && cooldown4.get(id) <= 0) {
                MobEffectInstance effect = new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_UP_FIRE.get(), 15 * 20, 0, true, true);
                // 半径 10 ブロック
                double radius = 10.0;
                List<LivingEntity> list = user.level().getEntitiesOfClass(
                        LivingEntity.class,
                        user.getBoundingBox().inflate(radius)
                );
                for (LivingEntity entity : list) {
                    entity.addEffect(effect);
                }
                cooldown4.put(id, 30*20);
            }
        });
    }
}
