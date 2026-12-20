package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.blockentity.Touhou_World_BlockEntities;
import com.touhou_world.touhou_world_mod.client.ClientEvents;
import com.touhou_world.touhou_world_mod.client.menu.Touhou_World_Menus;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.VengefulSpirit;
import com.touhou_world.touhou_world_mod.item.*;
import com.touhou_world.touhou_world_mod.network.PacketHandler;
import com.touhou_world.touhou_world_mod.particle.Touhou_World_Particles;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegistryObject;

@Mod(Touhou_World.MOD_ID)
public class Touhou_World {

    public static final String MOD_ID = "touhou_world";

    public Touhou_World() {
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
}