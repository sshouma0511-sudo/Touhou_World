package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.RumiaFriendly;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Demarcation extends Goal {
    private final RumiaFriendly rumia;
    private final PathfinderMob mob;
    private int cooldown = 0;
    private int count = 1;
    private int partCount = 0;

    public SpellCardGoal_Demarcation(RumiaFriendly rumia) {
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
        return tgt != null && mob.distanceTo(tgt) > 2.0D  && rumia.demarcationUsed;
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
                int n = 64;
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
                    bullet.moveStopMove(20, 1, 100, 0.5F, i % 2 == 0 ? 80 : -80);
                    bullet.setColor(0x00FFFF);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Getu");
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
            if (count == 2) {
                int n = 64;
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
                    bullet.moveStopMove(20, 1, 100, 0.5F, n % 2 == 0 ? 80 : -80);
                    bullet.setColor(0x00FF00);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Moku");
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
            if (count == 3) {
                int n = 64;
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
                    bullet.moveStopMove(20, 1, 100, 0.5F, n % 2 == 0 ? 80 : -80);
                    bullet.setColor(0x00FF00);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Ka");
                    mob.level().addFreshEntity(bullet);
                }
                count ++;
                cooldown = 10;
                partCount = 0;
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
            if (count >= 4 && count <= 9) {
                for (int i = 0; i < 5; i++) {
                    double y = (double) i / 2 - 1;

                    double x = Math.cos(Math.PI / 10 * partCount + Math.PI / 3);
                    double z = Math.sin(Math.PI / 10 * partCount + Math.PI / 3);
                    double x2 = Math.cos(Math.PI / 10 * (partCount+1) + Math.PI / 3);
                    double z2 = Math.sin(Math.PI / 10 * (partCount+1) + Math.PI / 3);

                    Vec3 dir = new Vec3(x, y, z);
                    Vec3 dir2 = new Vec3(x2, y, z2);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    AuraBullet bullet = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    AuraBullet bullet2 = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(0x4B00FF);
                    bullet.takeDamagePlayer(false);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet);

                    bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                    bullet2.setColor(0x4B00FF);
                    bullet2.takeDamagePlayer(false);
                    bullet2.bulletType("Rumia");
                    bullet2.setOwner(mob);
                    bullet2.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet2);
                }
                count++;
                partCount ++;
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
        if (count == 10) partCount = 0;
        if (count >= 10 && count <= 14) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(Math.PI / 10 * partCount + Math.PI / 3);
                double z = Math.sin(Math.PI / 10 * partCount + Math.PI / 3);
                double x2 = Math.cos(Math.PI / 10 * (partCount + 1) + Math.PI / 3);
                double z2 = Math.sin(Math.PI / 10 * (partCount + 1) + Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        mob.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        mob.level()
                );

                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(0x4B00FF);
                bullet.takeDamagePlayer(false);
                bullet.bulletType("Rumia");
                bullet.setOwner(mob);
                bullet.setTemperament("Getu");
                mob.level().addFreshEntity(bullet);

                bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(0x4B00FF);
                bullet2.takeDamagePlayer(false);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(mob);
                bullet2.setTemperament("Getu");
                mob.level().addFreshEntity(bullet2);
            }
            count++;
            partCount++;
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
        if (count == 15) partCount = 0;
        if (count >= 15 && count <= 19) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(-Math.PI / 10 * partCount - Math.PI / 3);
                double z = Math.sin(-Math.PI / 10 * partCount - Math.PI / 3);
                double x2 = Math.cos(-Math.PI / 10 * (partCount + 1) - Math.PI / 3);
                double z2 = Math.sin(-Math.PI / 10 * (partCount + 1) - Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        mob.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        mob.level()
                );

                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(0x4B00FF);
                bullet.takeDamagePlayer(false);
                bullet.bulletType("Rumia");
                bullet.setOwner(mob);
                bullet.setTemperament("Getu");
                mob.level().addFreshEntity(bullet);

                bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(0x4B00FF);
                bullet2.takeDamagePlayer(false);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(mob);
                bullet2.setTemperament("Getu");
                mob.level().addFreshEntity(bullet2);
            }
            count++;
            partCount++;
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
        if (count == 20) partCount = 0;
        if (count >= 20 && count <= 24) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(Math.PI / 10 * partCount + Math.PI / 3);
                double z = Math.sin(Math.PI / 10 * partCount + Math.PI / 3);
                double x2 = Math.cos(Math.PI / 10 * (partCount + 1) + Math.PI / 3);
                double z2 = Math.sin(Math.PI / 10 * (partCount + 1) + Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        mob.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        mob.level()
                );

                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(0x4B00FF);
                bullet.takeDamagePlayer(false);
                bullet.bulletType("Rumia");
                bullet.setOwner(mob);
                bullet.setTemperament("Getu");
                mob.level().addFreshEntity(bullet);

                bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(0x4B00FF);
                bullet2.takeDamagePlayer(false);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(mob);
                bullet2.setTemperament("Getu");
                mob.level().addFreshEntity(bullet2);
            }
            count++;
            partCount++;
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
        if (count == 25) partCount = 0;
        if (count >= 25 && count <= 29) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(-Math.PI / 10 * partCount - Math.PI / 3);
                double z = Math.sin(-Math.PI / 10 * partCount - Math.PI / 3);
                double x2 = Math.cos(-Math.PI / 10 * (partCount + 1) - Math.PI / 3);
                double z2 = Math.sin(-Math.PI / 10 * (partCount + 1) - Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        mob.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        mob.level()
                );

                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(0x4B00FF);
                bullet.takeDamagePlayer(false);
                bullet.bulletType("Rumia");
                bullet.setOwner(mob);
                bullet.setTemperament("Getu");
                mob.level().addFreshEntity(bullet);

                bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(0x4B00FF);
                bullet2.takeDamagePlayer(false);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(mob);
                bullet2.setTemperament("Getu");
                mob.level().addFreshEntity(bullet2);
            }
            count++;
            partCount++;
            mob.level().playSound(
                    null,
                    mob.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
        if (count == 30) {
            count = 1;
            cooldown = 20;
        }
    }
}
