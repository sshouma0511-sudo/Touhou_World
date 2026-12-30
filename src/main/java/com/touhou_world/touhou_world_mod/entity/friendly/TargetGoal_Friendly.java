package com.touhou_world.touhou_world_mod.entity.friendly;

import com.touhou_world.touhou_world_mod.entity.boss.*;
import com.touhou_world.touhou_world_mod.entity.fairy.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;

public class TargetGoal_Friendly {
    public static void registerTargets(PathfinderMob mob, GoalSelector selector) {

        selector.addGoal(1, new HurtByTargetGoal(mob));

        // 妖精
        addTarget(mob, selector, FairyBlue.class);
        addTarget(mob, selector, FairyGreen.class);
        addTarget(mob, selector, FairyPurple.class);
        addTarget(mob, selector, FairyRed.class);
        addTarget(mob, selector, FairyYellow.class);

        // ボス
        addTarget(mob, selector, Reimu.class);
        addTarget(mob, selector, Rumia.class);
        addTarget(mob, selector, Cirno.class);
        addTarget(mob, selector, Meirin.class);
        addTarget(mob, selector, Patchouli.class);
        addTarget(mob, selector, Sakuya.class);
        addTarget(mob, selector, Remilia.class);
        addTarget(mob, selector, Flandre.class);
        addTarget(mob, selector, FlandreClone.class);
    }

    private static <T extends LivingEntity> void addTarget(
            Mob mob,
            GoalSelector selector,
            Class<T> targetClass
    ) {
        NearestAttackableTargetGoal<T> goal =
                new NearestAttackableTargetGoal<>(
                        mob,
                        targetClass,
                        true
                );

        goal.setUnseenMemoryTicks(200);

        selector.addGoal(2, goal);
    }
}
