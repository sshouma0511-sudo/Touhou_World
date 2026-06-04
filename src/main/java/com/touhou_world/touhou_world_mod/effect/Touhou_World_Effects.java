package com.touhou_world.touhou_world_mod.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.touhou_world.touhou_world_mod.Touhou_World.MOD_ID;

public class Touhou_World_Effects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, MOD_ID);

    public static final RegistryObject<MobEffect> DARK_SIDE =
            EFFECTS.register("dark_side", DarkSide::new);

    public static final RegistryObject<MobEffect> RECOVERYMAGICALPOWER =
            EFFECTS.register("recovery_magical_power", RecoveryMagicalPower::new);

    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_SUNDAY =
            EFFECTS.register("temperament_up_sunday", TemperamentNitiUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_MONDAY =
            EFFECTS.register("temperament_up_monday", TemperamentGetuUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_TUESDAY=
            EFFECTS.register("temperament_up_tuesday", TemperamentKaUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_WEDNESDAY =
            EFFECTS.register("temperament_up_wednesday", TemperamentSuiUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_THURSDAY =
            EFFECTS.register("temperament_up_thursday", TemperamentMokuUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_FRIDAY =
            EFFECTS.register("temperament_up_friday", TemperamentKinUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_SATURDAY =
            EFFECTS.register("temperament_up_saturday", TemperamentDoUp::new);

    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_SUNDAY =
            EFFECTS.register("temperament_down_sunday", TemperamentNitiDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_MONDAY =
            EFFECTS.register("temperament_down_monday", TemperamentGetuDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_TUESDAY =
            EFFECTS.register("temperament_down_tuesday", TemperamentKaDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_WEDNESDAY =
            EFFECTS.register("temperament_down_wednesday", TemperamentSuiDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_THURSDAY =
            EFFECTS.register("temperament_down_thursday", TemperamentMokuDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_FRIDAY =
            EFFECTS.register("temperament_down_friday", TemperamentKinDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_SATURDAY =
            EFFECTS.register("temperament_down_saturday", TemperamentDoDown::new);
}
