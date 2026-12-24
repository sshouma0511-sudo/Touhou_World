package com.touhou_world.touhou_world_mod.client.menu;

import com.touhou_world.touhou_world_mod.Touhou_World;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Touhou_World_Menus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, Touhou_World.MOD_ID);

    public static final RegistryObject<MenuType<RecordPlayerMenu>> RECORD_PLAYER =
            MENUS.register("record_player",
                    () -> IForgeMenuType.create(
                            RecordPlayerMenu::new
                    ));


}
