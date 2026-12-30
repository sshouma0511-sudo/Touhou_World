package com.touhou_world.touhou_world_mod.item.character.Rumia;

import com.touhou_world.touhou_world_mod.client.renderer.item.RumiaTrophySummerRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class RumiaTrophySummer extends Item {
    public RumiaTrophySummer(Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return new RumiaTrophySummerRenderer();
            }
        });
    }
}