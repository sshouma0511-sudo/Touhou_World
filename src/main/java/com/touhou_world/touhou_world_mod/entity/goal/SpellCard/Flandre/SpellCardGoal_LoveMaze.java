package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_LoveMaze  extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    private int clear = 9;

    public SpellCardGoal_LoveMaze(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isLoveMazeUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isLoveMazeUsed();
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
                if (clear != count) {
                    for (int m = 0; m <  8; m++) {
                        for (int i = 0; i < 3; i++) {
                            double y = -0.2 + i*0.2;
                            double x = Math.cos(Math.PI/20*(count*8+m));
                            double z = Math.sin(Math.PI/20*(count*8+m));

                            Vec3 dir = new Vec3(x, y, z);
                            Vec3 rotatedDir = dir
                                    .yRot((float) Math.toRadians(-mob.getYRot()))
                                    .xRot((float) Math.toRadians(-mob.getXRot()));

                            RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), mob.level());
                            bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(rotatedDir.scale(0.3-m*0.01));
                            bullet.setColor(0x00FFFF);
                            bullet.setTemperament("Mu");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                        for (int i = 0; i < 4; i++) {
                            double y;
                            if (i == 0 || i == 1) {
                                y = -0.5 + i*0.1;
                            }else {
                                y = 0.5 - i*0.1;
                            }
                            double xB = Math.cos(Math.PI/20*(count*8+m));
                            double zB = Math.sin(Math.PI/20*(count*8+m));

                            Vec3 dirB = new Vec3(xB, y, zB);
                            Vec3 rotatedDirB = dirB
                                    .yRot((float) Math.toRadians(-mob.getYRot()))
                                    .xRot((float) Math.toRadians(-mob.getXRot()));

                            SmallBullet bulletB = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                            bulletB.setDeltaMovement(rotatedDirB.scale(0.4-m*0.01));
                            bulletB.setColor(0x0000FF);
                            bulletB.setTemperament("Getu");
                            bulletB.takeDamageTouhou(!takePlayer);
                            bulletB.takeDamagePlayer(takePlayer);
                            bulletB.setOwner(mob);
                            mob.level().addFreshEntity(bulletB);
                        }
                    }
                }
                if (clear <= 0) {
                    count = 0;
                    clear = 0;
                    partCount = 2;
                    cooldown = 20;
                }
                if (count <= 10) {
                    count++;
                }else {
                    count = 0;
                    clear--;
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
                if (clear != count) {
                    for (int m = 0; m <  8; m++) {
                        for (int i = 0; i < 3; i++) {
                            double y = -0.2 + i*0.2;
                            double x = Math.cos(-Math.PI/20*(count*8+m));
                            double z = Math.sin(-Math.PI/20*(count*8+m));

                            Vec3 dir = new Vec3(x, y, z);
                            Vec3 rotatedDir = dir
                                    .yRot((float) Math.toRadians(-mob.getYRot()))
                                    .xRot((float) Math.toRadians(-mob.getXRot()));

                            RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), mob.level());
                            bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(rotatedDir.scale(0.3-m*0.01));
                            bullet.setColor(0xFFFF00);
                            bullet.setTemperament("Mu");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                        for (int i = 0; i < 4; i++) {
                            double y;
                            if (i == 0 || i == 1) {
                                y = -0.5 + i*0.1;
                            }else {
                                y = 0.5 - i*0.1;
                            }
                            double xB = Math.cos(-Math.PI/20*(count*8+m));
                            double zB = Math.sin(-Math.PI/20*(count*8+m));

                            Vec3 dirB = new Vec3(xB, y, zB);
                            Vec3 rotatedDirB = dirB
                                    .yRot((float) Math.toRadians(-mob.getYRot()))
                                    .xRot((float) Math.toRadians(-mob.getXRot()));

                            SmallBullet bulletB = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                            bulletB.setDeltaMovement(rotatedDirB.scale(0.4-m*0.01));
                            bulletB.setColor(0xFF0000);
                            bulletB.setTemperament("Ka");
                            bulletB.takeDamageTouhou(!takePlayer);
                            bulletB.takeDamagePlayer(takePlayer);
                            bulletB.setOwner(mob);
                            mob.level().addFreshEntity(bulletB);
                        }
                    }
                }
                if (clear >= 9) {
                    count = 0;
                    clear = 9;
                    partCount = 1;
                    cooldown = 20;
                }
                if (count < 10) {
                    count++;
                }else {
                    count = 0;
                    clear++;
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