package com.touhou_world.touhou_world_mod.entity.boss;

import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.PPointEntity;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.goal.ShadowSeekGoal;
import com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre.*;
import com.touhou_world.touhou_world_mod.spawn.TouhouSpawnRules;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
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
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;

import java.util.ArrayList;
import java.util.List;

public class Flandre extends Monster implements IFlandreSpellCardUsed {
    public boolean shot1 = false;
    public boolean cranberryTrap = false;
    public boolean shot2 = false;
    public boolean levatein = false;
    public boolean shot3 = false;
    public boolean fourOfAKind = false;
    public boolean shot4 = false;
    public boolean kagomeKagome = false;
    public boolean shot5 = false;
    public boolean loveMaze = false;
    public boolean shot6 = false;
    public boolean starBowBreak = false;
    public boolean shot7 = false;
    public boolean catadioptric = false;
    public boolean shot8 = false;
    public boolean theClockThatMarksThePast = false;
    public boolean andThenThereWereNone = false;
    public boolean theRippleOf495 = false;
    @Override public boolean isShot1Used() { return shot1; }
    @Override public void setShot1Used(boolean v) { shot1 = v; }
    @Override public boolean isCranberryTrapUsed() { return cranberryTrap; }
    @Override public void setCranberryTrapUsed(boolean v) { cranberryTrap = v; }
    @Override public boolean isShot2Used() { return shot2; }
    @Override public void setShot2Used(boolean v) { shot2 = v; }
    @Override public boolean isLevateinUsed() { return levatein; }
    @Override public void setLevateinUsed(boolean v) { levatein = v; }
    @Override public boolean isShot3Used() { return shot3; }
    @Override public void setShot3Used(boolean v) { shot3 = v; }
    @Override public boolean isFourOfAKindUsed() { return fourOfAKind; }
    @Override public void setFourOfAKindUsed(boolean v) { fourOfAKind = v; }
    @Override public boolean isShot4Used() { return shot4; }
    @Override public void setShot4Used(boolean v) { shot4 = v; }
    @Override public boolean isKagomeKagomeUsed() { return kagomeKagome; }
    @Override public void setKagomeKagomeUsed(boolean v) { kagomeKagome = v; }
    @Override public boolean isShot5Used() { return shot5; }
    @Override public void setShot5Used(boolean v) { shot5 = v; }
    @Override public boolean isLoveMazeUsed() { return loveMaze; }
    @Override public void setLoveMazeUsed(boolean v) { loveMaze = v; }
    @Override public boolean isShot6Used() { return shot6; }
    @Override public void setShot6Used(boolean v) { shot6 = v; }
    @Override public boolean isStarBowBreakUsed() { return starBowBreak; }
    @Override public void setStarBowBreakUsed(boolean v) { starBowBreak = v; }
    @Override public boolean isShot7Used() { return shot7; }
    @Override public void setShot7Used(boolean v) { shot7 = v; }
    @Override public boolean isCatadioptricUsed() { return catadioptric; }
    @Override public void setCatadioptricUsed(boolean v) { catadioptric = v; }
    @Override public boolean isShot8Used() { return shot8; }
    @Override public void setShot8Used(boolean v) { shot8 = v; }
    @Override public boolean isTheClockThatMarksThePastUsed() { return theClockThatMarksThePast; }
    @Override public void setTheClockThatMarksThePastUsed(boolean v) { theClockThatMarksThePast = v; }
    @Override public boolean isAndThenThereWereNoneUsed() { return andThenThereWereNone; }
    @Override public void setAndThenThereWereNoneUsed(boolean v) { andThenThereWereNone = v; }
    @Override public boolean isTheRippleOf495Used() { return theRippleOf495; }
    @Override public void setTheRippleOf495Used(boolean v) { theRippleOf495 = v; }

    public final ServerBossEvent bossEvent =
            new ServerBossEvent(
                    Component.translatable("entity.touhou_world.flandre"),
                    BossEvent.BossBarColor.RED,
                    BossEvent.BossBarOverlay.PROGRESS
            );

    public Flandre(EntityType<? extends Monster> type, Level world) {
        super(type, world);
        this.moveControl = new FlyingMoveControl(this, 10, false);
        this.bossEvent.setVisible(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 1000.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.5D)
                .add(Attributes.ATTACK_DAMAGE, 18.0D)
                .add(Attributes.FOLLOW_RANGE, 64.0D)
                .add(Attributes.ARMOR, 0.0D)
                .add(Attributes.FLYING_SPEED, 8.0D);
    }

    private boolean four = false;
    private int fourCooldown = 0;
    @Override public boolean isFour() { return four; }
    @Override public void setFour(boolean v) { four = v; }


    private static final EntityDataAccessor<Boolean> NONE_B =
            SynchedEntityData.defineId(Flandre.class, EntityDataSerializers.BOOLEAN);

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(NONE_B, false);
    }
    public void setSNoneB(boolean value) {
        this.entityData.set(NONE_B, value);
    }
    public boolean isSNoneB() {
        return this.entityData.get(NONE_B);
    }

    private int noneTime = 0;
    public boolean noneB = false;
    @Override public int getNoneTime() { return noneTime; }
    @Override public void setNoneTime(int v) { noneTime = v; }
    @Override public boolean isNoneB() {
        return noneB;
    }
    @Override public void setNoneB(boolean v) {
        noneB = v;
        setSNoneB(v);
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false; // 常にデスポーンしない
    }
    @Override
    public boolean isPersistenceRequired() {
        return true;
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType spawnType) {
        if (!(level instanceof ServerLevelAccessor serverLevel)) return false;
        return TouhouSpawnRules.rumiaDaytimeRule(this.getType(), serverLevel, spawnType, this.blockPosition(), serverLevel.getRandom());
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource source) {
        // 飛行可能なので落下ダメージ無効
        return false;
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        // 飛行用ナビゲーション
        return new FlyingPathNavigation(this, level);
    }
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 2.0D, true));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(0, new ShadowSeekGoal(this, 1.0D));
        // 弾幕を打つ
        //this.goalSelector.addGoal(2, new SpellCardGoal_TheRippleOf495(this, this,true));

        // プレイヤーをターゲットにする
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Villager.class, true));
        NearestAttackableTargetGoal<Player> goal =
                new NearestAttackableTargetGoal<>(this, Player.class, true);
        goal.setUnseenMemoryTicks(600); // 10秒間見失っても追う
        this.targetSelector.addGoal(2, goal);
    }

    private int currentPhase = -1;
    private static final int[] PHASE_HP = {
            29, 28, 26, 25, 23, 22,
            20, 19, 17, 16, 14, 13,
            11, 10, 8, 7, 5, 3, 1
    };
    private int getPhase() {
        double hp = this.getHealth() / this.getMaxHealth() * 29.0;

        for (int i = 0; i < 18; i++) {
            if (hp > PHASE_HP[i + 1]) {
                return i;
            }
        }

        return 17;
    }
    @Override
    public void tick() {
        super.tick();
        if (fourCooldown >= 60*5*20) {
            fourCooldown = 0;
            four = false;
        }
        if (four) fourCooldown ++;
        if (noneB) {
            noneTime++;
        }else {
            noneTime = 0;
        }
        if (noneTime >= 1700) {
            setNoneB(false);
            noneTime = 0;
            this.setHealth(this.getMaxHealth()/29*3);
        }
        Component bossBarBase = Component.literal("").append(Component.translatable("entity.touhou_world.flandre")).append(" ").append(String.valueOf((int)this.getHealth()*2)).append("/").append(String.valueOf((int)this.getMaxHealth()*2));
        int phase = getPhase();

        if (currentPhase != phase) {
            currentPhase = phase;

            // すべてのフラグをリセット
            shot1 = false;
            cranberryTrap = false;
            shot2 = false;
            levatein = false;
            shot3 = false;
            fourOfAKind = false;
            shot4 = false;
            kagomeKagome = false;
            shot5 = false;
            loveMaze = false;
            shot6 = false;
            starBowBreak = false;
            shot7 = false;
            catadioptric = false;
            shot8 = false;
            theClockThatMarksThePast = false;
            andThenThereWereNone = false;
            theRippleOf495 = false;

            switch (phase) {
                case 0 -> {
                    shot1 = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Shot1(this, this, true));
                }
                case 1 -> {
                    cranberryTrap = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_CranberryTrap(this, this, true));
                }
                case 2 -> {
                    shot2 = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Shot2(this, this, true));
                }
                case 3 -> {
                    levatein = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Levatein(this, this, true));
                }
                case 4 -> {
                    shot3 = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Shot3(this, this, true));
                }
                case 5 -> {
                    fourOfAKind = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_FourOfAKind(this, this, true));
                }
                case 6 -> {
                    shot4 = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Shot4(this, this, true));
                }
                case 7 -> {
                    kagomeKagome = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_KagomeKagome(this, this, true));
                }
                case 8 -> {
                    shot5 = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Shot5(this, this, true));
                }
                case 9 -> {
                    loveMaze = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_LoveMaze(this, this, true));
                }
                case 10 -> {
                    shot6 = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Shot6(this, this, true));
                }
                case 11 -> {
                    starBowBreak = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_StarBowBreak(this, this, true));
                }
                case 12 -> {
                    shot7 = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Shot7(this, this, true));
                }
                case 13 -> {
                    catadioptric = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Catadioptric(this, this, true));
                }
                case 14 -> {
                    shot8 = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_Shot8(this, this, true));
                }
                case 15 -> {
                    theClockThatMarksThePast = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_TheClockThatMarksThePast(this, this, true));
                }
                case 16 -> {
                    andThenThereWereNone = true;
                    this.goalSelector.addGoal(1, new SpellCardGoal_AndThenThereWereNone(this, this, true));
                }
                case 17 -> {
                    theRippleOf495 = true;
                    setNoneB(false);
                    this.goalSelector.addGoal(1, new SpellCardGoal_TheRippleOf495(this, this, true));
                }
            }
        }
        double max = this.getMaxHealth();

        double phaseStart = max * PHASE_HP[phase] / 29.0;
        double phaseEnd = max * PHASE_HP[phase + 1] / 29.0;

        float progress = (float) (
                (this.getHealth() - phaseEnd) /
                        (phaseStart - phaseEnd)
        );

        bossEvent.setProgress(Math.max(0.0F, Math.min(1.0F, progress)));

        // スペルカード名
        String spellCardKey = switch (phase) {
            case 1 -> "cranberry_trap";
            case 3 -> "levatein";
            case 5 -> "four_of_a_kind";
            case 7 -> "kagome_kagome";
            case 9 -> "love_maze";
            case 11 -> "star_bow_break";
            case 13 -> "catadioptric";
            case 15 -> "the_clock_that_marks_the_past";
            case 16 -> "and_then_there_were_none";
            case 17 -> "the_ripple_of_495";
            default -> null;
        };
        // ボスバーの名前
        Component name = Component.literal("")
                .append(String.valueOf(17 - phase))
                .append(" ")
                .append(bossBarBase);
        // スペルカード系だけ名前を追加
        if (spellCardKey != null) {
            name = name.copy()
                    .append(" ")
                    .append(Component.translatable(
                            "spell_card.touhou_world." + spellCardKey
                    ));
        }
        if (this.isAndThenThereWereNoneUsed()) {
            name = name.copy()
                    .append(" ").append(String.valueOf((int)(1700 -  noneTime)/20)).append("s");
        }

        bossEvent.setName(name);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {

        // 「そして誰もいなくなるか？」発動中はダメージ無効
        if (this.isAndThenThereWereNoneUsed()) {
            return false;
        }

        return super.hurt(source, amount/2);
    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (!this.level().isClientSide) {
            double range = 48.0;

            // ★ 1. プレイヤーを距離順にソート（順番を安定させる）
            List<ServerPlayer> nearby = new ArrayList<>();
            for (Player p : this.level().players()) {
                if (p instanceof ServerPlayer sp) {

                    // ★ 死んでいるプレイヤーはボスバーに追加しない（重要）
                    if (sp.isDeadOrDying()) continue;

                    if (sp.distanceTo(this) <= range) {
                        nearby.add(sp);
                    }
                }
            }
            nearby.sort((a, b) -> Double.compare(a.distanceTo(this), b.distanceTo(this)));

            // ★ 2. まず全員 remove（順番をリセット）
            for (ServerPlayer p : new ArrayList<>(bossEvent.getPlayers())) {
                bossEvent.removePlayer(p);
            }

            // ★ 3. ソート済みの順番で add（順番が安定する）
            for (ServerPlayer p : nearby) {
                bossEvent.addPlayer(p);
            }
        }
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);

        bossEvent.setVisible(false);

        if (!this.level().isClientSide) {

            int count = 90; // ← 好きな数だけ出せる

            for (int i = 0; i < count; i++) {

                PPointEntity point = new PPointEntity(
                        Touhou_World_Entities.P_POINT.get(),
                        this.level()
                );

                // ランダムな位置に散らばる
                double offsetX = (this.random.nextDouble() - 0.5) * 2.0;
                double offsetY = this.random.nextDouble() * 1.5;
                double offsetZ = (this.random.nextDouble() - 0.5) * 2.0;

                point.setPos(
                        this.getX() + offsetX,
                        this.getY() + offsetY,
                        this.getZ() + offsetZ
                );

                this.level().addFreshEntity(point);
            }
        }
    }

    @Override
    public void onAddedToWorld() {
        super.onAddedToWorld();

        int[] temper = {1, 0, 1, 0, 0, -1, 0};
        if (!this.level().isClientSide) {
            this.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                for (int i = 0; i < 7; i++) {
                    cap.setTemperament(i, temper[i]);
                }
            });
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Four", four);
        tag.putInt("FourCooldown", fourCooldown);
        tag.putInt("NoneTime", noneTime);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        four = tag.getBoolean("Four");
        fourCooldown = tag.getInt("FourCooldown");
        noneTime = tag.getInt("NoneTime");
    }
}
