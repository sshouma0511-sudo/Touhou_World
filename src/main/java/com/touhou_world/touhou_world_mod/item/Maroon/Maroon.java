package com.touhou_world.touhou_world_mod.item.Maroon;

import com.touhou_world.touhou_world_mod.client.renderer.item.LevateinRenderer;
import com.touhou_world.touhou_world_mod.client.renderer.item.MaroonRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class Maroon extends Item {
    public Maroon(Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return MaroonRenderer.INSTANCE; // ← () を付けない
            }
        });
    }
}