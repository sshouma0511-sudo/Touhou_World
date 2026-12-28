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

public class SpellCardGoal_KagomeKagome extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    private Vec3 targetPos;
    private float mobRX;
    private float mobRY;

    public SpellCardGoal_KagomeKagome(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isKagomeKagomeUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isKagomeKagomeUsed();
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
                targetPos = new Vec3(target.getX(), target.getY(), target.getZ());
                partCount = 2;
                mobRX = mob.getXRot();
                mobRY = mob.getYRot();
                return;
            }
            if (partCount == 2) {
                //8~-8
                //6, 2, -2, -6
                Vec3[] dirs = {
                        //X
                        new Vec3(-8 + count, -2, 2),
                        new Vec3(8 - count, 2, 2),
                        new Vec3(-8 + count, 2, -2),
                        new Vec3(8 - count, -2, -2),

                        new Vec3(-8 + count, -2, 6),
                        new Vec3(8 - count, 2, 6),
                        new Vec3(-8 + count, 2, -6),
                        new Vec3(8 - count, -2, -6),

                        new Vec3(-8 + count, -6, 2),
                        new Vec3(8 - count, 6, 2),
                        new Vec3(-8 + count, 6, -2),
                        new Vec3(8 - count, -6, -2),

                        new Vec3(-8 + count, -6, 6),
                        new Vec3(8 - count, 6, 6),
                        new Vec3(-8 + count, 6, -6),
                        new Vec3(8 - count, -6, -6),
                        //Z
                        new Vec3(-2, -2, 8 - count),
                        new Vec3(2, 2, -8 + count),
                        new Vec3(-2, 2, 8 - count),
                        new Vec3(2, -2, -8 + count),

                        new Vec3(-6, -2, 8 - count),
                        new Vec3(6, 2, -8 + count),
                        new Vec3(-6, 2, 8 - count),
                        new Vec3(6, -2, -8 + count),

                        new Vec3(-2, -6, 8 - count),
                        new Vec3(2, 6, -8 + count),
                        new Vec3(-2, 6, 8 - count),
                        new Vec3(2, -6, -8 + count),

                        new Vec3(-6, -6, 8 - count),
                        new Vec3(6, 6, -8 + count),
                        new Vec3(-6, 6, 8 - count),
                        new Vec3(6, -6, -8 + count),
                        //Y
                        new Vec3(-2, 8 - count, 2),
                        new Vec3(2, -8 + count, 2),
                        new Vec3(-2, 8 - count, -2),
                        new Vec3(2, -8 + count, -2),

                        new Vec3(-6, 8 - count, 2),
                        new Vec3(6, -8 + count, 2),
                        new Vec3(-6, 8 - count, -2),
                        new Vec3(6, -8 + count, -2),

                        new Vec3(-2, 8 - count, 6),
                        new Vec3(2, -8 + count, 6),
                        new Vec3(-2, 8 - count, -6),
                        new Vec3(2, -8 + count, -6),

                        new Vec3(-6, 8 - count, 6),
                        new Vec3(6, -8 + count, 6),
                        new Vec3(-6, 8 - count, -6),
                        new Vec3(6, -8 + count, -6)
                };
                for (Vec3 dir : dirs) {
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mobRX))
                            .xRot((float) Math.toRadians(-mobRY));

                    Vec3 spawnPos = targetPos.add(rotatedDir);

                    AuraBullet bullet = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), mob.level());
                    bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mobRX, mobRY);
                    bullet.setDeltaMovement(rotatedDir.scale(0));
                    bullet.setLiveTime(200);
                    bullet.setColor(0x00FF00);
                    bullet.setTemperament("Mu");
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    mob.level().addFreshEntity(bullet);
                }
                if (count < 17) {
                    count++;
                }else {
                    count = 0;
                    cooldown = 10;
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
                for (int i = 0; i < 3; i++) {
                    for (int l = 0; l < 3; l++) {
                        double y = -0.5 + l*0.5;
                        double x = Math.cos(Math.PI / 5 * (i+1));
                        double z = Math.sin(Math.PI / 5 * (i+1));

                        Vec3 dir = new Vec3(x, y, z);
                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));
                        for (int m = 0; m < 10; m++) {
                            BigBullet bullet = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), mob.level());
                            bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                            bullet.setDeltaMovement(rotatedDir.scale(0.3));
                            bullet.setColor(0xFFFF00);
                            bullet.setTemperament("Kin");
                            bullet.takeDamageTouhou(!takePlayer);
                            bullet.takeDamagePlayer(takePlayer);
                            bullet.setOwner(mob);
                            mob.level().addFreshEntity(bullet);
                        }
                    }
                }
                if (count < 3) {
                    count++;
                    cooldown = 10;
                }else {
                    count = 0;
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
            }
        }
    }
}