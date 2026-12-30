package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Cirno;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_PerfectFreeze extends Goal {
    private final ICirnoSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;

    public SpellCardGoal_PerfectFreeze(ICirnoSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isPerfectFreezeUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isPerfectFreezeUsed();
    }

    private int bulletCount = 1;
    private int cooldown2 = 0;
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
        }
        if (cooldown2 > 0) {
            cooldown2 --;
            return;
        }
        if (cooldown <= 0 && bulletCount < 30) {
            float ramRotX = (float)(Math.random() * 45.0);
            float ramRotY = (float)(Math.random() * 45.0);
            if (target != null && target.isAlive()) {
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
                            .yRot((float) Math.toRadians(-mob.getYRot() + ramRotX))
                            .xRot((float) Math.toRadians(-mob.getXRot() + ramRotY));

                    AuraBullet bullet = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(1.0));
                    int color;
                        color = 0x0016FF; //Blue
                    bullet.setTemperament("Sui");
                    if (bulletCount % 2 == 0) {
                        color = 0xFF0000; //Red
                        bullet.setTemperament("Ka");
                    }
                    if (bulletCount % 3 == 0) {
                        color = 0x02DD00; //Green
                        bullet.setTemperament("Moku");
                    }
                    if (bulletCount % 4 == 0) {
                        color = 0xFFFB00; //Yellow
                        bullet.setTemperament("Niti");
                    }
                    if (bulletCount % 5 == 0) {
                        color = 0xFFD000; //Orange
                        bullet.setTemperament("Do");
                    }
                    bullet.setColor(color);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    float ramRotM2 = (float)(Math.random() * 360.0);
                    bullet.moveStopMove((35 - bulletCount) * 2, 20, 0xDBDEE0, 100, 0.5F, ramRotM2);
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
            }
            cooldown = 2;
            bulletCount ++;
        }
        if (bulletCount >= 30) {
            cooldown2 = 60;
            bulletCount = 1;
        }
    }
}

