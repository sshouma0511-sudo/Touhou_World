package com.touhou_world.touhou_world_mod.spell_card.RemiliaSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.CrystalBullet;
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
public class CrimsonUnderworld {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_crystal_bullet = Integer.parseInt(SpellcardData.CRIMSON_UNDERWORLD.bullet("crystal_bullet").color, 16);
    private static final String temperament_crystal_bullet = SpellcardData.CRIMSON_UNDERWORLD.bullet("crystal_bullet").temperament;
    private static final String power_crystal_bullet = SpellcardData.CRIMSON_UNDERWORLD.bullet("crystal_bullet").power;

    public static void crimsonUnderworld(LivingEntity user, int lightPower, int darkPower) {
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
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                for (int m = 0; m < 2; m++) {
                    CrystalBullet bullet = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            user.level()
                    );

                    bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5F + 0.25F*m));
                    bullet.rotating(2F, 0.5F + 0.25F*m, 40);
                    bullet.setColor(color_crystal_bullet);
                    bullet.setTemperament(temperament_crystal_bullet);
                    bullet.powerType(power_crystal_bullet);
                    bullet.setOwner(user);
                    bullet.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bullet);
                }
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
            partCount.put(id, 2);
        }
        if (pc == 2) {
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
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                for (int m = 0; m < 2; m++) {
                    CrystalBullet bullet = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            user.level()
                    );

                    bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5F + 0.25F*m));
                    bullet.rotating(-2F, 0.5F + 0.25F*m, 40);
                    bullet.setColor(color_crystal_bullet);
                    bullet.setTemperament(temperament_crystal_bullet);
                    bullet.powerType(power_crystal_bullet);
                    bullet.setOwner(user);
                    bullet.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bullet);
                }
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
            partCount.put(id, 1);
            count.put(id, co + 1);
            if (co >= 10) {
                count.put(id, 0);
                cooldown.put(id, 20);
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
