package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.sounds.SoundSource;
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
public class KagomeKagome {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final Map<UUID, Vec3> userPos = new HashMap<>();
    private static final Map<UUID, Float> userRX = new HashMap<>();
    private static final Map<UUID, Float> userRY = new HashMap<>();

    private static final int color_green_bullet = Integer.parseInt(SpellcardData.KAGOME_KAGOME.bullet("green_bullet").color, 16);
    private static final String temperament_green_bullet = SpellcardData.KAGOME_KAGOME.bullet("green_bullet").temperament;
    private static final String power_green_bullet = SpellcardData.KAGOME_KAGOME.bullet("green_bullet").power;

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.KAGOME_KAGOME.bullet("yellow_bullet").color, 16);
    private static final String temperament_yellow_bullet = SpellcardData.KAGOME_KAGOME.bullet("yellow_bullet").temperament;
    private static final String power_yellow_bullet = SpellcardData.KAGOME_KAGOME.bullet("yellow_bullet").power;

    public static void kagomeKagome(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);

        userPos.putIfAbsent(id, new Vec3(0, 0, 0));
        userRX.putIfAbsent(id, 0F);
        userRY.putIfAbsent(id, 0F);

        Integer cd = cooldown.get(id);
        Integer co = count.get(id);
        Integer pc = partCount.get(id);

        Vec3 up = userPos.get(id);
        Float ux = userRX.get(id);
        Float uy = userRY.get(id);

        if (cd > 0) return;
        
        if (pc == 1) {
            userPos.put(id, new Vec3(user.getX(), user.getY(), user.getZ()));
            partCount.put(id, 2);
            userRX.put(id, user.getXRot());
            userRY.put(id, user.getYRot());
            return;
        }
        if (pc == 2) {
            //8~-8
            //6, 2, -2, -6
            Vec3[] dirs = {
                    //X
                    new Vec3(-8 + co, -2, 2),
                    new Vec3(8 - co, 2, 2),
                    new Vec3(-8 + co, 2, -2),
                    new Vec3(8 - co, -2, -2),

                    new Vec3(-8 + co, -2, 6),
                    new Vec3(8 - co, 2, 6),
                    new Vec3(-8 + co, 2, -6),
                    new Vec3(8 - co, -2, -6),

                    new Vec3(-8 + co, -6, 2),
                    new Vec3(8 - co, 6, 2),
                    new Vec3(-8 + co, 6, -2),
                    new Vec3(8 - co, -6, -2),

                    new Vec3(-8 + co, -6, 6),
                    new Vec3(8 - co, 6, 6),
                    new Vec3(-8 + co, 6, -6),
                    new Vec3(8 - co, -6, -6),
                    //Z
                    new Vec3(-2, -2, 8 - co),
                    new Vec3(2, 2, -8 + co),
                    new Vec3(-2, 2, 8 - co),
                    new Vec3(2, -2, -8 + co),

                    new Vec3(-6, -2, 8 - co),
                    new Vec3(6, 2, -8 + co),
                    new Vec3(-6, 2, 8 - co),
                    new Vec3(6, -2, -8 + co),

                    new Vec3(-2, -6, 8 - co),
                    new Vec3(2, 6, -8 + co),
                    new Vec3(-2, 6, 8 - co),
                    new Vec3(2, -6, -8 + co),

                    new Vec3(-6, -6, 8 - co),
                    new Vec3(6, 6, -8 + co),
                    new Vec3(-6, 6, 8 - co),
                    new Vec3(6, -6, -8 + co),
                    //Y
                    new Vec3(-2, 8 - co, 2),
                    new Vec3(2, -8 + co, 2),
                    new Vec3(-2, 8 - co, -2),
                    new Vec3(2, -8 + co, -2),

                    new Vec3(-6, 8 - co, 2),
                    new Vec3(6, -8 + co, 2),
                    new Vec3(-6, 8 - co, -2),
                    new Vec3(6, -8 + co, -2),

                    new Vec3(-2, 8 - co, 6),
                    new Vec3(2, -8 + co, 6),
                    new Vec3(-2, 8 - co, -6),
                    new Vec3(2, -8 + co, -6),

                    new Vec3(-6, 8 - co, 6),
                    new Vec3(6, -8 + co, 6),
                    new Vec3(-6, 8 - co, -6),
                    new Vec3(6, -8 + co, -6)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-ux))
                        .xRot((float) Math.toRadians(-uy));

                Vec3 spawnPos = up.add(rotatedDir);

                AuraBullet bullet = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), user.level());
                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, ux, uy);
                bullet.setDeltaMovement(rotatedDir.scale(0));
                bullet.setColor(color_green_bullet);
                bullet.setTemperament(temperament_green_bullet);
                bullet.powerType(power_green_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
            }
            if (co < 17) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                cooldown.put(id, 10);
                partCount.put(id, 3);
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
            return;
        }
        if (pc == 3) {
            for (int i = 0; i < 3; i++) {
                for (int l = 0; l < 3; l++) {
                    double y = -0.5 + l*0.5;
                    double x = Math.cos(Math.PI / 5 * (i+1));
                    double z = Math.sin(Math.PI / 5 * (i+1));

                    Vec3 dir = new Vec3(x, y, z);
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    for (int m = 0; m < 10; m++) {
                        BigBullet bullet = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), user.level());
                        bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(0.3));
                        bullet.setColor(color_yellow_bullet);
                        bullet.setTemperament(temperament_yellow_bullet);
                        bullet.powerType(power_yellow_bullet);
                        bullet.userStatus(lightPower, darkPower);
                        bullet.setOwner(user);
                        user.level().addFreshEntity(bullet);
                    }
                }
            }
            if (co < 3) {
                count.put(id, co+1);
                cooldown.put(id, 10);
            }else {
                count.put(id, 0);
                partCount.put(id, 1);
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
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
        userPos.remove(id);
        userRX.remove(id);
        userRY.remove(id);
    }
}
