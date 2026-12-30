package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.blockentity.Touhou_World_BlockEntities;
import com.touhou_world.touhou_world_mod.client.config.Touhou_World_Config_Client;
import com.touhou_world.touhou_world_mod.client.config.Touhou_World_Config_Common;
import com.touhou_world.touhou_world_mod.client.menu.Touhou_World_Menus;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.boss.Patchouli;
import com.touhou_world.touhou_world_mod.item.*;
import com.touhou_world.touhou_world_mod.network.PacketHandler;
import com.touhou_world.touhou_world_mod.particle.Touhou_World_Particles;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Touhou_World.MOD_ID)
public class Touhou_World {

    public static final String MOD_ID = "touhou_world";

    public Touhou_World() {
        ModLoadingContext.get().registerConfig(
                ModConfig.Type.CLIENT,
                Touhou_World_Config_Client.SPEC,
                "touhou_world-client.toml"
        );
        ModLoadingContext.get().registerConfig(
                ModConfig.Type.COMMON,
                Touhou_World_Config_Common.SPEC,
                "touhou_world-common.toml"
        );

        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        Touhou_World_Items.ITEMS.register(modEventBus);
        Touhou_World_Particles.PARTICLES.register(modEventBus);
        Touhou_World_Entities.ENTITIES.register(modEventBus);
        Touhou_World_Sounds.SOUNDS.register(modEventBus);
        Touhou_World_CreativeTabs.TABS.register(modEventBus);
        Touhou_World_Blocks.BLOCKS.register(modEventBus);

        Touhou_World_Menus.MENUS.register(modEventBus);

        Touhou_World_BlockEntities.BLOCK_ENTITIES.register(modEventBus);
        Touhou_World_Effects.EFFECTS.register(modEventBus);

        modEventBus.addListener(this::setup);
    }


    private void setup(final FMLCommonSetupEvent event) {
        NetworkHandler.register();
        event.enqueueWork(PacketHandler::register);
    }


    public static String patchouliTem = "Ka";
    public static String shotBulletTem(String soul) {
        String tem = "Mu";
        if ("Reimu".equals(soul)) tem = "Niti";
        if ("Marisa".equals(soul)) tem = "Niti";
        if ("Rumia".equals(soul)) tem = "Getu";
        if ("Cirno".equals(soul)) tem = "Sui";
        if ("Meirin".equals(soul)) tem = "Ka";
        if ("Patchouli".equals(soul)) tem = patchouliTem;
        if ("Sakuya".equals(soul)) tem = "Kin";
        if ("Remilia".equals(soul)) tem = "Getu";
        if ("Flandre".equals(soul)) tem = "Ka";
        return tem;
    }

    // Damage
    public static double getDamageRate(int power) {
        double damage =  power * (1 - (int)((power-1)/10)*0.1F);
        return damage;
    }

    // Config
    public static void setBulletColor1(String color) {
        Touhou_World_Config_Client.BULLET_1_COLOR.set(color);
    }
    public static String getBulletColor1() {
        return Touhou_World_Config_Client.BULLET_1_COLOR.get();
    }
    public static void setBulletColor2(String color) {
        Touhou_World_Config_Client.BULLET_2_COLOR.set(color);
    }
    public static String getBulletColor2() {
        return Touhou_World_Config_Client.BULLET_2_COLOR.get();
    }
    public static void setBulletColor3(String color) {
        Touhou_World_Config_Client.BULLET_3_COLOR.set(color);
    }
    public static String getBulletColor3() {
        return Touhou_World_Config_Client.BULLET_3_COLOR.get();
    }
    public static void setBulletColor4(String color) {
        Touhou_World_Config_Client.BULLET_4_COLOR.set(color);
    }
    public static String getBulletColor4() {
        return Touhou_World_Config_Client.BULLET_4_COLOR.get();
    }

    public static void setBulletPower1(String power) {
        Touhou_World_Config_Client.BULLET_1_POWER.set(power);
    }
    public static String getBulletPower1() {
        return Touhou_World_Config_Client.BULLET_1_POWER.get();
    }
    public static void setBulletPower2(String power) {
        Touhou_World_Config_Client.BULLET_2_POWER.set(power);
    }
    public static String getBulletPower2() {
        return Touhou_World_Config_Client.BULLET_2_POWER.get();
    }
    public static void setBulletPower3(String power) {
        Touhou_World_Config_Client.BULLET_3_POWER.set(power);
    }
    public static String getBulletPower3() {
        return Touhou_World_Config_Client.BULLET_3_POWER.get();
    }
    public static void setBulletPower4(String power) {
        Touhou_World_Config_Client.BULLET_4_POWER.set(power);
    }
    public static String getBulletPower4() {
        return Touhou_World_Config_Client.BULLET_4_POWER.get();
    }

    public static void setSelectBulletType(int value) {
        Touhou_World_Config_Client.SELECT_BULLET_TYPE.set(value);
    }
    public static int getSelectBulletType() {
        return Touhou_World_Config_Client.SELECT_BULLET_TYPE.get();
    }

    public static void setNotification(boolean value) {
        Touhou_World_Config_Client.NOTIFICATION.set(value);
    }
    public static boolean getNotification() {
        return Touhou_World_Config_Client.NOTIFICATION.get();
    }
    public static void setCompactUI(boolean value) {
        Touhou_World_Config_Client.COMPACT_UI.set(value);
    }
    public static boolean getCompactUI() {
        return Touhou_World_Config_Client.COMPACT_UI.get();
    }
    public static void setOffhandItem(boolean value) {
        Touhou_World_Config_Client.OFFHAND_ITEM.set(value);
    }
    public static boolean getOffhandItem() {
        return Touhou_World_Config_Client.OFFHAND_ITEM.get();
    }

    public static void setBulletRenderRange(Double value) {
        Touhou_World_Config_Client.BULLET_RENDER_RANGE.set(value);
    }
    public static Double getBulletRenderRange() {
        return Touhou_World_Config_Client.BULLET_RENDER_RANGE.get();
    }
}