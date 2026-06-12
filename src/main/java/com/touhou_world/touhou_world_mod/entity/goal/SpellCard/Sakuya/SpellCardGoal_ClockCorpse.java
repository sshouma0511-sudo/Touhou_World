package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya;

import com.touhou_world.touhou_world_mod.entity.Sakuya;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class SpellCardGoal_ClockCorpse extends Goal {

    private final Sakuya sakuya;
    private final PathfinderMob mob;
    private final List<Projectile> trackingBullets = new ArrayList<>();


    private int cooldown = 0;
    private int count = 1;
    private int tick = 0;   // ← 必須だったので追加
    private int fireCount = 0; // count2 の発射回数


    public SpellCardGoal_ClockCorpse(Sakuya sakuya) {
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

        if (target != null) {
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

        Level level = mob.level();

        // ============================================================
        // count1：ランダム方向に 200 発 RiceBullet
        // ============================================================
        // ============================================================
// count1：ランダム200発
// ============================================================
        if (count == 1) {

            if (tick % 2 == 0) {

                Vec3 pos = mob.position();

                for (int i = 0; i < 100; i++) {

                    double yaw = Math.random() * 360;
                    double pitch = (Math.random() * 180) - 90;

                    double radYaw = Math.toRadians(yaw);
                    double radPitch = Math.toRadians(pitch);

                    double dx = Math.cos(radPitch) * Math.cos(radYaw);
                    double dy = Math.sin(radPitch);
                    double dz = Math.cos(radPitch) * Math.sin(radYaw);

                    RiceBullet bullet = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            level
                    );
                    bullet.setPos(pos.x, pos.y + 1.0, pos.z);
                    bullet.shoot(dx, dy, dz, 0.6f, 0f);
                    level.addFreshEntity(bullet);
                }
            }

            if (tick > 40) { // 約 2 秒
                cooldown = 5;
                tick = 0;
                count = 2;
            }
        }

// ============================================================
// count2：敵の周囲 15 ブロックに球状召喚 → 敵へ収束（KnifeBullet）
// ============================================================
        // ============================================================
// count2：敵の周囲 15 ブロックに球状召喚 → 敵へ収束（KnifeBullet）
// ============================================================
        if (count == 2) {

            Vec3 targetPos = target.position();

            // ★ 3回だけ発射する
            if (fireCount < 3) {

                // 10tick ごとに撃つ
                if (tick % 10 == 0) {

                    fireCount++;

                    int horizontalDiv = 24;
                    int verticalDiv = 12;

                    // ★ 敵に移動速度低下5（0.1秒）
                    target.addEffect(new MobEffectInstance(
                            MobEffects.MOVEMENT_SLOWDOWN,
                            6,
                            4,
                            false, false, false
                    ));

                    for (int i = 0; i < horizontalDiv; i++) {
                        double yaw = (360.0 / horizontalDiv) * i;

                        for (int j = 0; j < verticalDiv; j++) {
                            double pitch = -90 + (180.0 / verticalDiv) * j;

                            double radYaw = Math.toRadians(yaw);
                            double radPitch = Math.toRadians(pitch);

                            double radius = 15;

                            double ox = targetPos.x + radius * Math.cos(radPitch) * Math.cos(radYaw);
                            double oy = targetPos.y + radius * Math.sin(radPitch);
                            double oz = targetPos.z + radius * Math.cos(radPitch) * Math.sin(radYaw);

                            Vec3 dir = targetPos.subtract(ox, oy, oz).normalize();

                            KnifeBullet bullet = new KnifeBullet(
                                    Touhou_World_Entities.KNIFE_BULLET.get(),
                                    level
                            );

                            bullet.setPos(ox, oy, oz);
                            bullet.setOwner(sakuya); // ★ 自傷無効
                            bullet.shoot(dir.x, dir.y, dir.z, 0.24f, 0f);
                            bullet.setNoGravity(true);

                            trackingBullets.add(bullet);
                            level.addFreshEntity(bullet);
                        }
                    }
                }
            }

            // ★ 収束チェック
            trackingBullets.removeIf(b -> {
                if (b == null || !b.isAlive()) return true;

                double d = b.distanceTo(target);
                if (d < 1.5) {
                    b.discard();
                    return true;
                }
                return false;
            });

            // ★ 3回撃ち終わったら count2 終了
            if (fireCount >= 3 && tick > 60) {
                cooldown = 30;
                tick = 0;
                fireCount = 0; // 次回のためにリセット
                count = 1;
            }
        }
    }
}