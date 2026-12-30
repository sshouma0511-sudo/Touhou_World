package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SpecialLaser;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_TheClockThatMarksThePast extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_TheClockThatMarksThePast(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isTheClockThatMarksThePastUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isTheClockThatMarksThePastUsed();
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
                double x = 10;
                double y = 0;
                double z = 10;

                Vec3 offset = new Vec3(x, y, z)
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                Vec3 origin = mob.position()
                        .add(0, 0.5, 0)
                        .add(offset);
                Vec3 rotatedDir = new Vec3(x, y, z)
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .normalize();

                double dx = rotatedDir.x;
                double dy = rotatedDir.y;
                double dz = rotatedDir.z;

                float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
                float pitch = (float) Math.toDegrees(
                        -Math.atan2(dy, Math.sqrt(dx * dx + dz * dz))
                );

                for (int i = 0; i < 4; i++) {
                    float newYaw = yaw + (90.0F * i);
                    SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                    laser.moveTo(origin.x, origin.y, origin.z, newYaw, pitch);
                    laser.setNewRotation(-90.0F, 20);
                    laser.setLiveTime(100);
                    laser.setColor(0x0000FF);
                    laser.setTemperament("Getu");
                    laser.takeDamageTouhou(!takePlayer);
                    laser.takeDamagePlayer(takePlayer);
                    laser.setOwner(mob);
                    mob.level().addFreshEntity(laser);
                }
                x = -10;
                y = 0;
                z = 10;

                offset = new Vec3(x, y, z)
                        .yRot((float) Math.toRadians(-mob.getYRot()));
                origin = mob.position()
                        .add(0, 0.5, 0)
                        .add(offset);
                rotatedDir = new Vec3(x, y, z)
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()))
                        .normalize();

                dx = rotatedDir.x;
                dy = rotatedDir.y;
                dz = rotatedDir.z;

                yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
                pitch = (float) Math.toDegrees(
                        -Math.atan2(dy, Math.sqrt(dx * dx + dz * dz))
                );

                for (int i = 0; i < 4; i++) {
                    float newYaw = yaw + (90.0F * i);
                    SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                    laser.moveTo(origin.x, origin.y, origin.z, newYaw, pitch);
                    laser.setNewRotation(90.0F, 20);
                    laser.setLiveTime(100);
                    laser.setColor(0x0000FF);
                    laser.setTemperament("Getu");
                    laser.takeDamageTouhou(!takePlayer);
                    laser.takeDamagePlayer(takePlayer);
                    laser.setOwner(mob);
                    mob.level().addFreshEntity(laser);
                }
                partCount = 2;
            }
            if (partCount == 2) {
                int n = 64;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.3));
                    bullet.setColor(0xFF0000);
                    bullet.setTemperament("Ka");
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    mob.level().addFreshEntity(bullet);
                }
                cooldown = 5;
                if (count <= 10) {
                    count++;
                }else {
                    count = 0;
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
            }
        }
    }
}