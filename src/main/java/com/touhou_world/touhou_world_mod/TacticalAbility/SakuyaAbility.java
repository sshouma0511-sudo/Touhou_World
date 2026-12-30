package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import java.util.UUID;

import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.*;

public class SakuyaAbility {

    public static void TacticalAbility(LivingEntity user, Level level, UUID id) {

        if (level.isClientSide) return;

        cooldown1.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        cooldown3.putIfAbsent(id, 0);
        cooldown4.putIfAbsent(id, 0);

        user.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {

            int type = cap.getType();

            // Type 1: Time Barrier
            if (type == 1 && cooldown1.get(id) <= 0) {

                SakuyaAbilityHandler.activateBarrier(user);

                cooldown1.put(id, 30 * 20);
            }

            // Type 2: HP & MP Full Recovery
            if (type == 2 && cooldown2.get(id) <= 0) {

                SakuyaAbilityHandler.activateFullRecovery(user);

                // クールダウン：5分
                cooldown2.put(id, 5 * 60 * 20);
            }

            // Type 3: Perfect Hide
            if (type == 3 && cooldown3.get(id) <= 0) {

                SakuyaAbilityHandler.activatePerfectHide(user);

                cooldown3.put(id, 40 * 20);
            }

            // Type 4: The World
            if (type == 4 && cooldown4.get(id) <= 0) {

                SakuyaAbilityHandler.activateTimeStop(user);

                cooldown4.put(id, 60 * 20);
            }
        });
    }
}