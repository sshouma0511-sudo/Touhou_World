package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SakuyaAbilityHandler {

    private static final Map<UUID, Integer> barriers = new HashMap<>();
    private static final Map<UUID, Integer> perfectHides = new HashMap<>();
    private static final Map<UUID, Integer> timeStops = new HashMap<>();

    private static final Map<UUID, Vec3> frozenPositions = new HashMap<>();
    private static final Map<UUID, Vec3> frozenVelocities = new HashMap<>();
    private static final Set<UUID> frozenProjectiles = new HashSet<>();

    // Type 1: Time Barrier
    public static void activateBarrier(LivingEntity user) {
        barriers.put(user.getUUID(), 15 * 20);
    }

    // Type 2: HP & MP Full Recovery
    public static void activateFullRecovery(LivingEntity user) {

        if (user.level().isClientSide) return;

        // HPを完全回復
        user.setHealth(user.getMaxHealth());

        // MP再生エフェクトを1秒間付与
        user.addEffect(new MobEffectInstance(
                Touhou_World_Effects.RECOVERYMAGICALPOWER.get(),
                1 * 20,
                255,
                true,
                false
        ));
    }


    // Type 3: Perfect Hide
    public static void activatePerfectHide(LivingEntity user) {

        perfectHides.put(user.getUUID(), 10 * 20);

        user.addEffect(new MobEffectInstance(
                MobEffects.INVISIBILITY,
                10 * 20,
                0,
                false,
                false
        ));
    }

    // Type 4: The World
    public static void activateTimeStop(LivingEntity user) {
        timeStops.put(user.getUUID(), 10 * 20);
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {

        if (event.phase != TickEvent.Phase.END) return;

        tickMap(barriers);
        tickMap(perfectHides);
        tickMap(timeStops);
    }

    private static void tickMap(Map<UUID, Integer> map) {

        Iterator<Map.Entry<UUID, Integer>> iterator =
                map.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<UUID, Integer> entry = iterator.next();

            int remaining = entry.getValue() - 1;

            if (remaining <= 0) {
                iterator.remove();
            } else {
                entry.setValue(remaining);
            }
        }
    }

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {

        LivingEntity entity = event.getEntity();

        if (entity.level().isClientSide) return;

        if (perfectHides.containsKey(entity.getUUID())) {
            event.setCanceled(true);
        }
    }

    public static boolean isTimeStopped(Entity entity) {

        if (!(entity.level() instanceof ServerLevel level)) {
            return false;
        }

        for (UUID id : timeStops.keySet()) {

            Entity user = level.getEntity(id);

            if (user == null || user == entity) continue;

            if (user.distanceToSqr(entity) <= 50 * 50) {
                return true;
            }
        }

        return false;
    }

    public static boolean isInsideBarrier(Entity entity) {

        if (!(entity.level() instanceof ServerLevel level)) {
            return false;
        }

        for (UUID id : barriers.keySet()) {

            Entity user = level.getEntity(id);

            if (user == null || user == entity) continue;

            if (user.distanceToSqr(entity) <= 10 * 10) {
                return true;
            }
        }

        return false;
    }

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {

        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.level instanceof ServerLevel level)) return;

        Set<UUID> activeFrozen = new HashSet<>();

        for (Entity entity : level.getAllEntities()) {

            if (isTimeStopped(entity)) {

                UUID id = entity.getUUID();
                activeFrozen.add(id);

                frozenPositions.putIfAbsent(id, entity.position());
                frozenVelocities.putIfAbsent(id, entity.getDeltaMovement());

                Vec3 frozenPos = frozenPositions.get(id);

                entity.setPos(
                        frozenPos.x,
                        frozenPos.y,
                        frozenPos.z
                );

                entity.setDeltaMovement(Vec3.ZERO);

                if (entity instanceof Mob mob) {
                    mob.getNavigation().stop();
                }

                if (entity instanceof Projectile) {
                    frozenProjectiles.add(id);
                }

            } else if (isInsideBarrier(entity)) {

                if (entity instanceof Mob mob) {

                    mob.addEffect(new MobEffectInstance(
                            MobEffects.MOVEMENT_SLOWDOWN,
                            5,
                            4,
                            false,
                            false
                    ));
                }

                if (entity instanceof Projectile) {
                    entity.setDeltaMovement(
                            entity.getDeltaMovement().scale(0.2)
                    );
                }
            }
        }

        Iterator<Map.Entry<UUID, Vec3>> iterator =
                frozenVelocities.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<UUID, Vec3> entry = iterator.next();

            if (activeFrozen.contains(entry.getKey())) continue;

            Entity entity = level.getEntity(entry.getKey());

            if (entity != null) {
                entity.setDeltaMovement(entry.getValue());
            }

            frozenPositions.remove(entry.getKey());
            frozenProjectiles.remove(entry.getKey());

            iterator.remove();
        }
    }
}