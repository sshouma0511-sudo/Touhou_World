package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Meirin;

import com.touhou_world.touhou_world_mod.entity.IMeirinSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Meirin;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.CrystalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.KunaiBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class SpellCardGoal_Shot4 extends Goal {
    private final IMeirinSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 20;
    private int count = 1;
    private int partCount = 1;

    private final Random RAND = new Random();

    public SpellCardGoal_Shot4(IMeirinSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isShot4Used();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isShot4Used();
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
                int n = 64;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));
                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta + Math.PI / 18) * radius;
                    double z = Math.sin(theta + Math.PI / 18) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    for (int m = 0; m < 6; m++) {
                        KunaiBullet bullet = new KunaiBullet(
                                Touhou_World_Entities.KUNAI_BULLET.get(),
                                mob.level()
                        );

                        float speed = 0.5F + 0.1F * m;
                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(speed));
                        bullet.moveStopMove(10, 5, 100, 1.0F, -mob.getYRot() + 150);
                        bullet.setColor(0x0000FF);
                        bullet.takeDamageTouhou(!takePlayer);
                        bullet.takeDamagePlayer(takePlayer);
                        bullet.setOwner(mob);
                        bullet.setTemperament("Sui");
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
                cooldown = 20;
                partCount = 2;
                return;
            }
            if (partCount == 2) {
                int n = 64;
                double goldenAngle = Math.PI * (3 - Math.sqrt(5));
                for (int i = 0; i < n; i++) {
                    double y = 1 - (i / (double) (n - 1)) * 2;
                    double radius = Math.sqrt(1 - y * y);
                    double theta = goldenAngle * i;

                    double x = Math.cos(theta + Math.PI / 18) * radius;
                    double z = Math.sin(theta + Math.PI / 18) * radius;

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    for (int m = 0; m < 6; m++) {
                        KunaiBullet bullet = new KunaiBullet(
                                Touhou_World_Entities.KUNAI_BULLET.get(),
                                mob.level()
                        );

                        float speed = 0.5F + 0.1F * m;
                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(speed));
                        bullet.moveStopMove(10, 5, 100, 1.0F, -mob.getYRot() - 150);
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
                cooldown = 20;
                partCount = 3;
                return;
            }
        }
        if (partCount == 3) {
            int n = 16;

            for (int i = 0; i < n; i++) {

                // ランダムな横方向
                double x = RAND.nextFloat(19) - 9;
                double z = RAND.nextFloat(19) - 9;

                // ★ 下向きに落とす
                double y = RAND.nextFloat(3); // ← これが重要（下方向）

                Vec3 dir = new Vec3(0, -90, 0).normalize(); // 方向を正規化

                CrystalBullet bullet = new CrystalBullet(
                        Touhou_World_Entities.CRYSTAL_BULLET.get(),
                        mob.level()
                );

                float speed = 0.5F;

                // ★ 弾の初期位置は上に置く
                bullet.moveTo(
                        mob.getX() + x,
                        mob.getEyeY() + 8 + y, // ← 上から降らせる
                        mob.getZ() + z,
                        mob.getYRot(),
                        mob.getXRot()
                );

                bullet.setDeltaMovement(dir.scale(speed));
                bullet.setColor(0x0000FF);
                bullet.takeDamageTouhou(!takePlayer);
                bullet.takeDamagePlayer(takePlayer);
                bullet.setOwner(mob);
                bullet.setTemperament("Mu");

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

            cooldown = 20;
            partCount = 1;
            return;

        }
    }
}
