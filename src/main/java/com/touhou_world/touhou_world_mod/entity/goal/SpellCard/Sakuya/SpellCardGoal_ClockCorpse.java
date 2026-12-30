package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya;

import com.touhou_world.touhou_world_mod.entity.boss.Sakuya;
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

    // ★ 球状座標キャッシュ
    private final List<Vec3> sphereOffsets = new ArrayList<>();

    // ★ ランダム方向キャッシュ
    private final List<Vec3> randomDirs = new ArrayList<>();

    private final List<Projectile> trackingBullets = new ArrayList<>();

    private int cooldown = 0;
    private int count = 1;
    private int tick = 0;
    private int fireCount = 0;

    public SpellCardGoal_ClockCorpse(Sakuya sakuya) {
        this.sakuya = sakuya;
        this.mob = sakuya;

        // ============================================================
        // ★ 球状座標を事前計算（KnifeBullet 用）
        // ============================================================
        int horizontalDiv = 24;
        int verticalDiv = 12;
        double radius = 15;

        for (int i = 0; i < horizontalDiv; i++) {
            double yaw = Math.toRadians((360.0 / horizontalDiv) * i);

            for (int j = 0; j < verticalDiv; j++) {
                double pitch = Math.toRadians(-90 + (180.0 / verticalDiv) * j);

                double ox = radius * Math.cos(pitch) * Math.cos(yaw);
                double oy = radius * Math.sin(pitch);
                double oz = radius * Math.cos(pitch) * Math.sin(yaw);

                sphereOffsets.add(new Vec3(ox, oy, oz));
            }
        }

        // ============================================================
        // ★ ランダム方向を事前計算（RiceBullet 用）
        // ============================================================
        for (int i = 0; i < 100; i++) {
            double yaw = Math.random() * 360;
            double pitch = (Math.random() * 180) - 90;

            double radYaw = Math.toRadians(yaw);
            double radPitch = Math.toRadians(pitch);

            double dx = Math.cos(radPitch) * Math.cos(radYaw);
            double dy = Math.sin(radPitch);
            double dz = Math.cos(radPitch) * Math.sin(radYaw);

            randomDirs.add(new Vec3(dx, dy, dz));
        }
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

        Level level = mob.level();

        // ============================================================
        // count1：ランダム方向 RiceBullet（事前キャッシュ使用）
        // ============================================================
        if (count == 1) {

            if (tick % 2 == 0) {

                Vec3 pos = mob.position();

                for (Vec3 dir : randomDirs) {
                    RiceBullet bullet = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            level
                    );
                    bullet.setPos(pos.x, pos.y + 1.0, pos.z);
                    bullet.shoot(dir.x, dir.y, dir.z, 0.6f, 0f);
                    level.addFreshEntity(bullet);
                }
            }

            if (tick > 40) {
                cooldown = 5;
                tick = 0;
                count = 2;
            }
        }

        // ============================================================
        // count2：球状 KnifeBullet → 敵へ収束（事前キャッシュ使用）
        // ============================================================
        if (count == 2) {

            Vec3 targetPos = target.position();

            if (fireCount < 3) {

                if (tick % 10 == 0) {

                    fireCount++;

                    // ★ 敵に移動速度低下
                    target.addEffect(new MobEffectInstance(
                            MobEffects.MOVEMENT_SLOWDOWN,
                            6,
                            4,
                            false, false, false
                    ));

                    // ★ キャッシュ済み座標を使うだけ
                    for (Vec3 offset : sphereOffsets) {

                        double ox = targetPos.x + offset.x;
                        double oy = targetPos.y + offset.y;
                        double oz = targetPos.z + offset.z;

                        Vec3 dir = targetPos.subtract(ox, oy, oz).normalize();

                        KnifeBullet bullet = new KnifeBullet(
                                Touhou_World_Entities.KNIFE_BULLET.get(),
                                level
                        );

                        bullet.setPos(ox, oy, oz);
                        bullet.setOwner(sakuya);
                        bullet.shoot(dir.x, dir.y, dir.z, 0.24f, 0f);
                        bullet.setNoGravity(true);
                        bullet.takeDamageTouhou(false);

                        trackingBullets.add(bullet);
                        level.addFreshEntity(bullet);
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

            if (fireCount >= 3 && tick > 60) {
                cooldown = 30;
                tick = 0;
                fireCount = 0;
                count = 1;
            }
        }
    }
}
