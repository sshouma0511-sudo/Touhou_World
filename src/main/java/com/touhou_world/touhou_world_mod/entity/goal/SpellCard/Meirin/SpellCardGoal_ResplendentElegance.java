package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Meirin;

import com.touhou_world.touhou_world_mod.entity.IMeirinSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Meirin;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.CrystalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class SpellCardGoal_ResplendentElegance extends Goal {
    private final IMeirinSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 20;
    private int count = 1;
    private int partCount = 1;

    public SpellCardGoal_ResplendentElegance(IMeirinSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isResplendentEleganceUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D  && user.isResplendentEleganceUsed();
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
        }
        if (target != null) {
            int groups = 48;
            for (int i = 0; i < 6; i++) {
                double theta1 = (Math.PI * 2 / groups) * (count + i * 3);
                double theta2 = (Math.PI*2/groups*(-count-1)) + (Math.PI/3*i);

                double x1 = Math.cos(theta1);
                double z1 = Math.sin(theta1);
                double x2 = Math.cos(theta2);
                double z2 = Math.sin(theta2);

                for (int m = -1; m < 2; m++) {
                    double y = Math.sin(Math.PI * 2 / groups *count*m);

                    Vec3 dir1 = new Vec3(x1, y, z1);
                    Vec3 dir2 = new Vec3(x2, y, z2);

                    Vec3 rotatedDir1 = dir1
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    CrystalBullet bullet1 = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            mob.level()
                    );
                    CrystalBullet bullet2 = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            mob.level()
                    );

                    bullet1.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet1.setDeltaMovement(rotatedDir1.scale(1.0F));
                    bullet1.setColor(0xFFFF00);
                    bullet1.takeDamageTouhou(!takePlayer);
                    bullet1.takeDamagePlayer(takePlayer);
                    bullet1.setOwner(mob);
                    bullet1.setTemperament("Kin");
                    mob.level().addFreshEntity(bullet1);

                    bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(1.0F));
                    bullet2.setColor(0xFFFF00);
                    bullet2.takeDamageTouhou(!takePlayer);
                    bullet2.takeDamagePlayer(takePlayer);
                    bullet2.setOwner(mob);
                    bullet2.setTemperament("Kin");
                    mob.level().addFreshEntity(bullet2);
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
            count++;
            if (cooldown <= 0) {
                int n = 256;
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

                    CrystalBullet bullet = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5F));
                    bullet.setColor(0xFF0000);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.setOwner(mob);
                    bullet.setTemperament("Ka");
                    mob.level().addFreshEntity(bullet);
                }
                cooldown = 20;
            }
        }
    }
}