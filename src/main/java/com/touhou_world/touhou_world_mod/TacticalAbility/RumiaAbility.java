package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.entity.DarkAura;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.*;

public class RumiaAbility {
    public static void TacticalAbility(LivingEntity user, Level level, UUID id) {
        cooldown1.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        cooldown3.putIfAbsent(id, 0);
        cooldown4.putIfAbsent(id, 0);
        user.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            int type = cap.getType();
            Block block = Touhou_World_Blocks.DARKNESS_BLOCK.get();
            BlockPos center = user.blockPosition();
            // Darkness Room
            if (type == 1 && cooldown1.get(id) <= 0) {
                int radius = 10;

                for (int x = -radius; x <= radius; x++) {
                    for (int y = -radius; y <= radius; y++) {
                        for (int z = -radius; z <= radius; z++) {

                            BlockPos pos = center.offset(x, y, z);
                            if (!level.getBlockState(pos).isAir()) continue;

                            level.setBlock(pos, block.defaultBlockState(), 3);
                        }
                    }
                }
                cooldown1.put(id, 10*20);
            }
            // Collect Darkness
            if (type == 2 && cooldown2.get(id) <= 0) {
                int radius = 10;

                for (int x = -radius; x <= radius; x++) {
                    for (int y = -radius; y <= radius; y++) {
                        for (int z = -radius; z <= radius; z++) {

                            BlockPos pos = center.offset(x, y, z);
                            if (!level.getBlockState(pos).is(Touhou_World_Blocks.DARKNESS_BLOCK.get())) continue;

                            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                        }
                    }
                }
                cooldown2.put(id, 2*20);
            }
            // Dark Aura
            if (type == 3 && cooldown3.get(id) <= 0) {
                Vec3 look = user.getLookAngle();
                DarkAura darkaura = new DarkAura(Touhou_World_Entities.DARK_AURA.get(), level);
                darkaura.moveTo(user.getX() + look.x * 0.5F, user.getEyeY() - 1.0F, user.getZ() + look.z * 0.5F, user.getYRot(), user.getXRot());
                darkaura.setDeltaMovement(look.scale(2.0));
                darkaura.setOwner(user);
                level.addFreshEntity(darkaura);
                cooldown3.put(id, 5*20);
            }
            // Dark Side
            if (type == 4 && cooldown4.get(id) <= 0) {
                user.addEffect(new MobEffectInstance(Touhou_World_Effects.DARK_SIDE.get(), 15*20, 0, true, false));
                user.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 15*20, 2, true, false));
                cooldown4.put(id, 30*20);
            }
        });
    }
}
