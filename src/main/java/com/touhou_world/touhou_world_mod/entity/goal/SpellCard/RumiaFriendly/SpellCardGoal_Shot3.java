package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.RumiaFriendly;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.GrainBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Shot3 extends Goal {
    private final RumiaFriendly rumia;
    private final PathfinderMob mob;
    private int cooldown = 0;
    private int count = 1;
    private int partCount = 1;

    public SpellCardGoal_Shot3(RumiaFriendly rumia) {
        this.rumia = rumia;
        this.mob = rumia;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D  && rumia.shot3;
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
            float baseYaw = mob.getYRot();
            float pitch = mob.getXRot();

            if (count == 1) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));
                for (int a = 0; a < 7; a++) {
                    for (int i = 0; i < n; i++) {
                        double y = 1 - (i / (double) (n - 1)) * 2;
                        double radius = Math.sqrt(1 - y * y);
                        double theta = goldenAngle * i;

                        double x = Math.cos(theta) * radius;
                        double z = Math.sin(theta) * radius;

                        Vec3 dir = new Vec3(x, y, z);

                        // Rumiaの向きに合わせて回転
                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        AuraBullet bullet = new AuraBullet(
                                Touhou_World_Entities.AURA_BULLET.get(),
                                mob.level()
                        );

                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(0.5+0.1*a));
                        bullet.setColor(0x00FFFF);
                        bullet.takeDamagePlayer(false);
                        bullet.bulletType("Rumia");
                        bullet.setOwner(mob);
                        bullet.setTemperament("Mu");
                        mob.level().addFreshEntity(bullet);
                    }
                }
                count++;
                cooldown = 10;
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
            if (count == 2) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    GrainBullet bullet = new GrainBullet(
                            Touhou_World_Entities.GRAIN_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(0x00FFFF);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Mu");
                    mob.level().addFreshEntity(bullet);
                }
                count++;
                cooldown = 1;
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
            if (count == 3) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    GrainBullet bullet = new GrainBullet(
                            Touhou_World_Entities.GRAIN_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(0xFF0000);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Ka");
                    mob.level().addFreshEntity(bullet);
                }
                count++;
                cooldown = 1;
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
            if (count == 4) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    GrainBullet bullet = new GrainBullet(
                            Touhou_World_Entities.GRAIN_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(0x00FF00);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Moku");
                    mob.level().addFreshEntity(bullet);
                }
                count++;
                cooldown = 1;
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
            if (count == 5) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    GrainBullet bullet = new GrainBullet(
                            Touhou_World_Entities.GRAIN_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(0xFFFF00);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Kin");
                    mob.level().addFreshEntity(bullet);
                }
                count++;
                cooldown = 1;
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
            if (count == 6) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    SmallBullet bullet = new SmallBullet(
                            Touhou_World_Entities.SMALL_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(0xFF0000);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Ka");
                    mob.level().addFreshEntity(bullet);
                }
                count ++;
                cooldown = 10;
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
            if (count == 7) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));
                for (int a = 0; a < 3; a++) {
                    for (int i = 0; i < n; i++) {
                        double y = 1 - (i / (double) (n - 1)) * 2;
                        double radius = Math.sqrt(1 - y * y);
                        double theta = goldenAngle * i;

                        double x = Math.cos(theta) * radius;
                        double z = Math.sin(theta) * radius;

                        Vec3 dir = new Vec3(x, y, z);

                        // Rumiaの向きに合わせて回転
                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        AuraBullet bullet = new AuraBullet(
                                Touhou_World_Entities.AURA_BULLET.get(),
                                mob.level()
                        );

                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(0.5+0.1*a));
                        bullet.setColor(0x00FF00);
                        bullet.takeDamagePlayer(false);
                        bullet.bulletType("Rumia");
                        bullet.setOwner(mob);
                        bullet.setTemperament("Mu");
                        mob.level().addFreshEntity(bullet);
                    }
                }
                count++;
                cooldown = 10;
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
            if (count == 8) {
                int n = 32;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));
                for (int a = 0; a < 3; a++) {
                    for (int i = 0; i < n; i++) {
                        double y = 1 - (i / (double) (n - 1)) * 2;
                        double radius = Math.sqrt(1 - y * y);
                        double theta = goldenAngle * i;

                        double x = Math.cos(theta) * radius;
                        double z = Math.sin(theta) * radius;

                        Vec3 dir = new Vec3(x, y, z);

                        // Rumiaの向きに合わせて回転
                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        AuraBullet bullet = new AuraBullet(
                                Touhou_World_Entities.AURA_BULLET.get(),
                                mob.level()
                        );

                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(0.5+0.1*a));
                        bullet.setColor(0xFFFF00);
                        bullet.takeDamagePlayer(false);
                        bullet.bulletType("Rumia");
                        bullet.setOwner(mob);
                        bullet.setTemperament("Mu");
                        mob.level().addFreshEntity(bullet);
                    }
                }
                count = 1;
                cooldown = 20;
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
