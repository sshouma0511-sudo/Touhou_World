package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.boss.Sakuya;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Fifth extends Goal {

    private final Sakuya sakuya;
    private final PathfinderMob mob;

    private int cooldown = 0;
    private int count = 1;
    private int tick = 0;

    public SpellCardGoal_Fifth(Sakuya sakuya) {
        this.sakuya = sakuya;
        this.mob = sakuya;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && sakuya.knife;
    }

    @Override
    public void tick() {

        tick++;

        LivingEntity target = mob.getTarget();

        if (target != null && target.isAlive()) {
            mob.getLookControl().setLookAt(target, 30, 30);

            double dist = mob.distanceTo(target);
            if (dist > 32.0D) {
                mob.getNavigation().moveTo(target, 1.2D);
            }
        }

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        if (target == null) return;

        // ============================================================
        // ★ count1：放射状の壁（Radial Wall）
        // ============================================================
        if (count == 1) {

            double[] speeds = {0.3, 0.45, 0.6, 0.8, 1.0};
            int divisions = 36;

            int cycle = speeds.length * 2;
            int localTick = tick % cycle;

            if (localTick % 2 == 0) {

                int layer = localTick / 2;
                double speed = speeds[layer];

                double ox = mob.getX();
                double oy = mob.getY() + 1.0;
                double oz = mob.getZ();

                for (int i = 0; i < divisions; i++) {

                    double angle = Math.toRadians((360.0 / divisions) * i);

                    double vx = Math.cos(angle) * speed;
                    double vz = Math.sin(angle) * speed;

                    RiceBullet bullet = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            mob.level(),
                            ox, oy, oz
                    );
                    bullet.setDeltaMovement(vx, 0, vz);
                    bullet.takeDamageTouhou(false);


                    mob.level().addFreshEntity(bullet);
                }
            }

            if (tick >= 40) {
                tick = 0;
                count = 2;
                cooldown = 10;
            }

            return;
        }

        // ============================================================
        // ★ count2：右・左・右前・左前から球状 Rice 弾幕
        // ============================================================
        if (count == 2) {

            float yaw = mob.getYRot();
            double rad = Math.toRadians(yaw);

            Vec3[] baseOffsets = new Vec3[]{
                    new Vec3( 3, 1.0, 0),   // 右
                    new Vec3(-3, 1.0, 0),   // 左
                    new Vec3( 3, 1.0, 3),   // 右斜め前
                    new Vec3(-3, 1.0, 3)    // 左斜め前
            };

            Vec3[] offsets = new Vec3[4];

            for (int i = 0; i < 4; i++) {
                Vec3 b = baseOffsets[i];

                double rx = b.x * Math.cos(rad) - b.z * Math.sin(rad);
                double rz = b.x * Math.sin(rad) + b.z * Math.cos(rad);

                offsets[i] = new Vec3(rx, b.y, rz);
            }

            int yawDiv = 24;
            int pitchDiv = 12;

            double[] speeds2 = {0.4, 0.8};

            for (Vec3 off : offsets) {

                double ox = mob.getX() + off.x;
                double oy = mob.getY() + off.y;
                double oz = mob.getZ() + off.z;

                for (double speed : speeds2) {

                    for (int iy = 0; iy < yawDiv; iy++) {
                        double yawRad = Math.toRadians((360.0 / yawDiv) * iy);

                        for (int ip = 0; ip < pitchDiv; ip++) {
                            double pitchRad = Math.toRadians((-90.0 + (180.0 / (pitchDiv - 1)) * ip));

                            double vx = Math.cos(pitchRad) * Math.cos(yawRad) * speed;
                            double vy = Math.sin(pitchRad) * speed;
                            double vz = Math.cos(pitchRad) * Math.sin(yawRad) * speed;

                            RiceBullet bullet = new RiceBullet(
                                    Touhou_World_Entities.RICE_BULLET.get(),
                                    mob.level(),
                                    ox, oy, oz
                            );
                            bullet.setDeltaMovement(vx, vy, vz);
                            bullet.takeDamageTouhou(false);


                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
            }

            cooldown = 20;
            count = 1;
            tick = 0;
        }
    }
}
