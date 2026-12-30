package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Remilia;

import com.touhou_world.touhou_world_mod.entity.IRemiliaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Shot1 extends Goal {
    private final IRemiliaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_Shot1(IRemiliaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isShot1Used();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isShot1Used();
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
                for (int n = -1; n < 2; n++) {
                    double y = n * 0.5f;
                    //left
                    for (int i = 0; i < 2; i++) {
                        double xB = Math.cos(Math.PI / 10 * -(count + 1 + i));
                        double zB = Math.sin(Math.PI / 10 * -(count + 1 + i));
                        Vec3 dirB = new Vec3(xB, y, zB);
                        Vec3 rotatedDirB = dirB
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        BigBullet bulletB = new BigBullet(
                                Touhou_World_Entities.BIG_BULLET.get(),
                                mob.level()
                        );
                        bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletB.setDeltaMovement(rotatedDirB.scale(0.7));
                        bulletB.setOwner(mob);
                        bulletB.setColor(0xFF0000);
                        bulletB.setTemperament("Ka");
                        bulletB.takeDamageTouhou(!takePlayer);
                        bulletB.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletB);

                        double xN = Math.cos(Math.PI / 10 * (count - 1 - i));
                        double zN = Math.sin(Math.PI / 10 * (count - 1 - i));
                        Vec3 dirN = new Vec3(xN, y, zN);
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
                        bulletN.setColor(0x0000FF);
                        bulletN.setTemperament("Getu");
                        bulletN.takeDamageTouhou(!takePlayer);
                        bulletN.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletN);
                    }
                    for (int i = -1; i < 2; i++) {
                        double xS = Math.cos(Math.PI / 10 * (count - 1) + Math.PI / 10 * i);
                        double zS = Math.sin(Math.PI / 10 * (count - 1) + Math.PI / 10 * i);
                        Vec3 dirS = new Vec3(xS, y, zS);
                        Vec3 rotatedDirS = dirS
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        SmallBullet bulletS = new SmallBullet(
                                Touhou_World_Entities.SMALL_BULLET.get(),
                                mob.level()
                        );
                        bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletS.setDeltaMovement(rotatedDirS.scale(0.5));
                        bulletS.setOwner(mob);
                        bulletS.setColor(0x0505FF);
                        bulletS.setTemperament("Getu");
                        bulletS.takeDamageTouhou(!takePlayer);
                        bulletS.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletS);
                    }
                    //right
                    for (int i = 0; i < 2; i++) {
                        double xB = Math.cos(Math.PI / 10 * -(count + 9 + i));
                        double zB = Math.sin(Math.PI / 10 * -(count + 9 + i));
                        Vec3 dirB = new Vec3(xB, y, zB);
                        Vec3 rotatedDirB = dirB
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        BigBullet bulletB = new BigBullet(
                                Touhou_World_Entities.BIG_BULLET.get(),
                                mob.level()
                        );
                        bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletB.setDeltaMovement(rotatedDirB.scale(0.7));
                        bulletB.setOwner(mob);
                        bulletB.setColor(0xFF0000);
                        bulletB.setTemperament("Ka");
                        bulletB.takeDamageTouhou(!takePlayer);
                        bulletB.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletB);

                        double xN = Math.cos(Math.PI / 10 * (count + 10 - i));
                        double zN = Math.sin(Math.PI / 10 * (count + 10 - i));
                        Vec3 dirN = new Vec3(xN, y, zN);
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
                        bulletN.setColor(0x0000FF);
                        bulletN.setTemperament("Getu");
                        bulletN.takeDamageTouhou(!takePlayer);
                        bulletN.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletN);
                    }
                }
                count++;
                if (count >= 40) {
                    partCount = 2;
                    count = 0;
                    cooldown = 10;
                }
                return;
            }
            if (partCount == 2) {
                for (int n = -1; n < 2; n++) {
                    double y = n * 0.5f;
                    //left
                    for (int i = 0; i < 2; i++) {
                        double xB = -Math.cos(Math.PI / 10 * -(count + 1 + i));
                        double zB = Math.sin(Math.PI / 10 * -(count + 1 + i));
                        Vec3 dirB = new Vec3(xB, y, zB);
                        Vec3 rotatedDirB = dirB
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        BigBullet bulletB = new BigBullet(
                                Touhou_World_Entities.BIG_BULLET.get(),
                                mob.level()
                        );
                        bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletB.setDeltaMovement(rotatedDirB.scale(0.7));
                        bulletB.setOwner(mob);
                        bulletB.setColor(0xFF0000);
                        bulletB.setTemperament("Ka");
                        bulletB.takeDamageTouhou(!takePlayer);
                        bulletB.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletB);

                        double xN = -Math.cos(Math.PI / 10 * (count - 1 - i));
                        double zN = Math.sin(Math.PI / 10 * (count - 1 - i));
                        Vec3 dirN = new Vec3(xN, y, zN);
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
                        bulletN.setColor(0x0000FF);
                        bulletN.setTemperament("Getu");
                        bulletN.takeDamageTouhou(!takePlayer);
                        bulletN.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletN);
                    }
                    for (int i = -1; i < 2; i++) {
                        double xS = -Math.cos(Math.PI / 10 * (count - 1) + Math.PI / 10 * i);
                        double zS = Math.sin(Math.PI / 10 * (count - 1) + Math.PI / 10 * i);
                        Vec3 dirS = new Vec3(xS, y, zS);
                        Vec3 rotatedDirS = dirS
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        SmallBullet bulletS = new SmallBullet(
                                Touhou_World_Entities.SMALL_BULLET.get(),
                                mob.level()
                        );
                        bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletS.setDeltaMovement(rotatedDirS.scale(0.5));
                        bulletS.setOwner(mob);
                        bulletS.setColor(0x0505FF);
                        bulletS.setTemperament("Getu");
                        bulletS.takeDamageTouhou(!takePlayer);
                        bulletS.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletS);
                    }
                    //right
                    for (int i = 0; i < 2; i++) {
                        double xB = -Math.cos(Math.PI / 10 * -(count + 9 + i));
                        double zB = Math.sin(Math.PI / 10 * -(count + 9 + i));
                        Vec3 dirB = new Vec3(xB, y, zB);
                        Vec3 rotatedDirB = dirB
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        BigBullet bulletB = new BigBullet(
                                Touhou_World_Entities.BIG_BULLET.get(),
                                mob.level()
                        );
                        bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletB.setDeltaMovement(rotatedDirB.scale(0.7));
                        bulletB.setOwner(mob);
                        bulletB.setColor(0xFF0000);
                        bulletB.setTemperament("Ka");
                        bulletB.takeDamageTouhou(!takePlayer);
                        bulletB.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletB);

                        double xN = -Math.cos(Math.PI / 10 * (count + 10 - i));
                        double zN = Math.sin(Math.PI / 10 * (count + 10 - i));
                        Vec3 dirN = new Vec3(xN, y, zN);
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
                        bulletN.setColor(0x0000FF);
                        bulletN.setTemperament("Getu");
                        bulletN.takeDamageTouhou(!takePlayer);
                        bulletN.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(bulletN);
                    }
                }
                count++;
                if (count >= 40) {
                    partCount = 1;
                    count = 0;
                    cooldown = 10;
                }
                return;
            }
        }
    }
}
