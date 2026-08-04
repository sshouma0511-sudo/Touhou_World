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

    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_SUN =
            EFFECTS.register("temperament_up_sun", TemperamentNitiUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_MOON =
            EFFECTS.register("temperament_up_moon", TemperamentGetuUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_FIRE=
            EFFECTS.register("temperament_up_fire", TemperamentKaUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_WATER =
            EFFECTS.register("temperament_up_water", TemperamentSuiUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_TREE =
            EFFECTS.register("temperament_up_tree", TemperamentMokuUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_GOLD =
            EFFECTS.register("temperament_up_gold", TemperamentKinUp::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_UP_DIRT =
            EFFECTS.register("temperament_up_dirt", TemperamentDoUp::new);

    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_SUN =
            EFFECTS.register("temperament_down_sun", TemperamentNitiDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_MOON =
            EFFECTS.register("temperament_down_moon", TemperamentGetuDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_FIRE =
            EFFECTS.register("temperament_down_fire", TemperamentKaDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_WATER =
            EFFECTS.register("temperament_down_water", TemperamentSuiDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_TREE =
            EFFECTS.register("temperament_down_tree", TemperamentMokuDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_GOLD =
            EFFECTS.register("temperament_down_gold", TemperamentKinDown::new);
    public static final RegistryObject<MobEffect> TEMPERAMENT_DOWN_DIRT =
            EFFECTS.register("temperament_down_dirt", TemperamentDoDown::new);
}
