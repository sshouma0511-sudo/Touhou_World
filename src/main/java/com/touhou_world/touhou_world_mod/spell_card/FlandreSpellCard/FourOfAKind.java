package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.boss.FlandreClone;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.friendly.FlandreFriendlyClone;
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
public class FourOfAKind {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Boolean> four = new HashMap<>();

    private static final int color_rice_bullet = Integer.parseInt(SpellcardData.FOUR_OF_A_KIND.bullet("rice_bullet").color, 16);
    private static final String temperament_rice_bullet = SpellcardData.FOUR_OF_A_KIND.bullet("rice_bullet").temperament;
    private static final String power_rice_bullet = SpellcardData.FOUR_OF_A_KIND.bullet("rice_bullet").power;
    
    public static void fourOfAKind(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        four.putIfAbsent(id, false);

        Integer cd = cooldown.get(id);
        Boolean fr = four.get(id);

        if (cd > 0) return;
    
        if (!fr) {
            for (int i = 1; i <= 3; i++) {
                FlandreFriendlyClone flandre = new FlandreFriendlyClone(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), user.level());
                flandre.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                flandre.setCloneID(i);
                user.level().addFreshEntity(flandre);
            }
            four.put(id, true);
        }

        int n = 64;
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
            RiceBullet bullet = new RiceBullet(
                    Touhou_World_Entities.RICE_BULLET.get(),
                    user.level()
            );

            bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            bullet.setDeltaMovement(rotatedDir.scale(0.4));
            bullet.setColor(color_rice_bullet);
            bullet.setTemperament(temperament_rice_bullet);
            bullet.powerType(power_rice_bullet);
            bullet.userStatus(lightPower, darkPower);
            bullet.setOwner(user);
            user.level().addFreshEntity(bullet);
        }
        cooldown.put(id, 10);
        user.level().playSound(
                null,
                user.blockPosition(),
                Touhou_World_Sounds.SHOTBULLET.get(),
                SoundSource.PLAYERS,
                1.0F,
                1.0F
        );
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
        four.remove(id);
    }
}
