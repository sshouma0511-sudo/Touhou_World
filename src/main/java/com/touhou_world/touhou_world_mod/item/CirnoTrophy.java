package com.touhou_world.touhou_world_mod.item;

import com.touhou_world.touhou_world_mod.client.renderer.item.CirnoTrophyRenderer;
import com.touhou_world.touhou_world_mod.client.renderer.item.RumiaTrophyRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class CirnoTrophy extends Item {
    public CirnoTrophy(Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return new CirnoTrophyRenderer();
            }
        });
    }
}