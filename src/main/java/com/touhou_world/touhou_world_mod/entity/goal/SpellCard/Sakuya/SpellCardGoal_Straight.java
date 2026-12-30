package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.boss.Sakuya;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.KunaiBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Straight extends Goal {

    private final Sakuya sakuya;
    private final PathfinderMob mob;

    private int cooldown = 0;
    private int count = 1;

    public SpellCardGoal_Straight(Sakuya sakuya) {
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

        // ============================
        // count == 1 : 半球弾幕
        // ============================
        if (count == 1) {

            int yawCount = 17;
            int pitchCount = 17;

            double yawStep = 180.0 / (yawCount - 1);
            double pitchStep = 180.0 / (pitchCount - 1);

            double baseYaw = mob.getYRot();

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


            count = 2;
            cooldown = 30;
            return;
        }

        // ============================
        // count == 2 : Kunai 弾幕
        // ============================
        if (count == 2) {

            for (int dirIndex = 0; dirIndex < 11; dirIndex++) {

                double baseAngle = dirIndex * 18.0;
                double[] offsets = {-1.5, -0.75, 0, 0.75, 1.5};

                for (double off : offsets) {

                    double angle = Math.toRadians(baseAngle + off);

                    double x = Math.cos(angle);
                    double z = Math.sin(angle);

                    Vec3 dir = new Vec3(x, 0, z).normalize().scale(0.6);

                    KunaiBullet bullet = new KunaiBullet(
                            Touhou_World_Entities.KUNAI_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(dir);
                    bullet.setColor(0x00FFFF);
                    bullet.takeDamageTouhou(false);
                    bullet.bulletType("Sakuya");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Mu");
                    bullet.takeDamageTouhou(false);


                    mob.level().addFreshEntity(bullet);
                }
            }

            cooldown = 20;
            count = 1;
            return;
        }
    }

    // ============================
    // SmallBullet を球状にばら撒く共通処理
    // ============================
    private void shootSmallSphere(int color, String temperament) {

        int n = 32;
        double goldenAngle = Math.PI * (3 - Math.sqrt(5));

        for (int i = 0; i < n; i++) {

            double y = 1 - (i / (double)(n - 1)) * 2;
            double radius = Math.sqrt(1 - y * y);
            double theta = goldenAngle * i;

            double x = Math.cos(theta) * radius;
            double z = Math.sin(theta) * radius;

            Vec3 dir = new Vec3(x, y, z);

            Vec3 rotatedDir = dir
                    .yRot((float)Math.toRadians(-mob.getYRot()))
                    .xRot((float)Math.toRadians(-mob.getXRot()));

            KnifeBullet bullet = new KnifeBullet(
                    Touhou_World_Entities.KNIFE_BULLET.get(),
                    mob.level()
            );

            bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
            bullet.setDeltaMovement(rotatedDir.scale(0.5));
            bullet.setColor(color);
            bullet.takeDamageTouhou(false);
            bullet.bulletType("Sakuya");
            bullet.setOwner(mob);
            bullet.setTemperament(temperament);
            bullet.takeDamageTouhou(false);


            mob.level().addFreshEntity(bullet);
        }

        count++;
        cooldown = 1;
    }
}
