package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Remilia;

import com.touhou_world.touhou_world_mod.entity.IRemiliaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.*;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_StarOfDavid extends Goal {
    private final IRemiliaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_StarOfDavid(IRemiliaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isStarOfDavidUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isStarOfDavidUsed();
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
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));

                for (int i = 0; i < 256; i++) {
                    double y = 1 - (i / (double)(256 - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta) * radius;
                    double z = Math.sin(theta) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float)Math.toRadians(-mob.getYRot()))
                            .xRot((float)Math.toRadians(-mob.getXRot()));

                    SmallBullet bullet = new SmallBullet(
                            Touhou_World_Entities.SMALL_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(1.0));
                    bullet.setColor(0x0000FF);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    mob.level().addFreshEntity(bullet);
                }
                for (int n = 0; n < 16; n++) {
                    float baseYaw = mob.getYRot() + (float) 180 /8*n;

                    SpecialLaser laser1 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                    laser1.setOwner(mob);
                    laser1.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), baseYaw, 30);
                    laser1.setLength(10);
                    laser1.setColor(0xFF0000);
                    laser1.takeDamageTouhou(!takePlayer);
                    laser1.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(laser1);

                    SpecialLaser laser2 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                    laser2.setOwner(mob);
                    laser2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), baseYaw, -30);
                    laser2.setLength(10);
                    laser2.setColor(0xFF0000);
                    laser2.takeDamageTouhou(!takePlayer);
                    laser2.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(laser2);

                    if (n%2 == 0) {
                        SpecialLaser laser3 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                        laser3.setOwner(mob);
                        laser3.moveTo(mob.getX() + 5*Math.cos(n), mob.getEyeY() + 5*Math.sin(30) , mob.getZ() + 5*Math.sin(n), baseYaw+30, 30);
                        laser3.setLength(5);
                        laser3.setColor(0xFF0000);
                        laser3.takeDamageTouhou(!takePlayer);
                        laser3.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(laser3);
                        SpecialLaser laser4 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                        laser4.setOwner(mob);
                        laser4.moveTo(mob.getX() + 5*Math.cos(n), mob.getEyeY() - 5*Math.sin(30) , mob.getZ() + 5*Math.sin(n), baseYaw+30, -30);
                        laser4.setLength(5);
                        laser4.setColor(0xFF0000);
                        laser4.takeDamageTouhou(!takePlayer);
                        laser4.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(laser4);
                    }else {
                        SpecialLaser laser3 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                        laser3.setOwner(mob);
                        laser3.moveTo(mob.getX() + 5*Math.cos(n), mob.getEyeY() + 5*Math.sin(30) , mob.getZ() + 5*Math.sin(n), baseYaw-30, 30);
                        laser3.setLength(5);
                        laser3.setColor(0xFF0000);
                        laser3.takeDamageTouhou(!takePlayer);
                        laser3.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(laser3);
                        SpecialLaser laser4 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                        laser4.setOwner(mob);
                        laser4.moveTo(mob.getX() + 5*Math.cos(n), mob.getEyeY() - 5*Math.sin(30) , mob.getZ() + 5*Math.sin(n), baseYaw-30, -30);
                        laser4.setLength(5);
                        laser4.setColor(0xFF0000);
                        laser4.takeDamageTouhou(!takePlayer);
                        laser4.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(laser4);
                    }
                    if (n%2 == 0) {
                        SpecialLaser laser3 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                        laser3.setOwner(mob);
                        laser3.moveTo(mob.getX() + 10*Math.cos(n), mob.getEyeY() + 10*Math.sin(30) , mob.getZ() + 10*Math.sin(n), baseYaw+30, 30);
                        laser3.setLength(20);
                        laser3.setColor(0xFF0000);
                        laser3.takeDamageTouhou(!takePlayer);
                        laser3.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(laser3);
                        SpecialLaser laser4 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                        laser4.setOwner(mob);
                        laser4.moveTo(mob.getX() + 10*Math.cos(n), mob.getEyeY() - 10*Math.sin(30) , mob.getZ() + 10*Math.sin(n), baseYaw+30, -30);
                        laser4.setLength(20);
                        laser4.setColor(0xFF0000);
                        laser4.takeDamageTouhou(!takePlayer);
                        laser4.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(laser4);
                    }else {
                        SpecialLaser laser3 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                        laser3.setOwner(mob);
                        laser3.moveTo(mob.getX() + 10*Math.cos(n), mob.getEyeY() + 5*Math.sin(30) , mob.getZ() + 5*Math.sin(n), baseYaw-30, 30);
                        laser3.setLength(20);
                        laser3.setColor(0xFF0000);
                        laser3.takeDamageTouhou(!takePlayer);
                        laser3.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(laser3);
                        SpecialLaser laser4 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), mob.level());
                        laser4.setOwner(mob);
                        laser4.moveTo(mob.getX() + 10*Math.cos(n), mob.getEyeY() - 10*Math.sin(30) , mob.getZ() + 10*Math.sin(n), baseYaw-30, -30);
                        laser4.setLength(20);
                        laser4.setColor(0xFF0000);
                        laser4.takeDamageTouhou(!takePlayer);
                        laser4.takeDamagePlayer(takePlayer);
                        mob.level().addFreshEntity(laser4);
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
                cooldown = 60;
                return;
            }
        }
    }
}