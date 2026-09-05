package com.touhou_world.touhou_world_mod.item.SpearTheGungnir;

import com.touhou_world.touhou_world_mod.client.renderer.item.LevateinRenderer;
import com.touhou_world.touhou_world_mod.client.renderer.item.SpearTheGungnirRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class SpearTheGungnir extends Item {
    public SpearTheGungnir(Item.Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return SpearTheGungnirRenderer.INSTANCE; // ← () を付けない
            }
        });
    }
}
