package com.touhou_world.touhou_world_mod.entity.boss;

import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.entity.ISakuyaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Sakuya.*;
import com.touhou_world.touhou_world_mod.spawn.TouhouSpawnRules;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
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
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;

import java.util.ArrayList;
import java.util.List;

public class Sakuya extends Monster implements ISakuyaSpellCardUsed {

    // ★ スペルカード使用フラグ
    private boolean straightUsed = false;
    private boolean misdirectionUsed = false;
    private boolean fifthUsed = false;
    private boolean clockCorpseUsed = false;
    private boolean manipulatingDollUsed = false; // ★ 新スペルカード

    // ★ スペルカード Goal
    public SpellCardGoal_Straight straightGoal = new SpellCardGoal_Straight(this);
    public SpellCardGoal_Misdirection misdirectionGoal = new SpellCardGoal_Misdirection(this);
    public SpellCardGoal_Fifth fifthGoal = new SpellCardGoal_Fifth(this);
    public SpellCardGoal_ClockCorpse clockCorpseGoal = new SpellCardGoal_ClockCorpse(this);
    public SpellCardGoal_ManipulatingDoll manipulatingDollGoal = new SpellCardGoal_ManipulatingDoll(this);

    public boolean knife = true;

    // ★ Rumia と同じ構造のボスバー
    public final ServerBossEvent bossEvent =
            new ServerBossEvent(
                    Component.translatable("entity.touhou_world.sakuya"),
                    BossEvent.BossBarColor.BLUE,
                    BossEvent.BossBarOverlay.PROGRESS
            );

    public Sakuya(EntityType<? extends Monster> type, Level world) {
        super(type, world);
        this.moveControl = new FlyingMoveControl(this, 10, false);
        this.bossEvent.setVisible(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 800.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.7D)
                .add(Attributes.ATTACK_DAMAGE, 30.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.ARMOR, 0.0D)
                .add(Attributes.FLYING_SPEED, 9.0D);
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType spawnType) {
        if (!(level instanceof ServerLevelAccessor serverLevel)) return false;
        return TouhouSpawnRules.cirnoDaytimeRule(this.getType(), serverLevel, spawnType, this.blockPosition(), serverLevel.getRandom());
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource source) {
        return false;
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new FlyingPathNavigation(this, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 2.0D, true));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    // ★ フラグ getter/setter
    @Override public boolean isStraightUsed() { return straightUsed; }
    @Override public void setStraightUsed(boolean v) { straightUsed = v; }

    @Override public boolean isMisdirectionUsed() { return misdirectionUsed; }
    @Override public void setMisdirectionUsed(boolean v) { misdirectionUsed = v; }

    @Override public boolean isFifthUsed() { return fifthUsed; }
    @Override public void setFifthUsed(boolean v) { fifthUsed = v; }

    @Override public boolean isClockCorpseUsed() { return clockCorpseUsed; }
    @Override public void setClockCorpseUsed(boolean v) { clockCorpseUsed = v; }

    @Override public boolean isManipulatingDollUsed() { return manipulatingDollUsed; }
    @Override public void setManipulatingDollUsed(boolean v) { manipulatingDollUsed = v; }

    @Override
    public void tick() {
        super.tick();

        Component bossBarBase =
                Component.literal("")
                        .append(Component.translatable("entity.touhou_world.sakuya"))
                        .append(" ")
                        .append(String.valueOf((int)this.getHealth()))
                        .append("/")
                        .append(String.valueOf((int)this.getMaxHealth()));

        float hp = this.getHealth();
        float max = this.getMaxHealth();

        // ============================================================
        // ★ HP 5/6 → Straight
        // ============================================================
        if (hp / max > 5f / 6f) {

            if (!straightUsed) {

                // ★ 前のスペルカードを必ず全部 remove
                this.goalSelector.removeGoal(misdirectionGoal);
                this.goalSelector.removeGoal(fifthGoal);
                this.goalSelector.removeGoal(clockCorpseGoal);
                this.goalSelector.removeGoal(manipulatingDollGoal);

                this.goalSelector.addGoal(1, straightGoal);

                straightUsed = true;
                misdirectionUsed = false;
                fifthUsed = false;
                clockCorpseUsed = false;
                manipulatingDollUsed = false;
            }

            bossEvent.setProgress((hp - max * 5f / 6f) / (max / 6f));
            bossEvent.setName(Component.literal("").append("5 ").append(bossBarBase));
        }

        // ============================================================
        // ★ HP 4/6 → Misdirection
        // ============================================================
        else if (hp / max > 4f / 6f) {

            if (!misdirectionUsed) {

                this.goalSelector.removeGoal(straightGoal);
                this.goalSelector.removeGoal(fifthGoal);
                this.goalSelector.removeGoal(clockCorpseGoal);
                this.goalSelector.removeGoal(manipulatingDollGoal);

                this.goalSelector.addGoal(1, misdirectionGoal);

                straightUsed = false;
                misdirectionUsed = true;
                fifthUsed = false;
                clockCorpseUsed = false;
                manipulatingDollUsed = false;
            }

            bossEvent.setProgress((hp - max * 4f / 6f) / (max / 6f));
            bossEvent.setName(Component.literal("").append("4 ").append(bossBarBase));
        }

        // ============================================================
        // ★ HP 3/6 → Fifth
        // ============================================================
        else if (hp / max > 3f / 6f) {

            if (!fifthUsed) {

                this.goalSelector.removeGoal(straightGoal);
                this.goalSelector.removeGoal(misdirectionGoal);
                this.goalSelector.removeGoal(clockCorpseGoal);
                this.goalSelector.removeGoal(manipulatingDollGoal);

                this.goalSelector.addGoal(1, fifthGoal);

                straightUsed = false;
                misdirectionUsed = false;
                fifthUsed = true;
                clockCorpseUsed = false;
                manipulatingDollUsed = false;
            }

            bossEvent.setProgress((hp - max * 3f / 6f) / (max / 6f));
            bossEvent.setName(Component.literal("").append("3 ").append(bossBarBase));
        }

        // ============================================================
        // ★ HP 2/6 → ClockCorpse
        // ============================================================
        else if (hp / max > 2f / 6f) {

            if (!clockCorpseUsed) {

                this.goalSelector.removeGoal(straightGoal);
                this.goalSelector.removeGoal(misdirectionGoal);
                this.goalSelector.removeGoal(fifthGoal);
                this.goalSelector.removeGoal(manipulatingDollGoal);

                this.goalSelector.addGoal(1, clockCorpseGoal);

                straightUsed = false;
                misdirectionUsed = false;
                fifthUsed = false;
                clockCorpseUsed = true;
                manipulatingDollUsed = false;
            }

            bossEvent.setProgress((hp - max * 2f / 6f) / (max / 6f));
            bossEvent.setName(Component.literal("").append("2 ").append(bossBarBase));
        }

        // ============================================================
        // ★ HP 1/6 → Manipulating Doll（操りドール）
        // ============================================================
        else {

            if (!manipulatingDollUsed) {

                this.goalSelector.removeGoal(straightGoal);
                this.goalSelector.removeGoal(misdirectionGoal);
                this.goalSelector.removeGoal(fifthGoal);
                this.goalSelector.removeGoal(clockCorpseGoal);

                this.goalSelector.addGoal(1, manipulatingDollGoal);

                straightUsed = false;
                misdirectionUsed = false;
                fifthUsed = false;
                clockCorpseUsed = false;
                manipulatingDollUsed = true;
            }

            bossEvent.setProgress(hp / (max / 6f));
            bossEvent.setName(Component.literal("").append("1 ").append(bossBarBase));
        }
    }


    @Override
    public void aiStep() {
        super.aiStep();

        if (!this.level().isClientSide) {

            double range = 48.0;

            List<ServerPlayer> nearby = new ArrayList<>();
            for (Player p : this.level().players()) {
                if (p instanceof ServerPlayer sp) {

                    if (sp.isDeadOrDying()) continue;

                    if (sp.distanceTo(this) <= range) {
                        nearby.add(sp);
                    }
                }
            }

            nearby.sort((a, b) -> Double.compare(a.distanceTo(this), b.distanceTo(this)));

            for (ServerPlayer p : new ArrayList<>(bossEvent.getPlayers())) {
                bossEvent.removePlayer(p);
            }

            for (ServerPlayer p : nearby) {
                bossEvent.addPlayer(p);
            }
        }
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        bossEvent.setVisible(false);
    }

    @Override
    public void onAddedToWorld() {
        super.onAddedToWorld();

        int[] temper = {1, -1, 0, 0, 0, -1, 1};
        if (!this.level().isClientSide) {
            this.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                for (int i = 0; i < 7; i++) {
                    cap.setTemperament(i, temper[i]);
                }
            });
        }
    }
}
