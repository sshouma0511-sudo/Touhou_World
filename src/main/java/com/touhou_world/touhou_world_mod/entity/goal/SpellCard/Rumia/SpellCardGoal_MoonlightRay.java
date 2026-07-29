package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Rumia;

import com.touhou_world.touhou_world_mod.entity.IRumiaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.NormalLaser;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_MoonlightRay extends Goal {
    private final IRumiaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int cooldownL = 0;

    public SpellCardGoal_MoonlightRay(IRumiaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }


    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isMoonlightRayUsed();
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isMoonlightRayUsed();
    }

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").color, 16);
    private static final String temperament_cyan_bullet = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").temperament;

    private static final int color_cyan_laser = Integer.parseInt(SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").color, 16);
    private static final String temperament_cyan_laser = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").temperament;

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
        if (cooldownL > 0) cooldownL--;
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (target != null) {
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
                bullet.setColor(color_cyan_bullet);
                bullet.takeDamageTouhou(!takePlayer);
                bullet.takeDamagePlayer(takePlayer);
                bullet.bulletType("Rumia");
                bullet.setOwner(mob);
                bullet.setTemperament(temperament_cyan_bullet);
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
            if (cooldownL == 0) {
                // --- 追加: 左右60度にレーザーを撃つ ---
                float baseYaw = mob.getYRot();
                float pitch = mob.getXRot();

                // 左60度
                NormalLaser leftLaser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), mob.level());
                leftLaser.setOwner(mob);
                leftLaser.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), baseYaw - 30.0F, pitch);
                leftLaser.setRotation(20.0F, 60);
                leftLaser.setColor(color_cyan_laser);
                leftLaser.takeDamageTouhou(false);
                leftLaser.takeDamageTouhou(!takePlayer);
                leftLaser.takeDamagePlayer(takePlayer);
                mob.level().addFreshEntity(leftLaser);

                // 右60度
                NormalLaser rightLaser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), mob.level());
                rightLaser.setOwner(mob);
                rightLaser.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), baseYaw + 30.0F, pitch);
                leftLaser.setRotation(-20.0F, 60);
                rightLaser.setColor(color_cyan_laser);
                rightLaser.takeDamageTouhou(false);
                rightLaser.takeDamageTouhou(!takePlayer);
                rightLaser.takeDamagePlayer(takePlayer);
                mob.level().addFreshEntity(rightLaser);
                cooldownL = 80;
            }
        }
        cooldown = 5;
    }
}

