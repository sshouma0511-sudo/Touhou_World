package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_FourOfAKind_Clone2 extends Goal {
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_FourOfAKind_Clone2(PathfinderMob mob, boolean takePlayer) {
        this.mob = mob;
        this.takePlayer = takePlayer;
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
        return tgt != null && mob.distanceTo(tgt) > 2.0D;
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
                    RiceBullet bullet = new RiceBullet(
                            Touhou_World_Entities.RICE_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.4));
                    bullet.setColor(0xFF0000);
                    bullet.setTemperament("Mu");
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    mob.level().addFreshEntity(bullet);
                }
                if (count < 12) {
                    cooldown = 10;
                    count ++;
                }else {
                    cooldown = 20;
                    count = 0;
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
                for (int i = 0; i < 7; i++) {
                    for (int l = 0; l < 3; l++) {
                        double y = -1 + l;
                        double x = Math.cos(Math.PI / 8 * (i + 1));
                        double z = Math.sin(Math.PI / 8 * (i + 1));

                        Vec3 dir = new Vec3(x, y, z);
                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        for (int m = 0; m < 5; m++) {
                            NormalBullet bullet = new NormalBullet(Touhou_World_Entities.NORMAL_BULLET.get(), mob.level());
                            bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(rotatedDir.scale(0.2 + 0.2 * m));
                            bullet.setColor(0x00FF00);
                            bullet.setTemperament("Moku");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                cooldown = 20;
                partCount = 1;
            }
        }
    }
}