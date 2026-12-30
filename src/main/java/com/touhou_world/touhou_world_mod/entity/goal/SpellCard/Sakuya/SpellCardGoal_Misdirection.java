package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.boss.Sakuya;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.KunaiBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Misdirection extends Goal {

    private final Sakuya sakuya;
    private final PathfinderMob mob;

    private int cooldown = 0;
    private int count = 1;

    public SpellCardGoal_Misdirection(Sakuya sakuya) {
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

        float baseYaw = mob.getYRot();   // ← 追加
        float pitch = mob.getXRot();     // ← 追加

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

        if (count == 1) {

            int yawCount = 24;   // 横24分割（15°刻み）
            int pitchCount = 8; // 縦24分割で綺麗な球状

            double yawStep = 360.0 / yawCount;         // 0° ～ 360°
            double pitchStep = 180.0 / (pitchCount - 1); // -90° ～ +90°

            for (int a = 0; a < 2; a++) { // 速度5段
                for (int yi = 0; yi < yawCount; yi++) {
                    for (int pi = 0; pi < pitchCount; pi++) {

                        double yawLocal = yi * yawStep;
                        double pitchLocal = -90.0 + pi * pitchStep;

                        double yawRad = Math.toRadians(baseYaw + yawLocal);
                        double pitchRad = Math.toRadians(-pitchLocal);

                        double x = Math.cos(pitchRad) * -Math.sin(yawRad);
                        double y = Math.sin(pitchRad);
                        double z = Math.cos(pitchRad) * Math.cos(yawRad);

                        Vec3 dir = new Vec3(x, y, z).normalize();

                        KunaiBullet bullet = new KunaiBullet(
                                Touhou_World_Entities.KUNAI_BULLET.get(),
                                mob.level()
                        );

                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(dir.scale(0.5 + 0.1 * a));
                        bullet.setColor(0x00FFFF);
                        bullet.takeDamageTouhou(false);
                        bullet.bulletType("Sakuya");
                        bullet.setOwner(mob);
                        bullet.setTemperament("Mu");
                        bullet.takeDamageTouhou(false);


                        mob.level().addFreshEntity(bullet);
                    }
                }
            }

            count = 2;
            cooldown = 50;
        }

        // ============================================================
        // count == 2 : KnifeBullet 前方半球（横11分割・速度5段）
        // ============================================================
        if (count == 2) {

            int yawCount = 11;   // 横11分割
            int pitchCount = 8; // 縦24分割で綺麗な半球

            double yawStep = 180.0 / (yawCount - 1);      // -90° ～ +90°
            double pitchStep = 180.0 / (pitchCount - 1);  // -90° ～ +90°

            for (int a = 0; a < 2; a++) {
                for (int yi = 0; yi < yawCount; yi++) {
                    for (int pi = 0; pi < pitchCount; pi++) {

                        double yawLocal = -90.0 + yi * yawStep;
                        double pitchLocal = -90.0 + pi * pitchStep;

                        double yawRad = Math.toRadians(baseYaw + yawLocal);
                        double pitchRad = Math.toRadians(-pitchLocal);

                        double x = Math.cos(pitchRad) * -Math.sin(yawRad);
                        double y = Math.sin(pitchRad);
                        double z = Math.cos(pitchRad) * Math.cos(yawRad);

                        // 前方半球だけ
                        if (z < 0) continue;

                        Vec3 dir = new Vec3(x, y, z).normalize();

                        KnifeBullet bullet = new KnifeBullet(
                                Touhou_World_Entities.KNIFE_BULLET.get(),
                                mob.level()
                        );

                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(dir.scale(0.5 + 0.1 * a));
                        bullet.setColor(0x00FFFF);
                        bullet.takeDamageTouhou(false);
                        bullet.bulletType("Sakuya");
                        bullet.setOwner(mob);
                        bullet.setTemperament("Mu");
                        bullet.takeDamageTouhou(false);


                        mob.level().addFreshEntity(bullet);
                    }
                }
            }

            count = 1; // ループ
            cooldown = 50;
        }
    }
}