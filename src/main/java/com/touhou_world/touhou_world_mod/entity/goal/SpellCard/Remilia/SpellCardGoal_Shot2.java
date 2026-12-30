package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Remilia;

import com.sun.jna.platform.win32.WinBase;
import com.touhou_world.touhou_world_mod.entity.IRemiliaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class SpellCardGoal_Shot2 extends Goal {
    private final Random RAND = new Random();

    private final IRemiliaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_Shot2(IRemiliaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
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
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isShot2Used();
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
                double x = 0;
                double z = 1;

                Vec3 dirB = new Vec3(x, y, z);

                // BigBullet
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                BigBullet bulletB = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        mob.level()
                );
                bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setOwner(mob);
                bulletB.setColor(0xFF0000);
                bulletB.setTemperament("Ka");
                bulletB.takeDamageTouhou(!takePlayer);
                bulletB.takeDamagePlayer(takePlayer);
                mob.level().addFreshEntity(bulletB);

                // NormalBullet
                for (int i = 0; i < 8; i++) {
                    double xn = x + RAND.nextDouble(1) - 0.5D;
                    double yn = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirN = new Vec3(xn, yn, z);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    NormalBullet bulletN = new NormalBullet(
                            Touhou_World_Entities.NORMAL_BULLET.get(),
                            mob.level()
                    );
                    bulletN.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.6));
                    bulletN.setOwner(mob);
                    bulletN.setColor(0xFF0000);
                    bulletN.setTemperament("Ka");
                    bulletN.takeDamageTouhou(!takePlayer);
                    bulletN.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bulletN);
                }

                // AuraBullet
                for (int i = 0; i < 10; i++) {
                    double xa = x + RAND.nextDouble(1) - 0.5D;
                    double ya = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirA = new Vec3(xa, ya, z);
                    Vec3 rotatedDirA = dirA
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    AuraBullet bulletA = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    bulletA.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletA.setDeltaMovement(rotatedDirA.scale(0.8));
                    bulletA.setOwner(mob);
                    bulletA.setColor(0xFF0000);
                    bulletA.setTemperament("Ka");
                    bulletA.takeDamageTouhou(!takePlayer);
                    bulletA.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bulletA);
                }

                if (count >= 4) {
                    partCount = 2;
                    count = 0;
                    cooldown = 20;
                }else {
                    count ++;
                    cooldown = 5;
                }
                return;
            }
            if (partCount == 2) {
                double y = 0;
                double x = Math.cos(Math.PI/8*count);
                double z = Math.sin(Math.PI/8*count);

                Vec3 dirB = new Vec3(x, y, z);

                // BigBullet
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                BigBullet bulletB = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        mob.level()
                );
                bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setOwner(mob);
                bulletB.setColor(0xFF0000);
                bulletB.setTemperament("Ka");
                bulletB.takeDamageTouhou(!takePlayer);
                bulletB.takeDamagePlayer(takePlayer);
                mob.level().addFreshEntity(bulletB);

                // NormalBullet
                for (int i = 0; i < 8; i++) {
                    double xn = x + RAND.nextDouble(1) - 0.5D;
                    double yn = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirN = new Vec3(xn, yn, z);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    NormalBullet bulletN = new NormalBullet(
                            Touhou_World_Entities.NORMAL_BULLET.get(),
                            mob.level()
                    );
                    bulletN.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.6));
                    bulletN.setOwner(mob);
                    bulletN.setColor(0xFF0000);
                    bulletN.setTemperament("Ka");
                    bulletN.takeDamageTouhou(!takePlayer);
                    bulletN.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bulletN);
                }

                // AuraBullet
                for (int i = 0; i < 10; i++) {
                    double xa = x + RAND.nextDouble(1) - 0.5D;
                    double ya = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirA = new Vec3(xa, ya, z);
                    Vec3 rotatedDirA = dirA
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    AuraBullet bulletA = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    bulletA.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletA.setDeltaMovement(rotatedDirA.scale(0.8));
                    bulletA.setOwner(mob);
                    bulletA.setColor(0xFF0000);
                    bulletA.setTemperament("Ka");
                    bulletA.takeDamageTouhou(!takePlayer);
                    bulletA.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bulletA);
                }

                if (count >= 9) {
                    partCount = 3;
                    count = 0;
                    cooldown = 20;
                }else {
                    count ++;
                    cooldown = 2;
                }
                return;
            }
            if (partCount == 3) {
                double y = 0;
                double x = Math.cos(Math.PI/9*count)*-1;
                double z = Math.sin(Math.PI/9*count);

                Vec3 dirB = new Vec3(x, y, z);

                // BigBullet
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                BigBullet bulletB = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        mob.level()
                );
                bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setOwner(mob);
                bulletB.setColor(0xFF0000);
                bulletB.setTemperament("Ka");
                bulletB.takeDamageTouhou(!takePlayer);
                bulletB.takeDamagePlayer(takePlayer);
                mob.level().addFreshEntity(bulletB);

                // NormalBullet
                for (int i = 0; i < 8; i++) {
                    double xn = x + RAND.nextDouble(1) - 0.5D;
                    double yn = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirN = new Vec3(xn, yn, z);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    NormalBullet bulletN = new NormalBullet(
                            Touhou_World_Entities.NORMAL_BULLET.get(),
                            mob.level()
                    );
                    bulletN.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.6));
                    bulletN.setOwner(mob);
                    bulletN.setColor(0xFF0000);
                    bulletN.setTemperament("Ka");
                    bulletN.takeDamageTouhou(!takePlayer);
                    bulletN.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bulletN);
                }

                // AuraBullet
                for (int i = 0; i < 10; i++) {
                    double xa = x + RAND.nextDouble(1) - 0.5D;
                    double ya = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirA = new Vec3(xa, ya, z);
                    Vec3 rotatedDirA = dirA
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    AuraBullet bulletA = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    bulletA.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletA.setDeltaMovement(rotatedDirA.scale(0.8));
                    bulletA.setOwner(mob);
                    bulletA.setColor(0xFF0000);
                    bulletA.setTemperament("Ka");
                    bulletA.takeDamageTouhou(!takePlayer);
                    bulletA.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bulletA);
                }

                if (count >= 9) {
                    partCount = 4;
                    count = 0;
                    cooldown = 20;
                }else {
                    count ++;
                    cooldown = 2;
                }
                return;
            }
            if (partCount == 4) {
                double y = 0;
                double x = 0;
                double z = 1;

                Vec3 dirB = new Vec3(x, y, z);

                // BigBullet
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                BigBullet bulletB = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        mob.level()
                );
                bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setOwner(mob);
                bulletB.setColor(0xFF0000);
                bulletB.setTemperament("Ka");
                bulletB.takeDamageTouhou(!takePlayer);
                bulletB.takeDamagePlayer(takePlayer);
                mob.level().addFreshEntity(bulletB);

                // NormalBullet
                for (int i = 0; i < 8; i++) {
                    double xn = x + RAND.nextDouble(1) - 0.5D;
                    double yn = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirN = new Vec3(xn, yn, z);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    NormalBullet bulletN = new NormalBullet(
                            Touhou_World_Entities.NORMAL_BULLET.get(),
                            mob.level()
                    );
                    bulletN.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.6));
                    bulletN.setOwner(mob);
                    bulletN.setColor(0xFF0000);
                    bulletN.setTemperament("Ka");
                    bulletN.takeDamageTouhou(!takePlayer);
                    bulletN.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bulletN);
                }

                // AuraBullet
                for (int i = 0; i < 10; i++) {
                    double xa = x + RAND.nextDouble(1) - 0.5D;
                    double ya = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirA = new Vec3(xa, ya, z);
                    Vec3 rotatedDirA = dirA
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    AuraBullet bulletA = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    bulletA.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletA.setDeltaMovement(rotatedDirA.scale(0.8));
                    bulletA.setOwner(mob);
                    bulletA.setColor(0xFF0000);
                    bulletA.setTemperament("Ka");
                    bulletA.takeDamageTouhou(!takePlayer);
                    bulletA.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bulletA);
                }

                if (count >= 4) {
                    partCount = 1;
                    count = 0;
                    cooldown = 20;
                }else {
                    count ++;
                    cooldown = 5;
                }
                return;
            }
        }
    }
}