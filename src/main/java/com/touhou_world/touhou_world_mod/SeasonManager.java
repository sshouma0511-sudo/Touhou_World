package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.client.config.Touhou_World_Config_Common;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class SeasonManager {

    public static int currentMonth = 0;

    public static void setMonth(int month) {
        currentMonth = month;
    }

    public static int getMonth() {
        return currentMonth;
    }

    public static boolean getSeasonEnabled() {
        return Touhou_World_Config_Common.SEASON_ENENT.get();
    }

    public static boolean isWinter() {
        if (!getSeasonEnabled()) return false;
        return currentMonth == 12;
    }

    public static boolean isSummer() {
        if (!getSeasonEnabled()) return false;
        return currentMonth == 8;
    }

    public static boolean isHalloween() {
        if (!getSeasonEnabled()) return false;
        return currentMonth == 10;
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide()) return;
        if (event.player instanceof ServerPlayer sp) {
            if (isSummer()) {
                sp.getAdvancements().award(
                        sp.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "it_is_summer")
                        ),
                        "triggered"
                );
            }
            if (isHalloween()) {
                sp.getAdvancements().award(
                        sp.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "it_is_halloween")
                        ),
                        "triggered"
                );
            }
            if (isWinter()) {
                sp.getAdvancements().award(
                        sp.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "it_is_winter")
                        ),
                        "triggered"
                );
            }
        }
    }
}
