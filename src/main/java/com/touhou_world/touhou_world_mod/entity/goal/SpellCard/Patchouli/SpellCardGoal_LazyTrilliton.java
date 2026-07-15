package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Patchouli;

import com.touhou_world.touhou_world_mod.entity.IPatchouliSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.NormalLaser;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_LazyTrilliton extends Goal {
    private final IPatchouliSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_LazyTrilliton(IPatchouliSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isLazyTrillitonUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D  && user.isLazyTrillitonUsed();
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
                for (int i = 0; i < 5; i++) {
                    for (int m = 0; m < 5; m++) {
                        double y = (double) i / 2 - 1;

                        double x = Math.cos(Math.PI / 5 * m);
                        double z = Math.sin(Math.PI / 5 * m);

                        Vec3 dir = new Vec3(x, y, z);

                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        AuraBullet bullet = new AuraBullet(
                                Touhou_World_Entities.AURA_BULLET.get(),
                                mob.level()
                        );

                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(0.5));
                        bullet.setColor(0xFFFF00);
                        bullet.takeDamageTouhou(!takePlayer);
                        bullet.takeDamagePlayer(takePlayer);
                        bullet.setOwner(mob);
                        float ramRotM2 = (float)(Math.random() * 360.0);
                        bullet.moveStopMove(20, 10, 0xFFFF00, 100, 0.5F, ramRotM2);
                        bullet.setTemperament("Do");
                        mob.level().addFreshEntity(bullet);
                    }
                }
                cooldown = 2;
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