package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_CranberryTrap extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_CranberryTrap(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isCranberryTrapUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isCranberryTrapUsed();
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
                Vec3 targetPos = new Vec3(mob.getX(), mob.getEyeY(), mob.getZ());
                //1
                double x1 = 5;
                double y1 = 5;
                double z1 = 5 - count;

                Vec3 offset1 = new Vec3(x1, y1, z1);
                Vec3 rotatedOffset1 = offset1
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos1 = new Vec3(mob.getX() + rotatedOffset1.x, mob.getEyeY() + rotatedOffset1.y, mob.getZ() + rotatedOffset1.z);
                Vec3 direction1 = targetPos.subtract(spawnPos1).normalize();

                setBullet(spawnPos1, direction1, 0xFF00FF, "Mu", 0.1);
                //2
                double x2 = -5;
                double y2 = -5;
                double z2 = -5 + count;

                Vec3 offset2 = new Vec3(x2, y2, z2);
                Vec3 rotatedOffset2 = offset2
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos2 = new Vec3(mob.getX() + rotatedOffset2.x, mob.getEyeY() + rotatedOffset2.y, mob.getZ() + rotatedOffset2.z);
                Vec3 direction2 = targetPos.subtract(spawnPos2).normalize();

                setBullet(spawnPos2, direction2, 0xFF00FF, "Mu", 0.1);

                if (count < 11) {
                    count++;
                }else {
                    count = 0;
                    partCount = 2;
                }
                cooldown = 2;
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
                Vec3 targetPos = new Vec3(mob.getX(), mob.getEyeY(), mob.getZ());
                //1
                double x1 = 5 - count;
                double y1 = 5;
                double z1 = -5;

                Vec3 offset1 = new Vec3(x1, y1, z1);
                Vec3 rotatedOffset1 = offset1
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos1 = new Vec3(mob.getX() + rotatedOffset1.x, mob.getEyeY() + rotatedOffset1.y, mob.getZ() + rotatedOffset1.z);
                Vec3 direction1 = targetPos.subtract(spawnPos1).normalize();

                setBullet(spawnPos1, direction1, 0xFF00FF, "Mu", 0.1);
                //2
                double x2 = -5 + count;
                double y2 = -5;
                double z2 = 5;

                Vec3 offset2 = new Vec3(x2, y2, z2);
                Vec3 rotatedOffset2 = offset2
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos2 = new Vec3(mob.getX() + rotatedOffset2.x, mob.getEyeY() + rotatedOffset2.y, mob.getZ() + rotatedOffset2.z);
                Vec3 direction2 = targetPos.subtract(spawnPos2).normalize();

                setBullet(spawnPos2, direction2, 0xFF00FF, "Mu", 0.1);

                if (count < 11) {
                    count++;
                }else {
                    count = 0;
                    partCount = 3;
                }
                cooldown = 2;
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (partCount == 3) {
                Vec3 targetPos = new Vec3(mob.getX(), mob.getEyeY(), mob.getZ());
                //1
                double x1 = -5;
                double y1 = 5;
                double z1 = -5 + count;

                Vec3 offset1 = new Vec3(x1, y1, z1);
                Vec3 rotatedOffset1 = offset1
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos1 = new Vec3(mob.getX() + rotatedOffset1.x, mob.getEyeY() + rotatedOffset1.y, mob.getZ() + rotatedOffset1.z);
                Vec3 direction1 = targetPos.subtract(spawnPos1).normalize();

                setBullet(spawnPos1, direction1, 0xFF00FF, "Mu", 0.1);
                //2
                double x2 = 5;
                double y2 = -5;
                double z2 = 5 - count;

                Vec3 offset2 = new Vec3(x2, y2, z2);
                Vec3 rotatedOffset2 = offset2
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos2 = new Vec3(mob.getX() + rotatedOffset2.x, mob.getEyeY() + rotatedOffset2.y, mob.getZ() + rotatedOffset2.z);
                Vec3 direction2 = targetPos.subtract(spawnPos2).normalize();

                setBullet(spawnPos2, direction2, 0xFF00FF, "Mu", 0.1);
                //3
                double x3 = 5;
                double y3 = -5;
                double z3 = -5 + count;

                Vec3 offset3 = new Vec3(x3, y3, z3);
                Vec3 rotatedOffset3 = offset3
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos3 = new Vec3(mob.getX() + rotatedOffset3.x, mob.getEyeY() + rotatedOffset3.y, mob.getZ() + rotatedOffset3.z);
                Vec3 direction3 = targetPos.subtract(spawnPos3).normalize();

                setBullet(spawnPos3, direction3, 0x0000FF, "Getu", 0.2);
                //4
                double x4 = -5;
                double y4 = 5;
                double z4 = 5 - count;

                Vec3 offset4 = new Vec3(x4, y4, z4);
                Vec3 rotatedOffset4 = offset4
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos4 = new Vec3(mob.getX() + rotatedOffset4.x, mob.getEyeY() + rotatedOffset4.y, mob.getZ() + rotatedOffset4.z);
                Vec3 direction4 = targetPos.subtract(spawnPos4).normalize();

                setBullet(spawnPos4, direction4, 0x0000FF, "Getu", 0.2);

                if (count < 11) {
                    count++;
                }else {
                    count = 0;
                    partCount = 4;
                }
                cooldown = 2;
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (partCount == 4) {
                Vec3 targetPos = new Vec3(mob.getX(), mob.getEyeY(), mob.getZ());
                //1
                double x1 = -5 + count;
                double y1 = 5;
                double z1 = 5;

                Vec3 offset1 = new Vec3(x1, y1, z1);
                Vec3 rotatedOffset1 = offset1
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos1 = new Vec3(mob.getX() + rotatedOffset1.x, mob.getEyeY() + rotatedOffset1.y, mob.getZ() + rotatedOffset1.z);
                Vec3 direction1 = targetPos.subtract(spawnPos1).normalize();

                setBullet(spawnPos1, direction1, 0xFF00FF, "Mu", 0.1);
                //2
                double x2 = 5 - count;
                double y2 = -5;
                double z2 = -5;

                Vec3 offset2 = new Vec3(x2, y2, z2);
                Vec3 rotatedOffset2 = offset2
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos2 = new Vec3(mob.getX() + rotatedOffset2.x, mob.getEyeY() + rotatedOffset2.y, mob.getZ() + rotatedOffset2.z);
                Vec3 direction2 = targetPos.subtract(spawnPos2).normalize();

                setBullet(spawnPos2, direction2, 0xFF00FF, "Mu", 0.1);
                //3
                double x3 = 5 - count;
                double y3 = -5;
                double z3 = 5;

                Vec3 offset3 = new Vec3(x3, y3, z3);
                Vec3 rotatedOffset3 = offset3
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos3 = new Vec3(mob.getX() + rotatedOffset3.x, mob.getEyeY() + rotatedOffset3.y, mob.getZ() + rotatedOffset3.z);
                Vec3 direction3 = targetPos.subtract(spawnPos3).normalize();

                setBullet(spawnPos3, direction3, 0x0000FF, "Getu", 0.2);
                //4
                double x4 = -5 + count;
                double y4 = 5;
                double z4 = -5;

                Vec3 offset4 = new Vec3(x4, y4, z4);
                Vec3 rotatedOffset4 = offset4
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 spawnPos4 = new Vec3(mob.getX() + rotatedOffset4.x, mob.getEyeY() + rotatedOffset4.y, mob.getZ() + rotatedOffset4.z);
                Vec3 direction4 = targetPos.subtract(spawnPos4).normalize();

                setBullet(spawnPos4, direction4, 0x0000FF, "Getu", 0.2);

                if (count < 11) {
                    count++;
                }else {
                    count = 0;
                    partCount = 1;
                }
                cooldown = 2;
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
        }
    }
    private void setBullet(Vec3 spawnPos, Vec3 direction, int color, String temperament, double speed) {
        AuraBullet bullet2 = new AuraBullet(
                Touhou_World_Entities.AURA_BULLET.get(),
                mob.level()
        );
        bullet2.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
        bullet2.setDeltaMovement(direction.scale(speed));
        bullet2.setColor(color);
        bullet2.setTemperament(temperament);
        bullet2.takeDamageTouhou(!takePlayer);
        bullet2.takeDamagePlayer(takePlayer);
        bullet2.setOwner(mob);
        mob.level().addFreshEntity(bullet2);
    }
}