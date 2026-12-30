package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Rumia;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalLaser;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Shot2 extends Goal {
    private final IRumiaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 1;
    private int partCount = 1;

    public SpellCardGoal_Shot2(IRumiaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isShot2Used();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D  && user.isShot2Used();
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
            float baseYaw = mob.getYRot();
            float pitch = mob.getXRot();

            if (count == 1) {
                double y = 1;

                double x = Math.cos(Math.PI / 36);
                double z = Math.sin(Math.PI / 36);
                double x2 = Math.cos(-Math.PI / 36);
                double z2 = Math.sin(-Math.PI / 36);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                for (int i = 0; i < 8; i++) {
                    AuraBullet bullet = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    AuraBullet bullet2 = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.1+0.05*i));
                    bullet.setColor(0x00FF00);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Moku");
                    mob.level().addFreshEntity(bullet);
                    bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.1+0.05*i));
                    bullet2.setColor(0x00FF00);
                    bullet2.takeDamageTouhou(!takePlayer);
                    bullet2.takeDamagePlayer(takePlayer);
                    bullet2.bulletType("Rumia");
                    bullet2.setOwner(mob);
                    bullet2.setTemperament("Moku");
                    mob.level().addFreshEntity(bullet2);
                }
            }
            if (count >= 1 && count <= 6) {
                NormalLaser laser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), mob.level());
                laser.setOwner(mob);
                laser.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), baseYaw, pitch);
                laser.focusLaser(20);
                laser.setColor(0x00FFFF);
                laser.takeDamageTouhou(false);
                mob.level().addFreshEntity(laser);
                count ++;
                cooldown = 1;
                return;
            }
            if (count == 7) {
                count ++;
                cooldown = 10;
                return;
            }
            if (count == 8) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double)(n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float)Math.toRadians(-mob.getYRot()))
                            .xRot((float)Math.toRadians(-mob.getXRot()));

                    RiceBullet bullet = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(0x00FFFF);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Moku");
                    mob.level().addFreshEntity(bullet);
                }
                count++;
                cooldown = 5;
                return;
            }
            if (count == 9) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double)(n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float)Math.toRadians(-mob.getYRot()))
                            .xRot((float)Math.toRadians(-mob.getXRot()));

                    SmallBullet bullet = new SmallBullet(
                            Touhou_World_Entities.SMALL_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(1.0));
                    bullet.setColor(0x00FFFF);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Moku");
                    mob.level().addFreshEntity(bullet);
                }
                count++;
                cooldown = 5;
                return;
            }
            if (count == 10) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double)(n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float)Math.toRadians(-mob.getYRot()))
                            .xRot((float)Math.toRadians(-mob.getXRot()));

                    RiceBullet bullet = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(0x00FFFF);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Moku");
                    mob.level().addFreshEntity(bullet);
                }
                count = 1;
                cooldown = 20;
            }
        }
    }
}
