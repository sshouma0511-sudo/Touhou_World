package com.touhou_world.touhou_world_mod.entity.goal;

import com.touhou_world.touhou_world_mod.entity.Rumia;
import com.touhou_world.touhou_world_mod.entity.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;

public class ShootBulletGoal extends Goal {
    private final PathfinderMob mob;
    private final double range;
    private final double rangemin;
    private final int cooldownTicks;
    private final int bulletColor;

    private int cooldown;

    public ShootBulletGoal(PathfinderMob mob, double rangemin, double rangeMax, int cooldownTicks, int bulletColor) {
        this.mob = mob;
        this.range = rangeMax;
        this.rangemin = rangemin;
        this.cooldownTicks = cooldownTicks;
        this.bulletColor = bulletColor;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        if (tgt == null || !tgt.isAlive()) return false;
        // 射程内かつ射線が通っている場合のみ開始
        double dist = mob.distanceTo(tgt);
        return dist > rangemin && dist <= range && mob.hasLineOfSight(tgt);
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity tgt = mob.getTarget();
        return isValidTarget(tgt) && inRange(tgt) && mob.hasLineOfSight(tgt);
    }

    @Override
    public void start() {
        cooldown = 0;
    }

    @Override
    public void tick() {
        LivingEntity tgt = mob.getTarget();
        if (tgt == null || !tgt.isAlive()) return;

        mob.getLookControl().setLookAt(tgt, 30.0F, 30.0F);

        if (cooldown > 0) {
            cooldown--;
            return; // クールダウン中は撃たない
        }

        if (!mob.hasLineOfSight(tgt)) {
            return; // 射線が通っていないなら撃たない
        }

        if (!mob.level().isClientSide) {
            Vec3 look = new Vec3(
                    tgt.getX() - mob.getX(),
                    tgt.getEyeY() - mob.getEyeY(),
                    tgt.getZ() - mob.getZ()
            ).normalize();



            double offset = 1.0;
            SmallBullet bulletLeft = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
            bulletLeft.moveTo(mob.getX() + look.x * offset, mob.getEyeY() + look.y * offset, mob.getZ() + look.z * offset, mob.getYRot() - 15.0F, mob.getXRot());
            bulletLeft.setDeltaMovement(look.yRot((float)Math.toRadians(-15)).scale(2.0));
            bulletLeft.setColor(bulletColor);
            bulletLeft.takeDamageTouhou(false);
            bulletLeft.setOwner(mob);
            mob.level().addFreshEntity(bulletLeft);
            SmallBullet bulletCenter = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
            bulletCenter.moveTo(mob.getX() + look.x * offset, mob.getEyeY() + look.y * offset, mob.getZ() + look.z * offset, mob.getYRot(), mob.getXRot());
            bulletCenter.setDeltaMovement(look.scale(2.0));
            bulletCenter.setColor(bulletColor);
            bulletCenter.takeDamageTouhou(false);
            bulletCenter.setOwner(mob);
            mob.level().addFreshEntity(bulletCenter);
            SmallBullet bulletRight = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
            bulletRight.moveTo(mob.getX() + look.x * offset, mob.getEyeY() + look.y * offset, mob.getZ() + look.z * offset, mob.getYRot() + 15.0F, mob.getXRot());
            bulletRight.setDeltaMovement(look.yRot((float)Math.toRadians(15)).scale(2.0));
            bulletRight.setColor(bulletColor);
            bulletRight.takeDamageTouhou(false);
            bulletRight.setOwner(mob);
            mob.level().addFreshEntity(bulletRight);

            mob.level().playSound(
                    null,
                    mob.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    0.5F,
                    1.0F
            );
        }

        cooldown = cooldownTicks;
    }

    private boolean isValidTarget(LivingEntity tgt) {
        if (tgt == null || !tgt.isAlive()) return false;
        // クリエ/スペクテイターは撃たない
        if (tgt instanceof Player p) {
            if (p.isCreative() || p.isSpectator()) return false;
        }
        return true;
    }

    private boolean inRange(LivingEntity tgt) {
        return mob.distanceTo(tgt) <= range;
    }
}