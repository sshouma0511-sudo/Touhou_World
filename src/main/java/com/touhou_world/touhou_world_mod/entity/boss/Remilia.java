package com.touhou_world.touhou_world_mod.entity.boss;

import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.entity.IRemiliaSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.PPointEntity;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.goal.ShadowSeekGoal;
import com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Remilia.*;
import com.touhou_world.touhou_world_mod.spawn.TouhouSpawnRules;
import net.minecraft.network.chat.Component;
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

public class Remilia extends Monster implements IRemiliaSpellCardUsed {
    public boolean shot1 = false;
    public boolean starOfDavid = false;
    public boolean shot2 = false;
    public boolean crimsonUnderworld = false;
    public boolean shot3 = false;
    public boolean theCurseOfVladTepesh = false;
    public boolean shot4 = false;
    public boolean scarletShoot = false;
    public boolean redMagic = false;
    @Override public boolean isShot1Used() { return shot1; }
    @Override public void setShot1Used(boolean v) { shot1 = v; }
    @Override public boolean isStarOfDavidUsed() { return starOfDavid; }
    @Override public void setStarOfDavidUsed(boolean v) { starOfDavid = v; }
    @Override public boolean isShot2Used() { return shot2; }
    @Override public void setShot2Used(boolean v) { shot2 = v; }
    @Override public boolean isCrimsonUnderworldUsed() { return crimsonUnderworld; }
    @Override public void setCrimsonUnderworldUsed(boolean v) { crimsonUnderworld = v; }
    @Override public boolean isShot3Used() { return shot3; }
    @Override public void setShot3Used(boolean v) { shot3 = v; }
    @Override public boolean isTheCurseOfVladTepeshUsed() { return theCurseOfVladTepesh; }
    @Override public void setTheCurseOfVladTepeshUsed(boolean v) { theCurseOfVladTepesh = v; }
    @Override public boolean isShot4Used() { return shot4; }
    @Override public void setShot4Used(boolean v) { shot4 = v; }
    @Override public boolean isScarletShootUsed() { return scarletShoot; }
    @Override public void setScarletShootUsed(boolean v) { scarletShoot = v; }
    @Override public boolean isRedMagicUsed() { return redMagic; }
    @Override public void setRedMagicUsed(boolean v) { redMagic = v; }

    public final ServerBossEvent bossEvent =
            new ServerBossEvent(
                    Component.translatable("entity.touhou_world.remilia"),
                    BossEvent.BossBarColor.PURPLE,
                    BossEvent.BossBarOverlay.PROGRESS
            );

    public Remilia(EntityType<? extends Monster> type, Level world) {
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

        // プレイヤーをターゲットにする
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Villager.class, true));
        NearestAttackableTargetGoal<Player> goal =
                new NearestAttackableTargetGoal<>(this, Player.class, true);
        goal.setUnseenMemoryTicks(600); // 10秒間見失っても追う
        this.targetSelector.addGoal(2, goal);
    }

    @Override
    public void tick() {
        super.tick();
        Component bossBarBase = Component.literal("").append(Component.translatable("entity.touhou_world.remilia")).append(" ").append(String.valueOf((int)this.getHealth())).append("/").append(String.valueOf((int)this.getMaxHealth()));

        if (this.getHealth() / this.getMaxHealth() > 1/10f*9f) {
            if (!shot1) {
                this.goalSelector.addGoal(1, new SpellCardGoal_Shot1(this, this, true));
            }
            shot1 = true;
            starOfDavid = false;
            shot2 = false;
            crimsonUnderworld = false;
            shot3 = false;
            theCurseOfVladTepesh = false;
            shot4 = false;
            scarletShoot = false;
            redMagic = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth() / 10 * 9) / (this.getMaxHealth() / 10));
            bossEvent.setName(Component.literal("").append("8 ").append(bossBarBase));
        }else if (this.getHealth() / this.getMaxHealth() > 1/10f*8f) {
            if (!starOfDavid) {
                this.goalSelector.addGoal(1, new SpellCardGoal_StarOfDavid(this, this, true));
            }
            shot1 = false;
            starOfDavid = true;
            shot2 = false;
            crimsonUnderworld = false;
            shot3 = false;
            theCurseOfVladTepesh = false;
            shot4 = false;
            scarletShoot = false;
            redMagic = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth() / 10 * 8) / (this.getMaxHealth() / 10));
            bossEvent.setName(Component.literal("").append("7 ").append(bossBarBase).append(" ").append(Component.translatable("spell_card.touhou_world.star_of_david")));
        }else if (this.getHealth() / this.getMaxHealth() > 1/10f*7f) {
            if (!shot2) {
                this.goalSelector.addGoal(1, new SpellCardGoal_Shot2(this, this, true));
            }
            shot1 = false;
            starOfDavid = false;
            shot2 = true;
            crimsonUnderworld = false;
            shot3 = false;
            theCurseOfVladTepesh = false;
            shot4 = false;
            scarletShoot = false;
            redMagic = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth() / 10 * 7) / (this.getMaxHealth() / 10));
            bossEvent.setName(Component.literal("").append("6 ").append(bossBarBase));
        }else if (this.getHealth() / this.getMaxHealth() > 1/10f*6f) {
            if (!crimsonUnderworld) {
                this.goalSelector.addGoal(1, new SpellCardGoal_CrimsonUnderworld(this, this, true));
            }
            shot1 = false;
            starOfDavid = false;
            shot2 = false;
            crimsonUnderworld = true;
            shot3 = false;
            theCurseOfVladTepesh = false;
            shot4 = false;
            scarletShoot = false;
            redMagic = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth() / 10 * 6) / (this.getMaxHealth() / 10));
            bossEvent.setName(Component.literal("").append("5 ").append(bossBarBase).append(" ").append(Component.translatable("spell_card.touhou_world.crimson_underworld")));
        }else if (this.getHealth() / this.getMaxHealth() > 1/10f*5f) {
            if (!shot3) {
                this.goalSelector.addGoal(1, new SpellCardGoal_Shot3(this, this, true));
            }
            shot1 = false;
            starOfDavid = false;
            shot2 = false;
            crimsonUnderworld = false;
            shot3 = true;
            theCurseOfVladTepesh = false;
            shot4 = false;
            scarletShoot = false;
            redMagic = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth() / 10 * 5) / (this.getMaxHealth() / 10));
            bossEvent.setName(Component.literal("").append("4 ").append(bossBarBase));
        }else if (this.getHealth() / this.getMaxHealth() > 1/10f*4f) {
            if (!theCurseOfVladTepesh) {
                this.goalSelector.addGoal(1, new SpellCardGoal_TheCurseOfVladTepesh(this, this, true));
            }
            shot1 = false;
            starOfDavid = false;
            shot2 = false;
            crimsonUnderworld = false;
            shot3 = false;
            theCurseOfVladTepesh = true;
            shot4 = false;
            scarletShoot = false;
            redMagic = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth() / 10 * 4) / (this.getMaxHealth() / 10));
            bossEvent.setName(Component.literal("").append("3 ").append(bossBarBase).append(" ").append(Component.translatable("spell_card.touhou_world.the_curse_of_vlad_tepesh")));
        }else if (this.getHealth() / this.getMaxHealth() > 1/10f*3f) {
            if (!shot4) {
                this.goalSelector.addGoal(1, new SpellCardGoal_Shot4(this, this, true));
            }
            shot1 = false;
            starOfDavid = false;
            shot2 = false;
            crimsonUnderworld = false;
            shot3 = false;
            theCurseOfVladTepesh = false;
            shot4 = true;
            scarletShoot = false;
            redMagic = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth() / 10 * 3) / (this.getMaxHealth() / 10));
            bossEvent.setName(Component.literal("").append("2 ").append(bossBarBase));
        }else if (this.getHealth() / this.getMaxHealth() > 1/10f*2f) {
            if (!scarletShoot) {
                this.goalSelector.addGoal(1, new SpellCardGoal_ScarletShoot(this, this, true));
            }
            shot1 = false;
            starOfDavid = false;
            shot2 = false;
            crimsonUnderworld = false;
            shot3 = false;
            theCurseOfVladTepesh = false;
            shot4 = false;
            scarletShoot = true;
            redMagic = false;
            bossEvent.setProgress((this.getHealth() - this.getMaxHealth() / 10 * 2) / (this.getMaxHealth() / 10));
            bossEvent.setName(Component.literal("").append("1 ").append(bossBarBase).append(" ").append(Component.translatable("spell_card.touhou_world.scarlet_shoot")));
        }else {
            if (!redMagic) {
                this.goalSelector.addGoal(1, new SpellCardGoal_RedMagic(this, this, true));
            }
            shot1 = false;
            starOfDavid = false;
            shot2 = false;
            crimsonUnderworld = false;
            shot3 = false;
            theCurseOfVladTepesh = false;
            shot4 = false;
            scarletShoot = false;
            redMagic = true;
            bossEvent.setProgress((this.getHealth() / (this.getMaxHealth() / 5)));
            bossEvent.setName(Component.literal("").append("0 ").append(bossBarBase).append(" ").append(Component.translatable("spell_card.touhou_world.red_magic")));
        }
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
}
