package com.touhou_world.touhou_world_mod.entity.maid;

import com.touhou_world.touhou_world_mod.entity.goal.ShootBulletGoal;
import com.touhou_world.touhou_world_mod.spawn.TouhouSpawnRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;

public class MaidBattle extends Monster {

    public MaidBattle(EntityType<? extends Monster> type, Level world) {
        super(type, world);
        this.moveControl = new FlyingMoveControl(this, 10, false);
    }

    // ================================
    // ★ ステータス（戦闘特化）
    // ================================
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 240.0D)          // HP強化
                .add(Attributes.MOVEMENT_SPEED, 0.35D)      // 移動速度UP
                .add(Attributes.ATTACK_DAMAGE, 15.0D)       // ★ 近接攻撃力15
                .add(Attributes.FOLLOW_RANGE, 40.0D)        // 索敵範囲
                .add(Attributes.ARMOR, 4.0D)                // 軽装甲
                .add(Attributes.FLYING_SPEED, 4.0D);        // 飛行速度UP
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false; // ★ 敵キャラなのでデスポーンする
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType spawnType) {
        if (!(level instanceof ServerLevelAccessor serverLevel)) return false;
        return TouhouSpawnRules.fairyDaytimeRule(
                this.getType(),
                serverLevel,
                spawnType,
                this.blockPosition(),
                serverLevel.getRandom()
        );
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource source) {
        return false; // 飛行なので落下ダメージ無効
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new FlyingPathNavigation(this, level);
    }

    // ================================
    // ★ AI（敵キャラ用に調整）
    // ================================
    @Override
    protected void registerGoals() {

        // 基本行動
        this.goalSelector.addGoal(0, new FloatGoal(this));

        // ★ 近接攻撃（FairyBlue と同じ）
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 2.0D, true));

        // ★ 弾幕攻撃（クールタイム半分 → 10 → 5）
        this.goalSelector.addGoal(1, new ShootBulletGoal(this, 2.0D, 20.0D, 8, 0xFF0000));
        // ↑ 赤色弾を高速連射

        // 移動
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 1.0D));

        // プレイヤーを見る
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));

        // ★ 敵対 AI（プレイヤーを攻撃対象にする）
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this)); // 反撃
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }
}
