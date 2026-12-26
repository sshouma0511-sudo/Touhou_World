package com.touhou_world.touhou_world_mod.client.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class Touhou_World_Config_Client {

    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<String> BULLET_1_COLOR;
    public static final ForgeConfigSpec.ConfigValue<String> BULLET_1_POWER;

    public static final ForgeConfigSpec.ConfigValue<String> BULLET_2_COLOR;
    public static final ForgeConfigSpec.ConfigValue<String> BULLET_2_POWER;

    public static final ForgeConfigSpec.ConfigValue<String> BULLET_3_COLOR;
    public static final ForgeConfigSpec.ConfigValue<String> BULLET_3_POWER;

    public static final ForgeConfigSpec.ConfigValue<String> BULLET_4_COLOR;
    public static final ForgeConfigSpec.ConfigValue<String> BULLET_4_POWER;

    public static final ForgeConfigSpec.ConfigValue<Integer> SELECT_BULLET_TYPE;

    public static final ForgeConfigSpec.ConfigValue<Boolean> NOTIFICATION;
    public static final ForgeConfigSpec.ConfigValue<Boolean> COMPACT_UI;
    public static final ForgeConfigSpec.ConfigValue<Boolean> OFFHAND_ITEM;

    public static final ForgeConfigSpec.ConfigValue<Double> BULLET_RENDER_RANGE;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("Client");


        BULLET_1_COLOR = builder
                .comment("Bullet 1")
                .define("color_1", "#FF0000");
        BULLET_1_POWER = builder
                .define("power_1", "陽気");

        BULLET_2_COLOR = builder
                .comment("Bullet 2")
                .define("color_2", "#FF0000");
        BULLET_2_POWER = builder
                .define("power_2", "陽気");

        BULLET_3_COLOR = builder
                .comment("Bullet 3")
                .define("color_3", "#FF0000");
        BULLET_3_POWER = builder
                .define("power_3", "陽気");

        BULLET_4_COLOR = builder
                .comment("Bullet 4")
                .define("color_4", "#FF0000");
        BULLET_4_POWER = builder
                .define("power_4", "陽気");

        SELECT_BULLET_TYPE = builder
                .comment("Selected Bullet Type")
                .defineInRange("select", 1, 1, 4);

        NOTIFICATION = builder
                .comment("Show notification")
                .define("notification", true);
        COMPACT_UI = builder
                .comment("UI is compact")
                .define("compact_ui", false);
        OFFHAND_ITEM = builder
                .comment("Don't shoot with item on offhand")
                .define("offhand_item", true);

        BULLET_RENDER_RANGE = builder
                .comment("Range of Rendering Bullets")
                .defineInRange("range", 512.0, 64, 1024.0);


        builder.pop();

        SPEC = builder.build();
    }
}