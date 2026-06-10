package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya;

// Sakuya の弾幕 AI に必要なクラスを読み込み
import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.KunaiBullet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_Straight extends Goal {

    // Sakuya 本体（能力フラグ straight を持つ）
    private final Sakuya sakuya;

    // 実際に動く Mob（Sakuya は PathfinderMob を継承している）
    private final PathfinderMob mob;

    // 弾幕のクールダウン
    private int cooldown = 0;

    // 弾幕の段階（1〜8）
    private int count = 1;

    public SpellCardGoal_Straight(Sakuya sakuya) {
        this.sakuya = sakuya;
        this.mob = sakuya; // Sakuya 自身を mob として扱う
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は弾幕を継続
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public boolean canUse() {
        // ターゲットが存在し、距離が近すぎず、Sakuya.knife が true のとき発動
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && sakuya.knife;
    }

    @Override
    public void tick() {
        // 毎 tick 実行されるメイン処理
        LivingEntity target = mob.getTarget();

        if (target != null) {
            // ターゲットの方向を見る
            mob.getLookControl().setLookAt(target, 30, 30);

            // 距離が遠い場合は近づく
            double dist = mob.distanceTo(target);
            if (dist > 32.0D) {
                mob.getNavigation().moveTo(target, 1.2D);
            }
        }

        // クールダウン中は何もしない
        if (cooldown > 0) {
            cooldown--;
            return;
        }

        // ここから弾幕処理
        if (target != null) {

            // count == 1：最初の大弾（StraightBullet）を大量にばら撒く
            if (count == 1) {
                int n = 32; // 球状に配置する弾の数
                double goldenAngle = Math.PI * (3 - Math.sqrt(5)); // 黄金角（球面配置用）

                for (int a = 0; a < 7; a++) { // 速度違いの7層
                    for (int i = 0; i < n; i++) {

                        // 球面座標の計算
                        double y = 1 - (i / (double) (n - 1)) * 2;
                        double radius = Math.sqrt(1 - y * y);
                        double theta = goldenAngle * i;

                        double x = Math.cos(theta) * radius;
                        double z = Math.sin(theta) * radius;

                        // 方向ベクトル
                        Vec3 dir = new Vec3(x, y, z);

                        // Sakuya の向きに合わせて回転
                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-mob.getYRot()))
                                .xRot((float) Math.toRadians(-mob.getXRot()));

                        // 大弾（StraightBullet）生成
                        KnifeBullet bullet = new KnifeBullet(
                                Touhou_World_Entities.KNIFE_BULLET.get(),
                                mob.level()
                        );

                        // 発射位置を Sakuya の目の高さに設定
                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());

                        // 速度設定（a によって速度が変わる）
                        bullet.setDeltaMovement(rotatedDir.scale(0.5 + 0.1 * a));

                        bullet.setColor(0x00FFFF); // 水色
                        bullet.takeDamageTouhou(false);
                        bullet.bulletType("Sakuya"); // ← Sakuya 弾
                        bullet.setOwner(mob);
                        bullet.setTemperament("Mu");

                        // ワールドに出現
                        mob.level().addFreshEntity(bullet);
                    }
                }
                for (int dirIndex = 0; dirIndex < 16; dirIndex++) {

                    double baseAngle = dirIndex * 22.5; // 16方向（22.5°刻み）

                    // 角度ずらし（5発）±1.5°
                    double[] offsets = {-1.5, -0.75, 0, 0.75, 1.5};

                    for (double off : offsets) {

                        double angle = Math.toRadians(baseAngle + off);

                        double x = Math.cos(angle);
                        double z = Math.sin(angle);

                        Vec3 dir = new Vec3(x, 0, z).normalize().scale(0.6);

                        KunaiBullet bullet = new KunaiBullet(
                                Touhou_World_Entities.KUNAI_BULLET.get(),
                                mob.level()
                        );

                        bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                        bullet.setDeltaMovement(dir);
                        bullet.setColor(0x00FFFF);
                        bullet.takeDamageTouhou(false);
                        bullet.bulletType("Sakuya");
                        bullet.setOwner(mob);
                        bullet.setTemperament("Mu");

                        mob.level().addFreshEntity(bullet);
                    }
                }

                count++;
                cooldown = 8; // 次の弾幕までの待ち時間
                count=1;
            }


        }
    }

    // SmallBullet を球状にばら撒く共通処理
    private void shootSmallSphere(int color, String temperament) {
        int n = 32;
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

            KnifeBullet bullet = new KnifeBullet(
                    Touhou_World_Entities.KNIFE_BULLET.get(),
                    mob.level()
            );

            bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
            bullet.setDeltaMovement(rotatedDir.scale(0.5));
            bullet.setColor(color);
            bullet.takeDamageTouhou(false);
            bullet.bulletType("Sakuya");
            bullet.setOwner(mob);
            bullet.setTemperament(temperament);

            mob.level().addFreshEntity(bullet);
        }

        count++;
        cooldown = 1;
    }

}
