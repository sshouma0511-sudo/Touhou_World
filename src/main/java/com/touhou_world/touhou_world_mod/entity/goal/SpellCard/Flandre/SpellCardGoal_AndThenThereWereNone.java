package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.boss.FlandreClone;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SpecialLaser;
import com.touhou_world.touhou_world_mod.entity.friendly.FlandreFriendlyClone;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_AndThenThereWereNone extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    private LivingEntity oneTarget;

    public SpellCardGoal_AndThenThereWereNone(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isAndThenThereWereNoneUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isAndThenThereWereNoneUsed();
    }

    @Override
    public void stop() {
        super.stop();
        reset();
    }

    private void reset() {
        user.setNoneB(false);
        partCount = 1;
        cooldown = 0;
        oneTarget = null;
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
        if (target == null) {
            reset();
            return;
        }
        if (oneTarget != target) {
            oneTarget = target;
            partCount = 1;
            cooldown = 0;
            user.setNoneTime(0);
        }
        user.setNoneB(true);
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        int noneTime = user.getNoneTime();
        if (partCount == 1) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(0x0000FF);
                bullet.setTemperament("Mu");
                bullet.takeDamageTouhou(!takePlayer);
                bullet.takeDamagePlayer(takePlayer);
                bullet.setOwner(mob);
                mob.level().addFreshEntity(bullet);
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (noneTime >= 20*15) {
                partCount = 2;
            }
            return;
        }
        if (partCount == 2) {
            if (takePlayer) {
                FlandreClone flandre = new FlandreClone(Touhou_World_Entities.FLANDRE_CLONE.get(), mob.level());
                flandre.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                flandre.setCloneID(4);
                flandre.setLiveTime(20*15);
                mob.level().addFreshEntity(flandre);
            }else {
                FlandreFriendlyClone flandre = new FlandreFriendlyClone(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), mob.level());
                flandre.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                flandre.setCloneID(4);
                flandre.setLiveTime(20*15);
                mob.level().addFreshEntity(flandre);
            }
            partCount = 3;
            return;
        }
        if (partCount == 3) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(0x0000FF);
                bullet.setTemperament("Mu");
                bullet.takeDamageTouhou(!takePlayer);
                bullet.takeDamagePlayer(takePlayer);
                bullet.setOwner(mob);
                mob.level().addFreshEntity(bullet);
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (noneTime >= 20*16) {
                partCount = 4;
            }
            return;
        }
        if (partCount == 4) {
            if (takePlayer) {
                FlandreClone flandre = new FlandreClone(Touhou_World_Entities.FLANDRE_CLONE.get(), mob.level());
                flandre.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                flandre.setCloneID(4);
                flandre.setLiveTime(20*14);
                mob.level().addFreshEntity(flandre);
            }else {
                FlandreFriendlyClone flandre = new FlandreFriendlyClone(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), mob.level());
                flandre.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                flandre.setCloneID(4);
                flandre.setLiveTime(20*14);
                mob.level().addFreshEntity(flandre);
            }
            partCount = 5;
            return;
        }
        if (partCount == 5) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(0x0000FF);
                bullet.setTemperament("Mu");
                bullet.takeDamageTouhou(!takePlayer);
                bullet.takeDamagePlayer(takePlayer);
                bullet.setOwner(mob);
                mob.level().addFreshEntity(bullet);
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (noneTime >= 20*17) {
                partCount = 6;
            }
            return;
        }
        if (partCount == 6) {
            if (takePlayer) {
                FlandreClone flandre = new FlandreClone(Touhou_World_Entities.FLANDRE_CLONE.get(), mob.level());
                flandre.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                flandre.setCloneID(4);
                flandre.setLiveTime(20*13);
                mob.level().addFreshEntity(flandre);
            }else {
                FlandreFriendlyClone flandre = new FlandreFriendlyClone(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), mob.level());
                flandre.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                flandre.setCloneID(4);
                flandre.setLiveTime(20*13);
                mob.level().addFreshEntity(flandre);
            }
            partCount = 7;
            return;
        }
        if (partCount == 7) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(0x0000FF);
                bullet.setTemperament("Mu");
                bullet.takeDamageTouhou(!takePlayer);
                bullet.takeDamagePlayer(takePlayer);
                bullet.setOwner(mob);
                mob.level().addFreshEntity(bullet);
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (noneTime >= 20*30) {
                partCount = 8;
            }
            return;
        }
        if (partCount == 8) {
            if (noneTime >= 20*32) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)
                        };
                        for (Vec3 pos : poss) {
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = targetPos.subtract(spawnPos).normalize();
                            SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(direction.scale(0.2));
                            bullet.setLiveTime(200);
                            bullet.setColor(0xFF0000);
                            bullet.setTemperament("Ka");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                partCount = 9;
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
        if (partCount == 9) {
            if (noneTime >= 20*38) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),//+z
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),//-z
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),//+x
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),//-x
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),//+y
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)//-y
                        };
                        for (int m = 0; m < 6; m++) {
                            Vec3 pos = poss[m];
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = null;
                            for (int k = 0; k < 2; k++) {
                                double speed = 0.1 + 0.1*k;
                                if (m == 0) direction = new Vec3(0, 0, -speed);
                                if (m == 1) direction = new Vec3(0, 0, speed);
                                if (m == 2) direction = new Vec3(-speed, 0, 0);
                                if (m == 3) direction = new Vec3(speed, 0, 0);
                                if (m == 4) direction = new Vec3(0, -speed, 0);
                                if (m == 5) direction = new Vec3(0, speed, 0);
                                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                                bullet.setDeltaMovement(direction);
                                bullet.setLiveTime(200);
                                bullet.setColor(0x0000FF);
                                bullet.setTemperament("Gatu");
                                bullet.takeDamageTouhou(!takePlayer);
                                bullet.takeDamagePlayer(takePlayer);
                                bullet.setOwner(mob);
                                mob.level().addFreshEntity(bullet);
                            }
                        }
                    }
                }
                partCount = 10;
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
        if (partCount == 10) {
            if (noneTime >= 20*43) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),//+z
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),//-z
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),//+x
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),//-x
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),//+y
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)//-y
                        };
                        for (int m = 0; m < 6; m++) {
                            Vec3 pos = poss[m];
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = null;
                            for (int k = 0; k < 2; k++) {
                                double speed = 0.1 + 0.1*k;
                                double nspeed = -0.1 + k*0.2;
                                if (m == 0) direction = new Vec3(nspeed, 0, -speed);
                                if (m == 1) direction = new Vec3(nspeed, 0, speed);
                                if (m == 2) direction = new Vec3(-speed, 0, nspeed);
                                if (m == 3) direction = new Vec3(speed, 0, nspeed);
                                if (m == 4) direction = new Vec3(nspeed, -speed, 0);
                                if (m == 5) direction = new Vec3(nspeed, speed, 0);
                                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                                bullet.setDeltaMovement(direction);
                                bullet.setLiveTime(200);
                                bullet.setColor(0x00FF00);
                                bullet.setTemperament("Moku");
                                bullet.takeDamageTouhou(!takePlayer);
                                bullet.takeDamagePlayer(takePlayer);
                                bullet.setOwner(mob);
                                mob.level().addFreshEntity(bullet);
                            }
                        }
                    }
                }
                partCount = 11;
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
        if (partCount == 11) {
            if (noneTime >= 20*49) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)
                        };
                        for (Vec3 pos : poss) {
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = targetPos.subtract(spawnPos).normalize();
                            SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(direction.scale(0.2));
                            bullet.setLiveTime(200);
                            bullet.setColor(0xFFBC00);
                            bullet.setTemperament("Do");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                partCount = 12;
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
        if (partCount == 12) {
            if (noneTime >= 20*54) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)
                        };
                        for (Vec3 pos : poss) {
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = targetPos.subtract(spawnPos).normalize();
                            SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(direction.scale(0.2));
                            bullet.setLiveTime(200);
                            bullet.setColor(0xFFFF00);
                            bullet.setTemperament("Kin");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                partCount = 13;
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
        if (partCount == 13) {
            if (noneTime >= 20*60) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)
                        };
                        for (Vec3 pos : poss) {
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = targetPos.subtract(spawnPos).normalize();
                            SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(direction.scale(0.2));
                            bullet.setLiveTime(200);
                            bullet.setColor(0xFF0000);
                            bullet.setTemperament("Ka");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                partCount = 14;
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
        if (partCount == 14) {
            if (noneTime >= 20*64) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),//+z
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),//-z
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),//+x
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),//-x
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),//+y
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)//-y
                        };
                        for (int m = 0; m < 6; m++) {
                            Vec3 pos = poss[m];
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = null;
                            for (int k = 0; k < 2; k++) {
                                double speed = 0.1 + 0.1*k;
                                if (m == 0) direction = new Vec3(0, 0, -speed);
                                if (m == 1) direction = new Vec3(0, 0, speed);
                                if (m == 2) direction = new Vec3(-speed, 0, 0);
                                if (m == 3) direction = new Vec3(speed, 0, 0);
                                if (m == 4) direction = new Vec3(0, -speed, 0);
                                if (m == 5) direction = new Vec3(0, speed, 0);
                                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                                bullet.setDeltaMovement(direction);
                                bullet.setLiveTime(200);
                                bullet.setColor(0x0000FF);
                                bullet.setTemperament("Gatu");
                                bullet.takeDamageTouhou(!takePlayer);
                                bullet.takeDamagePlayer(takePlayer);
                                bullet.setOwner(mob);
                                mob.level().addFreshEntity(bullet);
                            }
                        }
                    }
                }
                partCount = 15;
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
        if (partCount == 15) {
            if (noneTime >= 20*68) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),//+z
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),//-z
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),//+x
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),//-x
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),//+y
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)//-y
                        };
                        for (int m = 0; m < 6; m++) {
                            Vec3 pos = poss[m];
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = null;
                            for (int k = 0; k < 2; k++) {
                                double speed = 0.1 + 0.1*k;
                                double nspeed = -0.1 + k*0.2;
                                if (m == 0) direction = new Vec3(nspeed, 0, -speed);
                                if (m == 1) direction = new Vec3(nspeed, 0, speed);
                                if (m == 2) direction = new Vec3(-speed, 0, nspeed);
                                if (m == 3) direction = new Vec3(speed, 0, nspeed);
                                if (m == 4) direction = new Vec3(nspeed, -speed, 0);
                                if (m == 5) direction = new Vec3(nspeed, speed, 0);
                                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                                bullet.setDeltaMovement(direction);
                                bullet.setLiveTime(200);
                                bullet.setColor(0x00FF00);
                                bullet.setTemperament("Moku");
                                bullet.takeDamageTouhou(!takePlayer);
                                bullet.takeDamagePlayer(takePlayer);
                                bullet.setOwner(mob);
                                mob.level().addFreshEntity(bullet);
                            }
                        }
                    }
                }
                partCount = 16;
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
        if (partCount == 16) {
            if (noneTime >= 20*72) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)
                        };
                        for (Vec3 pos : poss) {
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = targetPos.subtract(spawnPos).normalize();
                            SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(direction.scale(0.2));
                            bullet.setLiveTime(200);
                            bullet.setColor(0xFFBC00);
                            bullet.setTemperament("Do");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                partCount = 17;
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
        if (partCount == 17) {
            if (noneTime >= 20*76) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)
                        };
                        for (Vec3 pos : poss) {
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = targetPos.subtract(spawnPos).normalize();
                            SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(direction.scale(0.2));
                            bullet.setLiveTime(200);
                            bullet.setColor(0xFFFF00);
                            bullet.setTemperament("Kin");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                partCount = 18;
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
        if (partCount == 18) {
            if (noneTime >= 20*78) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)
                        };
                        for (Vec3 pos : poss) {
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = targetPos.subtract(spawnPos).normalize();
                            SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(direction.scale(0.2));
                            bullet.setLiveTime(200);
                            bullet.setColor(0xFF0000);
                            bullet.setTemperament("Ka");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                partCount = 19;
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
        if (partCount == 19) {
            if (noneTime >= 20*80) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),//+z
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),//-z
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),//+x
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),//-x
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),//+y
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)//-y
                        };
                        for (int m = 0; m < 6; m++) {
                            Vec3 pos = poss[m];
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = null;
                            for (int k = 0; k < 2; k++) {
                                double speed = 0.1 + 0.1*k;
                                if (m == 0) direction = new Vec3(0, 0, -speed);
                                if (m == 1) direction = new Vec3(0, 0, speed);
                                if (m == 2) direction = new Vec3(-speed, 0, 0);
                                if (m == 3) direction = new Vec3(speed, 0, 0);
                                if (m == 4) direction = new Vec3(0, -speed, 0);
                                if (m == 5) direction = new Vec3(0, speed, 0);
                                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                                bullet.setDeltaMovement(direction);
                                bullet.setLiveTime(200);
                                bullet.setColor(0x0000FF);
                                bullet.setTemperament("Gatu");
                                bullet.takeDamageTouhou(!takePlayer);
                                bullet.takeDamagePlayer(takePlayer);
                                bullet.setOwner(mob);
                                mob.level().addFreshEntity(bullet);
                            }
                        }
                    }
                }
                partCount = 20;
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
        if (partCount == 20) {
            if (noneTime >= 20*82) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),//+z
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),//-z
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),//+x
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),//-x
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),//+y
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)//-y
                        };
                        for (int m = 0; m < 6; m++) {
                            Vec3 pos = poss[m];
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = null;
                            for (int k = 0; k < 2; k++) {
                                double speed = 0.1 + 0.1*k;
                                double nspeed = -0.1 + k*0.2;
                                if (m == 0) direction = new Vec3(nspeed, 0, -speed);
                                if (m == 1) direction = new Vec3(nspeed, 0, speed);
                                if (m == 2) direction = new Vec3(-speed, 0, nspeed);
                                if (m == 3) direction = new Vec3(speed, 0, nspeed);
                                if (m == 4) direction = new Vec3(nspeed, -speed, 0);
                                if (m == 5) direction = new Vec3(nspeed, speed, 0);
                                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                                bullet.setDeltaMovement(direction);
                                bullet.setLiveTime(200);
                                bullet.setColor(0x00FF00);
                                bullet.setTemperament("Moku");
                                bullet.takeDamageTouhou(!takePlayer);
                                bullet.takeDamagePlayer(takePlayer);
                                bullet.setOwner(mob);
                                mob.level().addFreshEntity(bullet);
                            }
                        }
                    }
                }
                partCount = 21;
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
        if (partCount == 21) {
            if (noneTime >= 20*84) {
                for (int i = 0; i < 6; i++) {
                    for (int l = 0; l < 6; l++) {
                        Vec3 targetPos = target.position();
                        Vec3[] poss = {
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, 5.5),
                                new Vec3(-5.5 + i * 3, -5.5 + l * 3, -5.5),
                                new Vec3(5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5, -5.5 + l * 3, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, 5.5, -5.5 + i * 3),
                                new Vec3(-5.5 + i * 3, -5.5, -5.5 + i * 3)
                        };
                        for (Vec3 pos : poss) {
                            Vec3 spawnPos = targetPos.add(pos);
                            Vec3 direction = targetPos.subtract(spawnPos).normalize();
                            SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                            bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(direction.scale(0.2));
                            bullet.setLiveTime(200);
                            bullet.setColor(0xFFBC00);
                            bullet.setTemperament("Do");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                partCount = 22;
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