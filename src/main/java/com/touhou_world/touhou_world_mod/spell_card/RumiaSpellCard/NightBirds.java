package com.touhou_world.touhou_world_mod.spell_card.RumiaSpellCard;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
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

@Mod.EventBusSubscriber(modid = "touhou_world")
public class NightBirds {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_blue_bullet = Integer.parseInt(SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").color, 16);
    private static final String temperament_blue_bullet = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").temperament;
    private static final String power_blue_bullet = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").power;

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").color, 16);
    private static final String temperament_cyan_bullet = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").temperament;
    private static final String power_cyan_bullet = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").power;
    
    public static void nightBirds(LivingEntity user) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);

        Integer cd = cooldown.get(id);
        Integer co = count.get(id);
        Integer pc = partCount.get(id);
        
        if (cd > 0) {
            count.put(id, 0);
            partCount.put(id, 1);
            return;
        }

        user.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {
            int lightPower = statusCaps.getStatus(5);
            int darkPower = statusCaps.getStatus(6);

            int n = 16;
            double goldenAngle = Math.PI * (3 - Math.sqrt(5));

            if (pc == 1 || pc == 3 || pc == 5 || pc == 7) {
                for (int i = 0; i < 5; i++) {
                    double y = (double) i / 2 - 1;

                    double x = Math.cos(Math.PI / n * co + Math.PI / 6);
                    double z = Math.sin(Math.PI / n * co + Math.PI / 6);
                    double x2 = Math.cos(Math.PI / n * (co + 1) + Math.PI / 6);
                    double z2 = Math.sin(Math.PI / n * (co + 1) + Math.PI / 6);

                    Vec3 dir = new Vec3(x, y, z);
                    Vec3 dir2 = new Vec3(x2, y, z2);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));

                    AuraBullet bullet = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            user.level()
                    );
                    AuraBullet bullet2 = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            user.level()
                    );

                    bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(color_blue_bullet);
                    bullet.setTemperament(temperament_blue_bullet);
                    bullet.powerType(power_blue_bullet);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(user);
                    bullet.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bullet);

                    bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                    bullet2.setColor(color_blue_bullet);
                    bullet2.setTemperament(temperament_blue_bullet);
                    bullet2.powerType(power_blue_bullet);
                    bullet2.bulletType("Rumia");
                    bullet2.setOwner(user);
                    bullet2.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bullet2);
                }
            }
            if (pc == 2 || pc == 4 || pc == 6 || pc == 8) {
                for (int i = 0; i < 7; i++) {
                    double y = (double) i / 3 - 1;

                    double x = Math.cos(-Math.PI / n * co + Math.PI / 6 * 5);
                    double z = Math.sin(-Math.PI / n * co + Math.PI / 6 * 5);
                    double x2 = Math.cos(-Math.PI / n * (co + 1) + Math.PI / 6 * 5);
                    double z2 = Math.sin(-Math.PI / n * (co + 1) + Math.PI / 6 * 5);

                    Vec3 dir = new Vec3(x, y, z);
                    Vec3 dir2 = new Vec3(x2, y, z2);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));

                    AuraBullet bullet = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            user.level()
                    );
                    AuraBullet bullet2 = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            user.level()
                    );

                    bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(color_cyan_bullet);
                    bullet.setTemperament(temperament_cyan_bullet);
                    bullet.powerType(power_cyan_bullet);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(user);
                    bullet.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bullet);

                    bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                    bullet2.setColor(color_cyan_bullet);
                    bullet2.setTemperament(temperament_cyan_bullet);
                    bullet2.powerType(power_cyan_bullet);
                    bullet2.bulletType("Rumia");
                    bullet2.setOwner(user);
                    bullet2.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bullet2);
                }
            }

            if (co >= 15) {
                partCount.put(id, pc + 1);
                count.put(id, 0);
            } else {
                count.put(id, co + 2);
            }
            if (pc >= 9) cooldown.put(id, 40);
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        });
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
