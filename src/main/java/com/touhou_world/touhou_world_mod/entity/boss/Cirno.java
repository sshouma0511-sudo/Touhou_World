package com.touhou_world.touhou_world_mod.entity.boss;

import com.touhou_world.touhou_world_mod.SeasonManager;
import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.entity.ICirnoSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.PPointEntity;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Cirno.SpellCardGoal_PerfectFreeze;
import com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Cirno.*;
import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import com.touhou_world.touhou_world_mod.spawn.TouhouSpawnRules;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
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
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

public class Cirno extends Monster implements ICirnoSpellCardUsed {
    private int doingNothing = 0;
    public boolean shot1 = false;
    public boolean icicleFall = false;
    public boolean shot2 = false;
    public boolean perfectFreeze = false;
    @Override public boolean isShot1Used() { return shot1; }
    @Override public void setShot1Used(boolean v) { shot1 = v; }
    @Override public boolean isIcicleFallUsed() { return icicleFall; }
    @Override public void setIcicleFallUsed(boolean v) { icicleFall = v; }
    @Override public boolean isShot2Used() { return shot2; }
    @Override public void setShot2Used(boolean v) { shot2 = v; }
    @Override public boolean isPerfectFreezeUsed() { return perfectFreeze; }
    @Override public void setPerfectFreezeUsed(boolean v) { perfectFreeze = v; }

    public final ServerBossEvent bossEvent =
            new ServerBossEvent(
                    Component.translatable("entity.touhou_world.cirno"),
                    BossEvent.BossBarColor.BLUE,
                    BossEvent.BossBarOverlay.PROGRESS
            );

    public Cirno(EntityType<? extends Monster> type, Level world) {
        super(type, world);
        this.moveControl = new FlyingMoveControl(this, 10, false);
        this.bossEvent.setVisible(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 400.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.5D)
                .add(Attributes.ATTACK_DAMAGE, 18.0D)
                .add(Attributes.FOLLOW_RANGE, 64.0D)
                .add(Attributes.ARMOR, 0.0D)
                .add(Attributes.FLYING_SPEED, 8.0D);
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
        return TouhouSpawnRules.cirnoDaytimeRule(this.getType(), serverLevel, spawnType, this.blockPosition(), serverLevel.getRandom());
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

        // プレイヤーをターゲットにする
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        NearestAttackableTargetGoal<Player> goal =
                new NearestAttackableTargetGoal<>(this, Player.class, true);
        goal.setUnseenMemoryTicks(600); // 10秒間見失っても追う
        this.targetSelector.addGoal(2, goal);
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
    public void tick() {
        super.tick();
        Component bossBarBase = Component.literal("").append(Component.translatable("entity.touhou_world.cirno")).append(" ").append(String.valueOf((int)this.getHealth())).append("/").append(String.valueOf((int)this.getMaxHealth()));

        if (this.getHealth() / this.getMaxHealth() > 1/4f*3f) {
            if (!shot1) {
                this.goalSelector.addGoal(1, new SpellCardGoal_Shot1(this, this, true));
            }
            shot1 = true;
            icicleFall = false;
            shot2 = false;
            perfectFreeze = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth()/4*3) / (this.getMaxHealth()/4));
            bossEvent.setName(Component.literal("").append("3 ").append(bossBarBase));
        }else if (this.getHealth() / this.getMaxHealth() > 1/4f*2f) {
            if (!icicleFall) {
                this.goalSelector.addGoal(1, new SpellCardGoal_IcicleFall(this, this, true));
            }
            shot1 = false;
            icicleFall = true;
            shot2 = false;
            perfectFreeze = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth()/4*2) / (this.getMaxHealth()/4));
            bossEvent.setName(Component.literal("").append("2 ").append(bossBarBase).append(" ").append(Component.translatable("spell_card.touhou_world.icicle_fall")));
        }else if (this.getHealth() / this.getMaxHealth() > 1/4f) {
            if (!shot2) {
                this.goalSelector.addGoal(1, new SpellCardGoal_Shot2(this, this, true));
            }
            shot1 = false;
            icicleFall = false;
            shot2 = true;
            perfectFreeze = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth()/4) / (this.getMaxHealth()/4));
            bossEvent.setName(Component.literal("").append("1 ").append(bossBarBase));
        }else {
            if (!perfectFreeze) {
                this.goalSelector.addGoal(1, new SpellCardGoal_PerfectFreeze(this, this, true));
            }
            shot1 = false;
            icicleFall = false;
            shot2 = false;
            perfectFreeze = true;
            bossEvent.setProgress(this.getHealth() / (this.getMaxHealth()/4));
            bossEvent.setName(Component.literal("").append("0 ").append(bossBarBase).append(" ").append(Component.translatable("spell_card.touhou_world.perfect_freeze")));
        }

        if (this.getHealth() == this.getMaxHealth()) {
            if (doingNothing >= 90*20) {
                this.discard();
                for (ServerPlayer p : new ArrayList<>(bossEvent.getPlayers())) {
                    bossEvent.removePlayer(p);
                }
            }
            if (doingNothing >= 60*20) {
                bossEvent.setName(
                        Component.literal("")
                                .append(Component.translatable("entity.touhou_world.cirno"))
                                .append(" ")
                                .append(String.valueOf(90 - doingNothing / 20))
                                .append("s")
                );
            }
            doingNothing ++;
        }else {
            doingNothing = 0;
        }
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);

        bossEvent.setVisible(false);

        if (!this.level().isClientSide) {

            int count = 30; // ← 好きな数だけ出せる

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