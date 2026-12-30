package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Remilia;

import com.touhou_world.touhou_world_mod.entity.IRemiliaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SpecialLaser;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_RedMagic extends Goal {
    private final IRemiliaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_RedMagic(IRemiliaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isRedMagicUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isRedMagicUsed();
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
                int n = 64;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    BigBullet bullet = new BigBullet(
                            Touhou_World_Entities.BIG_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(1.0F));
                    bullet.setColor(0xFF0000);
                    bullet.rotating(3F, 1.0F, 20);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    bullet.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet);
                    for (int m = 0; m < 8; m++) {
                        SmallBullet bulletS = new SmallBullet(
                                Touhou_World_Entities.SMALL_BULLET.get(),
                                mob.level()
                        );

                        bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletS.setDeltaMovement(rotatedDir.scale(0.2F + 0.1F*m));
                        bulletS.setColor(0xFF0000);
                        bulletS.rotating(1F + 0.2F*m, 0.2F + 0.1F*m, 20);
                        bulletS.takeDamageTouhou(!takePlayer);
                        bulletS.takeDamagePlayer(takePlayer);
                        bulletS.setOwner(mob);
                        bulletS.setTemperament("Ka");
                        mob.level().addFreshEntity(bulletS);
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
                partCount = 2;
                cooldown = 40;
                return;
            }
            if (partCount == 2) {
                int n = 64;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    BigBullet bullet = new BigBullet(
                            Touhou_World_Entities.BIG_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(1.0F));
                    bullet.setColor(0xFF0000);
                    bullet.rotating(6F, 1.0F, 20);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    bullet.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet);
                    for (int m = 0; m < 8; m++) {
                        SmallBullet bulletS = new SmallBullet(
                                Touhou_World_Entities.SMALL_BULLET.get(),
                                mob.level()
                        );

                        bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletS.setDeltaMovement(rotatedDir.scale(0.2F + 0.1F*m));
                        bulletS.setColor(0xFF0000);
                        bulletS.rotating(2F + 0.5F*m, 0.2F + 0.1F*m, 20);
                        bulletS.takeDamageTouhou(!takePlayer);
                        bulletS.takeDamagePlayer(takePlayer);
                        bulletS.setOwner(mob);
                        bulletS.setTemperament("Ka");
                        mob.level().addFreshEntity(bulletS);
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
                partCount = 3;
                cooldown = 40;
                return;
            }
            if (partCount == 3) {
                int n = 64;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    BigBullet bullet = new BigBullet(
                            Touhou_World_Entities.BIG_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(1.0F));
                    bullet.setColor(0xFF0000);
                    bullet.rotating(-6F, 1.0F, 20);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    bullet.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet);
                    for (int m = 0; m < 8; m++) {
                        SmallBullet bulletS = new SmallBullet(
                                Touhou_World_Entities.SMALL_BULLET.get(),
                                mob.level()
                        );

                        bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletS.setDeltaMovement(rotatedDir.scale(0.2F + 0.1F*m));
                        bulletS.setColor(0xFF0000);
                        bulletS.rotating(-2F - 0.5F*m, 0.2F + 0.1F*m, 20);
                        bulletS.takeDamageTouhou(!takePlayer);
                        bulletS.takeDamagePlayer(takePlayer);
                        bulletS.setOwner(mob);
                        bulletS.setTemperament("Ka");
                        mob.level().addFreshEntity(bulletS);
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
                partCount = 4;
                cooldown = 40;
                return;
            }
            if (partCount == 4) {
                int n = 64;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    BigBullet bullet = new BigBullet(
                            Touhou_World_Entities.BIG_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(1.0F));
                    bullet.setColor(0xFF0000);
                    bullet.rotating(-3F, 1.0F, 20);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    bullet.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet);
                    for (int m = 0; m < 8; m++) {
                        SmallBullet bulletS = new SmallBullet(
                                Touhou_World_Entities.SMALL_BULLET.get(),
                                mob.level()
                        );

                        bulletS.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bulletS.setDeltaMovement(rotatedDir.scale(0.2F + 0.1F*m));
                        bulletS.setColor(0xFF0000);
                        bulletS.rotating(-2F - 0.2F*m, 0.2F + 0.1F*m, 20);
                        bulletS.takeDamageTouhou(!takePlayer);
                        bulletS.takeDamagePlayer(takePlayer);
                        bulletS.setOwner(mob);
                        bulletS.setTemperament("Ka");
                        mob.level().addFreshEntity(bulletS);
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
                partCount = 1;
                cooldown = 40;
                return;
            }
        }
    }
}