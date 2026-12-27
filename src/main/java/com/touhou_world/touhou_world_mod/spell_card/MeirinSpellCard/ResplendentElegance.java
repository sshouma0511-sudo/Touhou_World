package com.touhou_world.touhou_world_mod.spell_card.MeirinSpellCard;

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
public class ResplendentElegance {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.RESPLENDENT_ELEGANCE.bullet("yellow_bullet").color, 16);
    private static final String temperament_yellow_bullet = SpellcardData.RESPLENDENT_ELEGANCE.bullet("yellow_bullet").temperament;
    private static final String power_yellow_bullet = SpellcardData.RESPLENDENT_ELEGANCE.bullet("yellow_bullet").power;

    private static final int color_red_bullet = Integer.parseInt(SpellcardData.RESPLENDENT_ELEGANCE.bullet("red_bullet").color, 16);
    private static final String temperament_red_bullet = SpellcardData.RESPLENDENT_ELEGANCE.bullet("red_bullet").temperament;
    private static final String power_red_bullet = SpellcardData.RESPLENDENT_ELEGANCE.bullet("red_bullet").power;

    public static void resplendentElegance(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);

        Integer cd = cooldown.get(id);
        Integer co = count.get(id);
        
        int groups = 48;
        for (int i = 0; i < 6; i++) {
            double theta1 = (Math.PI * 2 / groups) * (co + i * 3);
            double theta2 = (Math.PI*2/groups*(-co-1)) + (Math.PI/3*i);

            double x1 = Math.cos(theta1);
            double z1 = Math.sin(theta1);
            double x2 = Math.cos(theta2);
            double z2 = Math.sin(theta2);

            for (int m = -1; m < 2; m++) {
                double y = Math.sin(Math.PI * 2 / groups *co*m);

                Vec3 dir1 = new Vec3(x1, y, z1);
                Vec3 dir2 = new Vec3(x2, y, z2);

                Vec3 rotatedDir1 = dir1
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                CrystalBullet bullet1 = new CrystalBullet(
                        Touhou_World_Entities.CRYSTAL_BULLET.get(),
                        user.level()
                );
                CrystalBullet bullet2 = new CrystalBullet(
                        Touhou_World_Entities.CRYSTAL_BULLET.get(),
                        user.level()
                );

                bullet1.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet1.setDeltaMovement(rotatedDir1.scale(1.0F));
                bullet1.setColor(color_yellow_bullet);
                bullet1.setTemperament(temperament_yellow_bullet);
                bullet1.powerType(power_yellow_bullet);
                bullet1.setOwner(user);
                bullet1.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet1);

                bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(1.0F));
                bullet2.setColor(color_yellow_bullet);
                bullet2.setTemperament(temperament_yellow_bullet);
                bullet2.powerType(power_yellow_bullet);
                bullet2.setOwner(user);
                bullet2.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet2);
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
        count.put(id, co+1);
        if (cd > 0) return;
        int n = 256;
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

            CrystalBullet bullet = new CrystalBullet(
                    Touhou_World_Entities.CRYSTAL_BULLET.get(),
                    user.level()
            );

            bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            bullet.setDeltaMovement(rotatedDir.scale(0.5F));
            bullet.setColor(color_red_bullet);
            bullet.setTemperament(temperament_red_bullet);
            bullet.powerType(power_red_bullet);
            bullet.setOwner(user);
            bullet.userStatus(lightPower, darkPower);
            user.level().addFreshEntity(bullet);
        }
        cooldown.put(id, 20);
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
    }
}
