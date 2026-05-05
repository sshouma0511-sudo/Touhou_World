package com.touhou_world.touhou_world_mod.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class
ClientKeybinds {
    public static final KeyMapping SHOOT_BULLET_KEY = new KeyMapping(
            "setting.touhou_world.shoot_bullet",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_UNKNOWN,
            "Touhou World"
    );

    public static final KeyMapping SHOOT_TOGGLE_KEY = new KeyMapping(
            "setting.touhou_world.shoot_bullet_toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_N,
            "Touhou World"
    );

    public static final KeyMapping BILLET_TOGGLE_KEY = new KeyMapping(
            "setting.touhou_world.change_bullet_toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_B,
            "Touhou World"
    );

    public static final KeyMapping TACTICAL_ABILITY_TOGGLE_KEY = new KeyMapping(
            "setting.touhou_world.change_tactical_ability_toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_UNKNOWN,
            "Touhou World"
    );

    public static final KeyMapping USE_TACTICAL_ABILITY_KEY = new KeyMapping(
            "setting.touhou_world.use_tactical_ability",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_UNKNOWN,
            "Touhou World"
    );

    public static final KeyMapping OPEN_COLOR_GUI_KEY = new KeyMapping(
            "setting.touhou_world.open_bullet_color_detting",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_U,
            "Touhou World"
    );

    public static final KeyMapping OPEN_STATUS_GUI_KEY = new KeyMapping(
            "setting.touhou_world.open_player_status_setting",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "Touhou World"
    );

    public static final KeyMapping OPEN_SPELL_CARD_GUI_KEY = new KeyMapping(
            "setting.touhou_world.open_spell_card_information",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_I,
            "Touhou World"
    );

    public static final KeyMapping OPEN_TOUHOU_WORLD_SETTING_KEY = new KeyMapping(
            "setting.touhou_world.open_touhou_world_setting",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_K,
            "Touhou World"
    );

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(SHOOT_BULLET_KEY);
        event.register(SHOOT_TOGGLE_KEY);
        event.register(BILLET_TOGGLE_KEY);
        event.register(TACTICAL_ABILITY_TOGGLE_KEY);
        event.register(USE_TACTICAL_ABILITY_KEY);
        event.register(OPEN_COLOR_GUI_KEY);
        event.register(OPEN_STATUS_GUI_KEY);
        event.register(OPEN_SPELL_CARD_GUI_KEY);
        event.register(OPEN_TOUHOU_WORLD_SETTING_KEY);
    }
}
