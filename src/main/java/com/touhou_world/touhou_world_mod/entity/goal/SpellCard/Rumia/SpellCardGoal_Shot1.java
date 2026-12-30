package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Rumia;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Shot1 extends Goal {
    private final IRumiaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_Shot1(IRumiaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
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
        return tgt != null && mob.distanceTo(tgt) > 2.0D  && user.isShot1Used();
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
                for (int i = 0; i < 8; i++) {
                    double y = 0;

                    double x = 0;
                    double z = 1;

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
                    bullet.setDeltaMovement(rotatedDir.scale(0.5 + 0.1*i));
                    bullet.setColor(0xFF0000);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet);
                }
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                if (count >= 8) {
                    partCount = 2;
                    count = 0;
                    cooldown = 20;
                }else {
                    count ++;
                    cooldown ++;
                }
            }else if (partCount == 2) {
                for (int i = 0; i < 10; i++) {
                    double y = 0;

                    double x = Math.cos(Math.PI / 2 - Math.PI / 18);
                    double z = Math.sin(Math.PI / 2 - Math.PI / 18);
                    double x2 = Math.cos(Math.PI / 2);
                    double z2 = Math.sin(Math.PI / 2);
                    double x3 = Math.cos(Math.PI / 2 + Math.PI / 18);
                    double z3 = Math.sin(Math.PI / 2 + Math.PI / 18);

                    Vec3 dir = new Vec3(x, y, z);
                    Vec3 dir2 = new Vec3(x2, y, z2);
                    Vec3 dir3 = new Vec3(x3, y, z3);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    Vec3 rotatedDir3 = dir3
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    RiceBullet bullet = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            mob.level()
                    );
                    RiceBullet bullet2 = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            mob.level()
                    );
                    RiceBullet bullet3 = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5 + 0.1*i));
                    bullet.setColor(0xFF0000);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet);

                    bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.5 + 0.1*i));
                    bullet2.setColor(0xFF0000);
                    bullet2.takeDamageTouhou(!takePlayer);
                    bullet2.takeDamagePlayer(takePlayer);
                    bullet2.bulletType("Rumia");
                    bullet2.setOwner(mob);
                    bullet2.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet2);

                    bullet3.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet3.setDeltaMovement(rotatedDir3.scale(0.5 + 0.1*i));
                    bullet3.setColor(0xFF0000);
                    bullet3.takeDamageTouhou(!takePlayer);
                    bullet3.takeDamagePlayer(takePlayer);
                    bullet3.bulletType("Rumia");
                    bullet3.setOwner(mob);
                    bullet3.setTemperament("Getu");
                    mob.level().addFreshEntity(bullet3);

                    int n = 64;
                    double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                    for (int i4 = 0; i4 < n; i4++) {
                        double y4 = 1 - (i4 / (double)(n - 1)) * 2;
                        double radius = Math.sqrt(1 - y4 * y4);
                        double theta = goldenAngle * i4;

                        double x4 = Math.cos(theta) * radius;
                        double z4 = Math.sin(theta) * radius;

                        Vec3 dir4 = new Vec3(x4, y4, z4);

                        // Rumiaの向きに合わせて回転
                        Vec3 rotatedDir4 = dir4
                                .yRot((float)Math.toRadians(-mob.getYRot()))
                                .xRot((float)Math.toRadians(-mob.getXRot()));

                        AuraBullet bullet4 = new AuraBullet(
                                Touhou_World_Entities.AURA_BULLET.get(),
                                mob.level()
                        );

                        bullet4.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet4.setDeltaMovement(rotatedDir4.scale(1.0));
                        bullet4.setColor(0x4B00FF);
                        bullet4.takeDamageTouhou(!takePlayer);
                        bullet4.takeDamagePlayer(takePlayer);
                        bullet4.bulletType("Rumia");
                        bullet4.setOwner(mob);
                        bullet4.setTemperament("Mu");
                        mob.level().addFreshEntity(bullet4);
                    }

                    partCount = 1;
                    cooldown = 20;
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
