package com.touhou_world.touhou_world_mod.item.Levatein;

import com.touhou_world.touhou_world_mod.client.renderer.item.LevateinRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class Levatein extends Item {
    public Levatein(Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return LevateinRenderer.INSTANCE; // ← () を付けない
            }
        });
    }
}