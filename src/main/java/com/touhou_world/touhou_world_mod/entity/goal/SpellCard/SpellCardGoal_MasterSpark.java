package com.touhou_world.touhou_world_mod.entity.goal.SpellCard;

import com.touhou_world.touhou_world_mod.entity.NormalLaser;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.boss.Marisa;
import com.touhou_world.touhou_world_mod.entity.boss.Sakuya;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_MasterSpark extends Goal {

    private final Marisa mmarisa;
    private final PathfinderMob mob;

    private int cooldown = 0;
    private int cooldownL = 0;
    private int count = 1;

    public SpellCardGoal_MasterSpark(Marisa mmarisa) {
        this.mmarisa = mmarisa;
        this.mob = mmarisa;
    }

    @Override
    public boolean canContinueToUse() {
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

        float baseYaw = mob.getYRot();
        float pitch = mob.getXRot();

        if (target != null) {
            mob.getLookControl().setLookAt(target, 30, 30);

            double dist = mob.distanceTo(target);
            if (dist > 32.0D) {
                mob.getNavigation().moveTo(target, 1.2D);
            }
        }

        if (cooldownL > 0) {
            cooldownL--;
        }
        if (cooldown > 0) {
            cooldown--;
            return;
        }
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

            SmallBullet bullet = new SmallBullet(
                    Touhou_World_Entities.SMALL_BULLET.get(),
                    mob.level()
            );

            bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
            bullet.setDeltaMovement(rotatedDir.scale(1.0));
            bullet.setOwner(mob);
            bullet.setColor(0xFFFF00);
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
        cooldown = 10;
        if (cooldownL > 0) return;
        NormalLaser laser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), mob.level());
        laser.setOwner(mob);
        laser.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), baseYaw, pitch);
        laser.focusLaser(20);
        laser.setLiveTime(200);
        laser.setColor(0xFFFF00);
        mob.level().addFreshEntity(laser);
        cooldownL = 300;
    }
}
