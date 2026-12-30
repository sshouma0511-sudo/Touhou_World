package com.touhou_world.touhou_world_mod.item.character.Meirin;

import com.touhou_world.touhou_world_mod.client.renderer.item.MeirinTrophyRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class MeirinTrophy extends Item {
    public MeirinTrophy(Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return new MeirinTrophyRenderer();
            }
        });
    }
}