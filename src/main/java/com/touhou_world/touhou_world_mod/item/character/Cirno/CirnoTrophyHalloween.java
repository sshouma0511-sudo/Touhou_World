package com.touhou_world.touhou_world_mod.item.character.Cirno;

import com.touhou_world.touhou_world_mod.client.renderer.item.CirnoTrophyHalloweenRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class CirnoTrophyHalloween extends Item {
    public CirnoTrophyHalloween(Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return new CirnoTrophyHalloweenRenderer();
            }
        });
    }
}