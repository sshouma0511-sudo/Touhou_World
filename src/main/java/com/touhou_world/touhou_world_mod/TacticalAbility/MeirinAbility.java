package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import net.minecraft.core.BlockPos;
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
                cooldown1.put(id, 10*20);
            }
            //
            if (type == 2 && cooldown2.get(id) <= 0) {
                cooldown2.put(id, 2*20);
            }
            //
            if (type == 3 && cooldown3.get(id) <= 0) {
                cooldown3.put(id, 5*20);
            }
            //
            if (type == 4 && cooldown4.get(id) <= 0) {
                cooldown4.put(id, 30*20);
            }
        });
    }
}
