package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Patchouli;

import com.touhou_world.touhou_world_mod.entity.IPatchouliSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.IRumiaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.NormalLaser;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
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
    private final IPatchouliSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_Shot1(IPatchouliSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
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
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isShot1Used();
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
                float baseYaw = mob.getYRot();
                float pitch = mob.getXRot();
                for (int i = 0; i < 4; i++) {
                    NormalLaser laser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), mob.level());
                    laser.setOwner(mob);
                    laser.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), baseYaw + 90.0F*i, pitch);
                    laser.setRotation(90.0F, 60);
                    laser.setColor(0x0000FF);
                    laser.takeDamageTouhou(false);
                    laser.takeDamageTouhou(!takePlayer);
                    laser.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(laser);
                }

                cooldown = 20;
                partCount++;
                return;
            }
            if (partCount == 2) {
                float baseYaw = mob.getYRot();
                float pitch = mob.getXRot();
                for (int i = 0; i < 4; i++) {
                    NormalLaser laser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), mob.level());
                    laser.setOwner(mob);
                    laser.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), baseYaw + 90.0F*i, pitch);
                    laser.setRotation(-90.0F, 60);
                    laser.setColor(0x0000FF);
                    laser.takeDamageTouhou(false);
                    laser.takeDamageTouhou(!takePlayer);
                    laser.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(laser);
                }

                cooldown = 60;
                partCount++;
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
                    for (int m = 0; m < 4; m++) {
                        SmallBullet bullet = new SmallBullet(
                                Touhou_World_Entities.SMALL_BULLET.get(),
                                mob.level()
                        );

                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(0.5F + 0.25F*m));
                        bullet.setColor(0xFF0000);
                        bullet.takeDamageTouhou(!takePlayer);
                        bullet.takeDamagePlayer(takePlayer);
                        bullet.setOwner(mob);
                        bullet.setTemperament("Ka");
                        mob.level().addFreshEntity(bullet);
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
                cooldown = 10;
                count++;
                if (count >= 5) {
                    count = 0;
                    partCount = 1;
                    cooldown = 20;
                }
            }
        }
    }
}
