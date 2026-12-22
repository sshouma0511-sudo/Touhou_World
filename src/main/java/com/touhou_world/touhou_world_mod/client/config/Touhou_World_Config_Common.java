package com.touhou_world.touhou_world_mod.client.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class Touhou_World_Config_Common {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Boolean> SEASON_ENENT;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("Common");

        SEASON_ENENT = builder
                .comment("Season Event")
                .define("season_event", true);

        builder.pop();

        SPEC = builder.build();
    }
}
