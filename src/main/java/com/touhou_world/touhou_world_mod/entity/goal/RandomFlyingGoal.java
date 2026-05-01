package com.touhou_world.touhou_world_mod.entity.goal;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class RandomFlyingGoal extends Goal {

    private final Mob mob;
    private final double speed;
    private int cooldown = 0;

    public RandomFlyingGoal(Mob mob, double speed) {
        this.mob = mob;
        this.speed = speed;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        return true; // 常に動作
    }

    @Override
    public void tick() {
        if (cooldown > 0) {
            cooldown--;
            return;
        }

        cooldown = 40 + mob.getRandom().nextInt(40); // 40〜80tickごとに方向転換

        Vec3 pos = mob.position();

        double x = pos.x + (mob.getRandom().nextDouble() - 0.5) * 16;
        double y = pos.y + (mob.getRandom().nextDouble() - 0.5) * 8;
        double z = pos.z + (mob.getRandom().nextDouble() - 0.5) * 16;

        mob.getNavigation().moveTo(x, y, z, speed);
    }
}
