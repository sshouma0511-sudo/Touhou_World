package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Remilia;

import com.touhou_world.touhou_world_mod.entity.IRemiliaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Shot3 extends Goal {
    private final IRemiliaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_Shot3(IRemiliaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isShot3Used();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isShot3Used();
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
                for (int n = -2; n < 3; n++) {
                    for (int m = 0; m < 2; m++) {
                        double y = n*0.5D;
                        for (int i = 0; i < 3; i++) {
                            double xB = Math.cos(Math.PI / 30 * count + Math.PI / 2 * i);
                            double zB = Math.sin(Math.PI / 30 * count + Math.PI / 2 * i);
                            Vec3 dirB = new Vec3(xB, y, zB);
                            Vec3 rotatedDirB = dirB
                                    .yRot((float) Math.toRadians(-mob.getYRot()))
                                    .xRot((float) Math.toRadians(-mob.getXRot()));
                            KnifeBullet bulletB = new KnifeBullet(
                                    Touhou_World_Entities.KNIFE_BULLET.get(),
                                    mob.level()
                            );
                            bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                            bulletB.setDeltaMovement(rotatedDirB.scale(1.0));
                            bulletB.setOwner(mob);
                            bulletB.setColor(0xFF0000);
                            bulletB.setTemperament("Ka");
                            bulletB.takeDamageTouhou(!takePlayer);
                            bulletB.takeDamagePlayer(takePlayer);
                            mob.level().addFreshEntity(bulletB);
                        }
                        count++;
                        if (count >= 240) {
                            partCount = 2;
                            count = 0;
                            cooldown = 10;
                        }
                    }
                }
                return;
            }
            if (partCount == 2) {
                for (int n = -2; n < 3; n++) {
                    for (int m = 0; m < 2; m++) {
                        double y = n*0.5D;
                        for (int i = 0; i < 3; i++) {
                            double xB = -Math.cos(Math.PI / 30 * count + Math.PI / 2 * i);
                            double zB = Math.sin(Math.PI / 30 * count + Math.PI / 2 * i);
                            Vec3 dirB = new Vec3(xB, y, zB);
                            Vec3 rotatedDirB = dirB
                                    .yRot((float) Math.toRadians(-mob.getYRot()))
                                    .xRot((float) Math.toRadians(-mob.getXRot()));
                            KnifeBullet bulletB = new KnifeBullet(
                                    Touhou_World_Entities.KNIFE_BULLET.get(),
                                    mob.level()
                            );
                            bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                            bulletB.setDeltaMovement(rotatedDirB.scale(1.0));
                            bulletB.setOwner(mob);
                            bulletB.setColor(0x0000FF);
                            bulletB.setTemperament("Getu");
                            bulletB.takeDamageTouhou(!takePlayer);
                            bulletB.takeDamagePlayer(takePlayer);
                            mob.level().addFreshEntity(bulletB);
                        }
                        count++;
                        if (count >= 240) {
                            partCount = 1;
                            count = 0;
                            cooldown = 10;
                        }
                    }
                }
                return;
            }
        }
    }
}