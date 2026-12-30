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

import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown1;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown2;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown3;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown4;

public class RemiliaAbility {
    public static void TacticalAbility(LivingEntity user, Level level, UUID id) {
        cooldown1.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        cooldown3.putIfAbsent(id, 0);
        cooldown4.putIfAbsent(id, 0);
        user.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            int type = cap.getType();
            if (type == 1 && cooldown1.get(id) <= 0) {
                for (int i = 0; i < 10; i++) {
                    Bat bat = new Bat(EntityType.BAT, level);
                    bat.moveTo(user.getX(), user.getEyeY() - 1.0, user.getZ(), user.getYRot(), user.getXRot());
                    bat.setResting(false);
                    level.addFreshEntity(bat);
                }
                user.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 5*20, 1, true, false));
                cooldown1.put(id, 20*20);
            }
            if (type == 2 && cooldown2.get(id) <= 0) {
                for (int i = 0; i < 10; i++) {
                    Bat bat = new Bat(EntityType.BAT, level);
                    bat.moveTo(user.getX(), user.getEyeY() - 1.0, user.getZ(), user.getYRot(), user.getXRot());
                    bat.setResting(false);
                    level.addFreshEntity(bat);
                }
                user.addEffect(new MobEffectInstance(Touhou_World_Effects.RECOVERYMAGICALPOWER.get(), 5*20, 0, true, false));
                cooldown2.put(id, 20*20);
            }
            if (type == 3 && cooldown3.get(id) <= 0) {
                for (int i = 0; i < 10; i++) {
                    Bat bat = new Bat(EntityType.BAT, level);
                    bat.moveTo(user.getX(), user.getEyeY() - 1.0, user.getZ(), user.getYRot(), user.getXRot());
                    bat.setResting(false);
                    level.addFreshEntity(bat);
                }
                user.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 5*20, 1, true, false));
                cooldown3.put(id, 20*20);
            }
            if (type == 4 && cooldown4.get(id) <= 0) {
                for (int i = 0; i < 10; i++) {
                    Bat bat = new Bat(EntityType.BAT, level);
                    bat.moveTo(user.getX(), user.getEyeY() - 1.0, user.getZ(), user.getYRot(), user.getXRot());
                    bat.setResting(false);
                    level.addFreshEntity(bat);
                }
                user.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5*20, 1, true, false));
                cooldown4.put(id, 20*20);
            }
        });
    }
}
