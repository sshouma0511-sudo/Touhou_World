package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalLaser;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SpecialLaser;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Levatein extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 1;
    private int partCount = 1;

    public SpellCardGoal_Levatein(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isLevateinUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isLevateinUsed();
    }

    @Override
    public void tick() {
        LivingEntity target = mob.getTarget();
        if (target != null && target.isAlive()) {
            mob.getLookControl().setLookAt(target, 30, 30);
            // ② 距離が遠いなら近寄る
            double dist = mob.distanceTo(target);
            if (dist > 32.0D) { // 好きな距離に調整
                mob.getNavigation().moveTo(target, 1.2D); // ← 近寄る
            }
        }
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (target != null && target.isAlive()) {
            if (partCount == 1) {
                double y = 0;
                double x = Math.cos(Math.PI / 20 * (count + 20));
                double z = Math.sin(Math.PI / 20 * (count + 20));

                Vec3 dir = new Vec3(x, y, z);
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .normalize();
                Vec3 origin = new Vec3(mob.getX(), mob.getY() + 0.5, mob.getZ());

                for (int m = 1; m <= 5; m++) {
                    Vec3 moveDir = rotatedDir
                            .yRot((float) Math.toRadians(-90));
                    Vec3 spawnPos = origin.add(rotatedDir.scale(2 * m));
                    RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), mob.level());

                    bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(moveDir.scale(0.3));
                    bullet.setColor(0xFF0000);
                    bullet.setTemperament("Ka");
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);

                    mob.level().addFreshEntity(bullet);
                }

                double dx = rotatedDir.x;
                double dy = rotatedDir.y;
                double dz = rotatedDir.z;

                float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
                float pitch = (float) Math.toDegrees(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

                SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                laser.moveTo(origin.x, origin.y, origin.z, yaw, pitch);
                laser.setLiveTime(5);
                laser.setLength(20F);
                laser.setColor(0xFF0000);
                laser.setTemperament("Ka");
                laser.takeDamageTouhou(!takePlayer);
                laser.takeDamagePlayer(takePlayer);
                laser.setOwner(mob);
                mob.level().addFreshEntity(laser);
                if (count < 30) {
                    count++;
                } else {
                    count = 0;
                    cooldown = 20;
                    partCount = 2;
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                return;
            }
            if (partCount == 2) {
                double y = 0;
                double x = Math.cos(Math.PI / 2);
                double z = Math.sin(Math.PI / 2);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .normalize();
                Vec3 origin = new Vec3(mob.getX(), mob.getY() + 0.5, mob.getZ());
                if (count >= 19) {
                    for (int m = 1; m <= 5; m++) {
                        Vec3 moveDir = rotatedDir
                                .yRot((float) Math.toRadians(90));
                        Vec3 spawnPos = origin.add(rotatedDir.scale(2 * m));
                        RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), mob.level());

                        bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(moveDir.scale(0.3));
                        bullet.setColor(0xFF0000);
                        bullet.setTemperament("Ka");
                        bullet.takeDamageTouhou(!takePlayer);
                        bullet.takeDamagePlayer(takePlayer);
                        bullet.setOwner(mob);

                        mob.level().addFreshEntity(bullet);
                    }
                }

                double dx = rotatedDir.x;
                double dy = rotatedDir.y;
                double dz = rotatedDir.z;

                float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
                float pitch = (float) Math.toDegrees(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

                SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                laser.moveTo(origin.x, origin.y, origin.z, yaw, pitch);
                laser.setLiveTime(5);
                laser.setLength(20F);
                laser.setColor(0xFF0000);
                laser.setTemperament("Ka");
                laser.takeDamageTouhou(!takePlayer);
                laser.takeDamagePlayer(takePlayer);
                laser.setOwner(mob);
                mob.level().addFreshEntity(laser);
                if (count < 40) {
                    count++;
                } else {
                    count = 0;
                    cooldown = 10;
                    partCount = 3;
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                return;
            }
            if (partCount == 3) {
                double y = 0;
                double x = Math.cos(Math.PI / 2);
                double z = Math.sin(Math.PI / 2);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .normalize();
                Vec3 origin = new Vec3(mob.getX(), mob.getY() + 0.5, mob.getZ());
                if (count >= 19) {
                    for (int m = 1; m <= 5; m++) {
                        Vec3 moveDir = rotatedDir
                                .yRot((float) Math.toRadians(-90));
                        Vec3 spawnPos = origin.add(rotatedDir.scale(2 * m));
                        RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), mob.level());

                        bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(moveDir.scale(0.3));
                        bullet.setColor(0xFF0000);
                        bullet.setTemperament("Ka");
                        bullet.takeDamageTouhou(!takePlayer);
                        bullet.takeDamagePlayer(takePlayer);
                        bullet.setOwner(mob);

                        mob.level().addFreshEntity(bullet);
                    }
                }

                double dx = rotatedDir.x;
                double dy = rotatedDir.y;
                double dz = rotatedDir.z;

                float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
                float pitch = (float) Math.toDegrees(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

                SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                laser.moveTo(origin.x, origin.y, origin.z, yaw, pitch);
                laser.setLiveTime(5);
                laser.setLength(20F);
                laser.setColor(0xFF0000);
                laser.setTemperament("Ka");
                laser.takeDamageTouhou(!takePlayer);
                laser.takeDamagePlayer(takePlayer);
                laser.setOwner(mob);
                mob.level().addFreshEntity(laser);
                if (count < 40) {
                    count++;
                } else {
                    count = 0;
                    cooldown = 5;
                    partCount = 4;
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                return;
            }
            if (partCount == 4) {
                double y = 0;
                double x = Math.cos(Math.PI / 20 * (-count));
                double z = Math.sin(Math.PI / 20 * (-count));

                Vec3 dir = new Vec3(x, y, z);
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .normalize();
                Vec3 origin = new Vec3(mob.getX(), mob.getY() + 0.5, mob.getZ());

                for (int m = 1; m <= 5; m++) {
                    Vec3 moveDir = rotatedDir
                            .yRot((float) Math.toRadians(90));
                    Vec3 spawnPos = origin.add(rotatedDir.scale(2 * m));
                    RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), mob.level());

                    bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(moveDir.scale(0.3));
                    bullet.setColor(0xFF0000);
                    bullet.setTemperament("Ka");
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);

                    mob.level().addFreshEntity(bullet);
                }

                double dx = rotatedDir.x;
                double dy = rotatedDir.y;
                double dz = rotatedDir.z;

                float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
                float pitch = (float) Math.toDegrees(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

                SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                laser.moveTo(origin.x, origin.y, origin.z, yaw, pitch);
                laser.setLiveTime(5);
                laser.setLength(20F);
                laser.setColor(0xFF0000);
                laser.setTemperament("Ka");
                laser.takeDamageTouhou(!takePlayer);
                laser.takeDamagePlayer(takePlayer);
                laser.setOwner(mob);
                mob.level().addFreshEntity(laser);
                if (count < 30) {
                    count++;
                } else {
                    count = 0;
                    cooldown = 20;
                    partCount = 1;
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                return;
            }
        }
    }
}
