package com.touhou_world.touhou_world_mod.spell_card.PatchouliSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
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

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class LazyTrilliton {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();

    private static final int color_aura_bullet = Integer.parseInt(SpellcardData.LAZY_TRILLITON.bullet("aura_bullet").color, 16);
    private static final String temperament_aura_bullet = SpellcardData.LAZY_TRILLITON.bullet("aura_bullet").temperament;
    private static final String power_aura_bullet = SpellcardData.LAZY_TRILLITON.bullet("aura_bullet").power;
    
    public static void lazyTrilliton(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);

        Integer cd = cooldown.get(id);

        if (cd > 0) return;
        
        for (int i = 0; i < 5; i++) {
            for (int m = 0; m < 5; m++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(Math.PI / 5 * m);
                double z = Math.sin(Math.PI / 5 * m);

                Vec3 dir = new Vec3(x, y, z);

                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(color_aura_bullet);
                bullet.setTemperament(temperament_aura_bullet);
                bullet.powerType(power_aura_bullet);
                bullet.setOwner(user);
                bullet.userStatus(lightPower, darkPower);
                float ramRotM2 = (float)(Math.random() * 360.0);
                bullet.moveStopMove(20, 10, color_aura_bullet, 100, 0.5F, ramRotM2);
                user.level().addFreshEntity(bullet);
            }
        }
        cooldown.put(id, 2);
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
    }
}
