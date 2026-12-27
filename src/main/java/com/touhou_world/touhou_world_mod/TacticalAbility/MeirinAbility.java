package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.UUID;

import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.*;

public class MeirinAbility {
    public static void TacticalAbility(LivingEntity user, Level level, UUID id) {
        cooldown1.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        cooldown3.putIfAbsent(id, 0);
        cooldown4.putIfAbsent(id, 0);
        user.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            int type = cap.getType();
            Block block = Touhou_World_Blocks.DARKNESS_BLOCK.get();
            BlockPos center = user.blockPosition();
            //
            if (type == 1 && cooldown1.get(id) <= 0) {
                user.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 30 * 20, 2, true, true));
                cooldown1.put(id, 40*20);
            }
            //
            if (type == 2 && cooldown2.get(id) <= 0) {
                user.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 30 * 20, 2, true, true));
                cooldown2.put(id, 40*20);
            }
            //
            if (type == 3 && cooldown3.get(id) <= 0) {
                user.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 30 * 20, 2, true, true));
                cooldown3.put(id, 40*20);
            }
            //
            if (type == 4 && cooldown4.get(id) <= 0) {
                user.addEffect(new MobEffectInstance(MobEffects.JUMP, 30 * 20, 2, true, true));
                cooldown4.put(id, 40*20);
            }
        });
    }
}
