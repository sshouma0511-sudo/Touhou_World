package com.touhou_world.touhou_world_mod.client;

import com.touhou_world.touhou_world_mod.client.model.item.KnifeModel;
import com.touhou_world.touhou_world_mod.client.model.item.LevateinModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class TouhouWorldClientModels {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {

        // Knife のモデル登録
        event.registerLayerDefinition(KnifeModel.LAYER_LOCATION, KnifeModel::createBodyLayer);

        // Levatein のモデル登録（必要なら）
        event.registerLayerDefinition(LevateinModel.LAYER_LOCATION, LevateinModel::createBodyLayer);
    }
}
