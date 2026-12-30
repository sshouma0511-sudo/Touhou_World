package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya;

import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.boss.Sakuya;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.KunaiBullet;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class SpellCardGoal_ManipulatingDoll extends Goal {

    private final Sakuya sakuya;
    private final PathfinderMob mob;

    private final List<KnifeBullet> knifeList = new ArrayList<>();
    private final List<KunaiBullet> kunaiList = new ArrayList<>();

    private final List<KnifeBullet> sphereKnives = new ArrayList<>();
    private final List<KunaiBullet> sphereKunais = new ArrayList<>();

    private int phase = 0;
    private int cooldown = 0;
    private int waitTimer = 0;

    private int spawnIndex = 0;
    private int sphereIndex = 0;

    private static final int INITIAL_BULLETS_PER_TICK = 192;
    private static final int SPHERE_BULLETS_PER_TICK = 192;

    private static final int INITIAL_TOTAL = 8 * 6 * 4 * 4;

    public SpellCardGoal_ManipulatingDoll(Sakuya sakuya) {
        this.sakuya = sakuya;
        this.mob = sakuya;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public void start() {
        phase = 0;
        cooldown = 0;
        waitTimer = 0;
        spawnIndex = 0;
        sphereIndex = 0;

        knifeList.clear();
        kunaiList.clear();
        sphereKnives.clear();
        sphereKunais.clear();
    }

    @Override
    public void tick() {

        LivingEntity target = mob.getTarget();
        if (target == null || !target.isAlive()) return;

        mob.getLookControl().setLookAt(target, 30, 30);

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        Level level = mob.level();

        if (level.isClientSide) return;

        // Phase 0: 初期弾幕を分割生成
        if (phase == 0) {

            spawnInitialBullets(level, target);

            if (spawnIndex >= INITIAL_TOTAL) {
                spawnIndex = 0;
                phase = 1;
                cooldown = 10;
                waitTimer = 0;
            }

            return;
        }

        // Phase 1: 近距離判定
        if (phase == 1) {

            waitTimer++;

            List<KnifeBullet> nearKnife = new ArrayList<>();
            List<KunaiBullet> nearKunai = new ArrayList<>();

            Vec3 targetPos = target.position();

            for (KnifeBullet knife : knifeList) {
                if (knife != null && knife.isAlive()
                        && knife.position().distanceToSqr(targetPos) < 36.0) {
                    nearKnife.add(knife);
                }
            }

            for (KunaiBullet kunai : kunaiList) {
                if (kunai != null && kunai.isAlive()
                        && kunai.position().distanceToSqr(targetPos) < 36.0) {
                    nearKunai.add(kunai);
                }
            }

            if (!nearKnife.isEmpty() || !nearKunai.isEmpty()) {

                sphereKnives.clear();
                sphereKunais.clear();

                sphereKnives.addAll(nearKnife);
                sphereKunais.addAll(nearKunai);

                knifeList.removeAll(nearKnife);
                kunaiList.removeAll(nearKunai);

                sphereIndex = 0;
                phase = 2;
                return;
            }

            if (waitTimer >= 60) {

                sphereKnives.clear();
                sphereKunais.clear();

                sphereKnives.addAll(knifeList);
                sphereKunais.addAll(kunaiList);

                knifeList.clear();
                kunaiList.clear();

                sphereIndex = 0;
                phase = 2;
                return;
            }
        }

        // Phase 2: 球状弾幕を分割生成
        if (phase == 2) {

            spawnSphereBullets(level);

            int total =
                    (sphereKnives.size() + sphereKunais.size()) * 6;

            if (sphereIndex >= total) {

                sphereKnives.clear();
                sphereKunais.clear();

                sphereIndex = 0;
                phase = 0;
                cooldown = 20;
                waitTimer = 0;
            }
        }
    }

    // ============================================================
    // 初期弾幕生成
    // ============================================================

    private void spawnInitialBullets(Level level, LivingEntity target) {

        Vec3 basePos = sakuya.position();
        Vec3 look = sakuya.getLookAngle();

        int end = Math.min(
                spawnIndex + INITIAL_BULLETS_PER_TICK,
                INITIAL_TOTAL
        );

        for (; spawnIndex < end; spawnIndex++) {

            int index = spawnIndex;

            int col = index % 4;
            index /= 4;

            int row = index % 4;
            index /= 4;

            int repeat = index % 6;
            index /= 6;

            int direction = index;

            float yawOffsetBase = direction * 45f;

            double forwardOffset = repeat * 0.4;

            Vec3 pos = basePos.add(look.scale(forwardOffset));

            Vec3 dir = target.position().subtract(pos).normalize();

            float yawOffset =
                    yawOffsetBase + (row - 1.5f) * 6.0f;

            float pitchOffset =
                    (col - 1.5f) * 4.0f;

            float yaw = (float) Math.toDegrees(
                    Math.atan2(dir.z, dir.x)
            ) + yawOffset;

            float pitch = (float) Math.toDegrees(
                    Math.asin(dir.y)
            ) + pitchOffset;

            double radYaw = Math.toRadians(yaw);
            double radPitch = Math.toRadians(pitch);

            double dx = Math.cos(radPitch) * Math.cos(radYaw);
            double dy = Math.sin(radPitch);
            double dz = Math.cos(radPitch) * Math.sin(radYaw);

            spawnKnife(level, pos.add(0, 1, 0), dx, dy, dz, 0.8f, true);
            spawnKunai(level, pos.add(0, 1, 0), dx, dy, dz, 0.8f, true);
        }
    }

    // ============================================================
    // 球状弾幕生成
    // ============================================================

    private void spawnSphereBullets(Level level) {

        int knifeCount = sphereKnives.size();
        int kunaiCount = sphereKunais.size();

        int total = (knifeCount + kunaiCount) * 6;

        int end = Math.min(
                sphereIndex + SPHERE_BULLETS_PER_TICK,
                total
        );

        for (; sphereIndex < end; sphereIndex++) {

            int bulletIndex = sphereIndex / 6;

            boolean isKnife = bulletIndex < knifeCount;

            Vec3 pos;

            if (isKnife) {
                KnifeBullet bullet = sphereKnives.get(bulletIndex);
                if (bullet == null || !bullet.isAlive()) continue;
                pos = bullet.position();
            } else {
                int index = bulletIndex - knifeCount;

                KunaiBullet bullet = sphereKunais.get(index);
                if (bullet == null || !bullet.isAlive()) continue;
                pos = bullet.position();
            }

            float yaw = mob.getRandom().nextFloat() * 360f;
            float pitch = mob.getRandom().nextFloat() * 180f - 90f;

            double radYaw = Math.toRadians(yaw);
            double radPitch = Math.toRadians(pitch);

            double dx = Math.cos(radPitch) * Math.cos(radYaw);
            double dy = Math.sin(radPitch);
            double dz = Math.cos(radPitch) * Math.sin(radYaw);

            if (isKnife) {
                spawnKnife(level, pos, dx, dy, dz, 1.0f, false);
            } else {
                spawnKunai(level, pos, dx, dy, dz, 1.0f, false);
            }
        }
    }

    // ============================================================
    // ナイフ生成
    // ============================================================

    private void spawnKnife(
            Level level,
            Vec3 pos,
            double dx,
            double dy,
            double dz,
            float speed,
            boolean register
    ) {

        KnifeBullet knife = new KnifeBullet(
                Touhou_World_Entities.KNIFE_BULLET.get(),
                level
        );

        knife.setPos(pos.x, pos.y, pos.z);
        knife.shoot(dx, dy, dz, speed, 0f);

        knife.takeDamageTouhou(false);
        knife.bulletType("Sakuya");
        knife.setOwner(mob);
        knife.setTemperament("Mu");

        level.addFreshEntity(knife);

        if (register) {
            knifeList.add(knife);
        }
    }

    // ============================================================
    // クナイ生成
    // ============================================================

    private void spawnKunai(
            Level level,
            Vec3 pos,
            double dx,
            double dy,
            double dz,
            float speed,
            boolean register
    ) {

        KunaiBullet kunai = new KunaiBullet(
                Touhou_World_Entities.KUNAI_BULLET.get(),
                level
        );

        kunai.setPos(pos.x, pos.y, pos.z);
        kunai.shoot(dx, dy, dz, speed, 0f);

        kunai.takeDamageTouhou(false);
        kunai.bulletType("Sakuya");
        kunai.setOwner(mob);
        kunai.setTemperament("Mu");

        level.addFreshEntity(kunai);

        if (register) {
            kunaiList.add(kunai);
        }
    }
}