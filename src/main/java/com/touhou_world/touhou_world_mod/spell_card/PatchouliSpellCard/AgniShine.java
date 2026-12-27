package com.touhou_world.touhou_world_mod.spell_card.PatchouliSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.FlameBullet;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class AgniShine {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_flame_bullet = Integer.parseInt(SpellcardData.AGNI_SHINE.bullet("flame_bullet").color, 16);
    private static final String temperament_flame_bullet = SpellcardData.AGNI_SHINE.bullet("flame_bullet").temperament;
    private static final String power_flame_bullet = SpellcardData.AGNI_SHINE.bullet("flame_bullet").power;

    public static void agniShine(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);

        Integer cd = cooldown.get(id);
        Integer co = count.get(id);
        Integer pc = partCount.get(id);

        if (cd > 0) return;

        if (pc == 1) {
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
                        .yRot((float)Math.toRadians(-user.getYRot()+Math.PI/3))
                        .xRot((float)Math.toRadians(-user.getXRot()));

                FlameBullet bullet = new FlameBullet(
                        Touhou_World_Entities.FLAME_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(1.0));
                bullet.rotating(3F, 1F, 30);
                bullet.setColor(color_flame_bullet);
                bullet.setTemperament(temperament_flame_bullet);
                bullet.powerType(power_flame_bullet);
                bullet.setOwner(user);
                bullet.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet);
            }
            count.put(id, co + 1);
            cooldown.put(id, 1);
            if (co >= 3) {
                partCount.put(id, 2);
                count.put(id, 0);
            }
        }
        if (pc == 2) {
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
                        .yRot((float)Math.toRadians(-user.getYRot()+Math.PI/3))
                        .xRot((float)Math.toRadians(-user.getXRot()));

                FlameBullet bullet = new FlameBullet(
                        Touhou_World_Entities.FLAME_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(1.0));
                bullet.rotating(-3F, 1F, 30);
                bullet.setColor(color_flame_bullet);
                bullet.setTemperament(temperament_flame_bullet);
                bullet.powerType(power_flame_bullet);
                bullet.setOwner(user);
                bullet.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet);
            }
            count.put(id, co + 1);
            cooldown.put(id, 1);
            if (co >= 3) {
                partCount.put(id, 3);
                count.put(id, 0);
            }
        }
        if (pc == 3) {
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
                        .yRot((float)Math.toRadians(-user.getYRot()+Math.PI/3))
                        .xRot((float)Math.toRadians(-user.getXRot()));

                FlameBullet bullet = new FlameBullet(
                        Touhou_World_Entities.FLAME_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(1.0));
                bullet.rotating(3F, 1F, 30);
                bullet.setColor(color_flame_bullet);
                bullet.setTemperament(temperament_flame_bullet);
                bullet.powerType(power_flame_bullet);
                bullet.setOwner(user);
                bullet.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet);
            }
            count.put(id, co + 1);
            cooldown.put(id, 1);
            if (co >= 3) {
                partCount.put(id, 1);
                count.put(id, 0);
                cooldown.put(id, 10);
            }
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        cooldown.replaceAll((uuid, value) -> Math.max(0, value - 1));
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.getEntity().getUUID();
        cooldown.remove(id);
        count.remove(id);
        partCount.remove(id);
    }
}
