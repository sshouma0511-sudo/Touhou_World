package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_AndThenThereWereNone_Clone extends Goal {
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    private LivingEntity oneTarget;

    public SpellCardGoal_AndThenThereWereNone_Clone( PathfinderMob mob, boolean takePlayer) {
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
        if (target != null && target.isAlive()) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-mob.getYRot()))
                        .xRot((float) Math.toRadians(-mob.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
                bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(0x0000FF);
                bullet.setTemperament("Mu");
                bullet.takeDamageTouhou(!takePlayer);
                bullet.takeDamagePlayer(takePlayer);
                bullet.setOwner(mob);
                mob.level().addFreshEntity(bullet);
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