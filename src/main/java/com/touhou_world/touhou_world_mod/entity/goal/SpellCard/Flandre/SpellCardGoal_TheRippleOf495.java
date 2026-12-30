package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SpecialLaser;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class SpellCardGoal_TheRippleOf495 extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    private final Random RAND = new Random();

    public SpellCardGoal_TheRippleOf495(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isTheRippleOf495Used();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isTheRippleOf495Used();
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
            int n = 128;
            double goldenAngle = Math.PI * (3 - Math.sqrt(5));
            Vec3 spawnPos = mob.position().add(new Vec3(-5+RAND.nextFloat(11), -5+RAND.nextFloat(11), -5+RAND.nextFloat(11)));
            if (count == 0) spawnPos = mob.position();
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

                RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), mob.level());
                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.3));
                bullet.setColor(0x0000FF);
                bullet.setTemperament("Mu");
                bullet.takeDamageTouhou(!takePlayer);
                bullet.takeDamagePlayer(takePlayer);
                bullet.setOwner(mob);
                mob.level().addFreshEntity(bullet);
            }
            cooldown = Math.max(5, 40-count*4);
            count++;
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