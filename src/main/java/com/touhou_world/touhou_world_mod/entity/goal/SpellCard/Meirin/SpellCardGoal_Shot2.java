package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Meirin;

import com.touhou_world.touhou_world_mod.entity.IMeirinSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Meirin;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.CrystalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Shot2 extends Goal {
    private final IMeirinSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 20;
    private int count = 1;
    private int partCount = 1;

    public SpellCardGoal_Shot2(IMeirinSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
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
        if (target != null) {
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
        if (target != null) {
            if (partCount == 1) {
                int groups = 60;
                for (int i = 0; i < 5; i++) {
                    double theta = (Math.PI*2/groups*count) + (Math.PI/2.5*i);

                    double x = Math.cos(theta);
                    double z = Math.sin(theta);

                    for (int m = -1; m < 2; m++) {
                        double y = Math.sin(Math.PI * 2 / groups * count * m);

                        Vec3 dir1 = new Vec3(x, y, z);

                        Vec3 rotatedDir1 = dir1
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        ShootBullet(rotatedDir1);
                    }
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                count++;
                if (count >= 30) {
                    partCount = 2;
                    count = 0;
                    cooldown = 20;
                }
                return;
            }
            if (partCount == 2) {
                int groups = 60;
                for (int i = 0; i < 6; i++) {
                    double theta = (Math.PI*2/groups*(-count-1)) + (Math.PI/3*i);

                    double x = Math.cos(theta);
                    double z = Math.sin(theta);

                    for (int m = -1; m < 2; m++) {
                        double y = Math.sin(Math.PI * 2 / groups * count * m);

                        Vec3 dir1 = new Vec3(x, y, z);

                        Vec3 rotatedDir1 = dir1
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        ShootBullet(rotatedDir1);
                    }
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                count++;
                if (count >= 30) {
                    partCount = 3;
                    count = 0;
                    cooldown = 20;
                }
                return;
            }
            if (partCount == 3) {
                int groups = 60;
                for (int i = 0; i < 6; i++) {
                    double theta = (Math.PI*2/groups*count) + (Math.PI/3*i);

                    double x = Math.cos(theta);
                    double z = Math.sin(theta);

                    for (int m = -1; m < 2; m++) {
                        double y = Math.sin(Math.PI * 2 / groups * count * m);

                        Vec3 dir1 = new Vec3(x, y, z);

                        Vec3 rotatedDir1 = dir1
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        ShootBullet(rotatedDir1);
                    }
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                count++;
                if (count >= 30) {
                    partCount = 4;
                    count = 0;
                    cooldown = 20;
                }
                return;
            }
            if (partCount == 4) {
                int groups = 60;
                for (int i = 0; i < 5; i++) {
                    double theta = (Math.PI*2/groups*(-count-1)) + (Math.PI/2.5*i);

                    double x = Math.cos(theta);
                    double z = Math.sin(theta);

                    for (int m = -1; m < 2; m++) {
                        double y = Math.sin(Math.PI * 2 / groups * count * m);

                        Vec3 dir1 = new Vec3(x, y, z);

                        Vec3 rotatedDir1 = dir1
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        ShootBullet(rotatedDir1);
                    }
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                count++;
                if (count >= 30) {
                    partCount = 1;
                    count = 0;
                    cooldown = 20;
                }
                return;
            }
        }
    }

    private void ShootBullet(Vec3 rotatedDir1) {
        CrystalBullet bullet = new CrystalBullet(
                Touhou_World_Entities.CRYSTAL_BULLET.get(),
                mob.level()
        );

        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
        bullet.setDeltaMovement(rotatedDir1.scale(1.0F));
        bullet.setColor(0xFF0000);
        bullet.takeDamageTouhou(!takePlayer);
        bullet.takeDamagePlayer(takePlayer);
        bullet.setOwner(mob);
        bullet.setTemperament("Kin");
        mob.level().addFreshEntity(bullet);
    }
}
