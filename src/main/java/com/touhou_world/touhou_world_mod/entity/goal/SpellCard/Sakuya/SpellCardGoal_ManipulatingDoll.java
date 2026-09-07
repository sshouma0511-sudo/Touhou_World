package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.boss.Sakuya;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.KunaiBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public class SpellCardGoal_ManipulatingDoll extends Goal {

    private final Sakuya sakuya;
    private final PathfinderMob mob;

    private final List<KnifeBullet> knifeList = new ArrayList<>();
    private final List<KunaiBullet> kunaiList = new ArrayList<>();

    private int phase = 0;
    private int cooldown = 0;
    private int waitTimer = 0;

    public SpellCardGoal_ManipulatingDoll(Sakuya sakuya) {
        this.sakuya = sakuya;
        this.mob = sakuya;
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && tgt.isAlive();
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && tgt.isAlive();
    }

    @Override
    public void start() {
        phase = 0;
        cooldown = 0;
        waitTimer = 0;
        knifeList.clear();
        kunaiList.clear();
    }

    @Override
    public void tick() {

        LivingEntity target = mob.getTarget();
        if (target != null) {
            mob.getLookControl().setLookAt(target, 30, 30);
        }

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        Level level = mob.level();

        // ============================================================
        // Phase 0 → 9方向へナイフ＋クナイを同時に撃つ
        // ============================================================
        if (phase == 0) {

            LivingEntity tgt = mob.getTarget();
            if (tgt == null) return;

            Vec3 basePos = sakuya.position();

            float[] angles = {
                    0f, 45f, 90f, 135f, 180f, 225f, 270f, 315f
            };

            for (float yawOffsetBase : angles) {

                for (int repeat = 0; repeat < 6; repeat++) {

                    double forwardOffset = repeat * 0.4;
                    Vec3 pos = basePos.add(sakuya.getLookAngle().scale(forwardOffset));

                    for (int row = 0; row < 4; row++) {
                        for (int col = 0; col < 4; col++) {

                            Vec3 dir = tgt.position().subtract(pos).normalize();

                            float yawOffset = yawOffsetBase + (row - 1.5f) * 6.0f;
                            float pitchOffset = (col - 1.5f) * 4.0f;

                            float yaw = (float)Math.toDegrees(Math.atan2(dir.z, dir.x)) + yawOffset;
                            float pitch = (float)Math.toDegrees(Math.asin(dir.y)) + pitchOffset;

                            double radYaw = Math.toRadians(yaw);
                            double radPitch = Math.toRadians(pitch);

                            double dx = Math.cos(radPitch) * Math.cos(radYaw);
                            double dy = Math.sin(radPitch);
                            double dz = Math.cos(radPitch) * Math.sin(radYaw);

                            // --- ナイフ ---
                            KnifeBullet knife = new KnifeBullet(
                                    Touhou_World_Entities.KNIFE_BULLET.get(),
                                    level
                            );
                            knife.setPos(pos.x, pos.y + 1.0, pos.z);
                            knife.shoot(dx, dy, dz, 0.8f, 0f);

                            knife.takeDamageTouhou(false);
                            knife.bulletType("Sakuya");
                            knife.setOwner(mob);
                            knife.setTemperament("Mu");

                            level.addFreshEntity(knife);
                            knifeList.add(knife);

                            // --- クナイ ---
                            KunaiBullet kunai = new KunaiBullet(
                                    Touhou_World_Entities.KUNAI_BULLET.get(),
                                    level
                            );
                            kunai.setPos(pos.x, pos.y + 1.0, pos.z);
                            kunai.shoot(dx, dy, dz, 0.8f, 0f);

                            kunai.takeDamageTouhou(false);
                            kunai.bulletType("Sakuya");
                            kunai.setOwner(mob);
                            kunai.setTemperament("Mu");

                            level.addFreshEntity(kunai);
                            kunaiList.add(kunai);
                        }
                    }
                }
            }

            phase = 1;
            cooldown = 10;
            return;
        }

        // ============================================================
        // Phase 1 → 近づいた弾だけ球状展開
        // ============================================================
        if (phase == 1) {

            LivingEntity tgt = mob.getTarget();
            if (tgt == null) return;

            waitTimer++;

            List<KnifeBullet> nearKnife = new ArrayList<>();
            List<KunaiBullet> nearKunai = new ArrayList<>();

            // --- ナイフ判定 ---
            for (KnifeBullet k : knifeList) {
                if (k != null && k.isAlive()) {
                    double dist = k.position().distanceTo(tgt.position());
                    if (dist < 6.0) {
                        nearKnife.add(k);
                    }
                }
            }

            // --- クナイ判定 ---
            for (KunaiBullet k : kunaiList) {
                if (k != null && k.isAlive()) {
                    double dist = k.position().distanceTo(tgt.position());
                    if (dist < 6.0) {
                        nearKunai.add(k);
                    }
                }
            }

            // ★ 近づいた弾だけ球状展開
            if (!nearKnife.isEmpty() || !nearKunai.isEmpty()) {

                performSphereShot(level, nearKnife, nearKunai);

                knifeList.removeAll(nearKnife);
                kunaiList.removeAll(nearKunai);

                phase = 0;
                cooldown = 20;
                waitTimer = 0;
                return;
            }

            // ★ 3秒経過 → 全部強制球状展開
            if (waitTimer >= 60) {

                performSphereShot(level, knifeList, kunaiList);

                knifeList.clear();
                kunaiList.clear();

                phase = 0;
                cooldown = 20;
                waitTimer = 0;
                return;
            }
        }
    }

    // ============================================================
    // 球状射出処理（密度2倍＋東方キャラ無敵）
    // ============================================================
    private void performSphereShot(Level level,
                                   List<KnifeBullet> knifeGroup,
                                   List<KunaiBullet> kunaiGroup) {

        for (int burst = 0; burst < 3; burst++) {

            // --- ナイフ ---
            for (KnifeBullet p : knifeGroup) {

                if (p == null || !p.isAlive()) continue;

                Vec3 pos = p.position();

                for (int i = 0; i < 2; i++) {

                    float yaw = mob.getRandom().nextFloat() * 360f;
                    float pitch = (mob.getRandom().nextFloat() * 180f) - 90f;

                    double radYaw = Math.toRadians(yaw);
                    double radPitch = Math.toRadians(pitch);

                    double dx = Math.cos(radPitch) * Math.cos(radYaw);
                    double dy = Math.sin(radPitch);
                    double dz = Math.cos(radPitch) * Math.sin(radYaw);

                    KnifeBullet knifeCopy = new KnifeBullet(
                            Touhou_World_Entities.KNIFE_BULLET.get(),
                            level
                    );

                    knifeCopy.setPos(pos.x, pos.y, pos.z);
                    knifeCopy.shoot(dx, dy, dz, 1.0f, 0f);

                    knifeCopy.takeDamageTouhou(false);
                    knifeCopy.bulletType("Sakuya");
                    knifeCopy.setOwner(mob);
                    knifeCopy.setTemperament("Mu");

                    level.addFreshEntity(knifeCopy);
                }
            }

            // --- クナイ ---
            for (KunaiBullet p : kunaiGroup) {

                if (p == null || !p.isAlive()) continue;

                Vec3 pos = p.position();

                for (int i = 0; i < 2; i++) {

                    float yaw = mob.getRandom().nextFloat() * 360f;
                    float pitch = (mob.getRandom().nextFloat() * 180f) - 90f;

                    double radYaw = Math.toRadians(yaw);
                    double radPitch = Math.toRadians(pitch);

                    double dx = Math.cos(radPitch) * Math.cos(radYaw);
                    double dy = Math.sin(radPitch);
                    double dz = Math.cos(radPitch) * Math.sin(radYaw);

                    KunaiBullet kunaiCopy = new KunaiBullet(
                            Touhou_World_Entities.KUNAI_BULLET.get(),
                            level
                    );

                    kunaiCopy.setPos(pos.x, pos.y, pos.z);
                    kunaiCopy.shoot(dx, dy, dz, 1.0f, 0f);

                    kunaiCopy.takeDamageTouhou(false);
                    kunaiCopy.bulletType("Sakuya");
                    kunaiCopy.setOwner(mob);
                    kunaiCopy.setTemperament("Mu");

                    level.addFreshEntity(kunaiCopy);
                }
            }

            try {
                Thread.sleep(80);
            } catch (InterruptedException ignored) {}
        }
    }
}
