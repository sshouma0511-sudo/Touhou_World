package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class SpellCardGoal_Catadioptric extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    private final Random RAND = new Random();

    public SpellCardGoal_Catadioptric(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isCatadioptricUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isCatadioptricUsed();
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
                for (int i = 0; i < 5; i++) {
                    double y = 0;
                    double x = Math.cos(Math.PI/5*i);
                    double z = Math.sin(Math.PI/5*i);
                    Vec3 dirB = new Vec3(x, y, z);
                    Vec3 rotatedDirB = dirB
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    BigBullet bulletB = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), mob.level());
                    bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                    bulletB.setColor(0x0000FF);
                    bulletB.setTemperament("Getu");
                    bulletB.takeDamageTouhou(!takePlayer);
                    bulletB.takeDamagePlayer(takePlayer);
                    bulletB.setOwner(mob);
                    mob.level().addFreshEntity(bulletB);
                    for (int n = 0; n < 10; n++) {
                        double xn = Math.cos(Math.PI/5*i + Math.PI/20*(2-RAND.nextFloat(5)));
                        double zn = Math.sin(Math.PI/5*i + Math.PI/20*(2-RAND.nextFloat(5)));
                        Vec3 dirN = new Vec3(xn, y, zn);
                        Vec3 rotatedDirN = dirN
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        NormalBullet bulletN = new NormalBullet(Touhou_World_Entities.NORMAL_BULLET.get(), mob.level());
                        bulletN.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletN.setDeltaMovement(rotatedDirN.scale(0.4));
                        bulletN.setColor(0x0000FF);
                        bulletN.setTemperament("Getu");
                        bulletN.takeDamageTouhou(!takePlayer);
                        bulletN.takeDamagePlayer(takePlayer);
                        bulletN.setOwner(mob);
                        mob.level().addFreshEntity(bulletN);
                    }
                    for (int n = 0; n < 10; n++) {
                        double xs = Math.cos(Math.PI/5*i + Math.PI/20*(2-RAND.nextFloat(5)));
                        double zs = Math.sin(Math.PI/5*i + Math.PI/20*(2-RAND.nextFloat(5)));
                        Vec3 dirS = new Vec3(xs, y, zs);
                        Vec3 rotatedDirS = dirS
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        AuraBullet bulletS = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), mob.level());
                        bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletS.setDeltaMovement(rotatedDirS.scale(0.3));
                        bulletS.setColor(0x0000FF);
                        bulletS.setTemperament("Getu");
                        bulletS.takeDamageTouhou(!takePlayer);
                        bulletS.takeDamagePlayer(takePlayer);
                        bulletS.setOwner(mob);
                        mob.level().addFreshEntity(bulletS);
                    }
                }
                if (count <= 3) {
                    cooldown = 20;
                    count++;
                }else {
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
                double x = Math.cos(Math.PI/2);
                double z = Math.sin(Math.PI/2);
                Vec3 dirB = new Vec3(x, y, z);
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                BigBullet bulletB = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), mob.level());
                bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setColor(0x0000FF);
                bulletB.setTemperament("Getu");
                bulletB.takeDamageTouhou(!takePlayer);
                bulletB.takeDamagePlayer(takePlayer);
                bulletB.setOwner(mob);
                mob.level().addFreshEntity(bulletB);
                for (int n = 0; n < 10; n++) {
                    double xn = Math.cos(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                    double zn = Math.sin(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                    Vec3 dirN = new Vec3(xn, y, zn);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    NormalBullet bulletN = new NormalBullet(Touhou_World_Entities.NORMAL_BULLET.get(), mob.level());
                    bulletN.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.4));
                    bulletN.setColor(0x0000FF);
                    bulletN.setTemperament("Getu");
                    bulletN.takeDamageTouhou(!takePlayer);
                    bulletN.takeDamagePlayer(takePlayer);
                    bulletN.setOwner(mob);
                    mob.level().addFreshEntity(bulletN);
                }
                for (int n = 0; n < 10; n++) {
                    double xs = Math.cos(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                    double zs = Math.sin(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                    Vec3 dirS = new Vec3(xs, y, zs);
                    Vec3 rotatedDirS = dirS
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    AuraBullet bulletS = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), mob.level());
                    bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletS.setDeltaMovement(rotatedDirS.scale(0.3));
                    bulletS.setColor(0x0000FF);
                    bulletS.setTemperament("Getu");
                    bulletS.takeDamageTouhou(!takePlayer);
                    bulletS.takeDamagePlayer(takePlayer);
                    bulletS.setOwner(mob);
                    mob.level().addFreshEntity(bulletS);
                }
                if (count <= 5) {
                    cooldown = 5;
                    count++;
                }else {
                    count = 0;
                    cooldown = 20;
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
                double x = Math.cos(Math.PI/2);
                double z = Math.sin(Math.PI/2);
                Vec3 dirB = new Vec3(x, y, z);
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                BigBullet bulletB = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), mob.level());
                bulletB.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setColor(0x0000FF);
                bulletB.setTemperament("Getu");
                bulletB.takeDamageTouhou(!takePlayer);
                bulletB.takeDamagePlayer(takePlayer);
                bulletB.setOwner(mob);
                mob.level().addFreshEntity(bulletB);
                for (int n = 0; n < 10; n++) {
                    double xn = Math.cos(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                    double zn = Math.sin(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                    Vec3 dirN = new Vec3(xn, y, zn);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    NormalBullet bulletN = new NormalBullet(Touhou_World_Entities.NORMAL_BULLET.get(), mob.level());
                    bulletN.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.4));
                    bulletN.setColor(0x0000FF);
                    bulletN.setTemperament("Getu");
                    bulletN.takeDamageTouhou(!takePlayer);
                    bulletN.takeDamagePlayer(takePlayer);
                    bulletN.setOwner(mob);
                    mob.level().addFreshEntity(bulletN);
                }
                for (int n = 0; n < 10; n++) {
                    double xs = Math.cos(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                    double zs = Math.sin(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                    Vec3 dirS = new Vec3(xs, y, zs);
                    Vec3 rotatedDirS = dirS
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    AuraBullet bulletS = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), mob.level());
                    bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bulletS.setDeltaMovement(rotatedDirS.scale(0.3));
                    bulletS.setColor(0x0000FF);
                    bulletS.setTemperament("Getu");
                    bulletS.takeDamageTouhou(!takePlayer);
                    bulletS.takeDamagePlayer(takePlayer);
                    bulletS.setOwner(mob);
                    mob.level().addFreshEntity(bulletS);
                }
                if (count <= 5) {
                    cooldown = 5;
                    count++;
                }else {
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