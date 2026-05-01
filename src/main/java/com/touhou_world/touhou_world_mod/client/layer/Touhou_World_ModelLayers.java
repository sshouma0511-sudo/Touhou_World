package com.touhou_world.touhou_world_mod.client.layer;

import com.touhou_world.touhou_world_mod.client.model.armor.CirnoSClothes;
import com.touhou_world.touhou_world_mod.client.model.armor.RumiaSClothes;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.EntityRenderersEvent;

public class Touhou_World_ModelLayers {
    public static final ModelLayerLocation RUMIA_S_CLOTHES =
            new ModelLayerLocation(
                    ResourceLocation.fromNamespaceAndPath("touhou_world", "rumia_s_clothes"),
                    "main"
            );
    public static final ModelLayerLocation CIRNO_S_CLOTHES =
            new ModelLayerLocation(
                    ResourceLocation.fromNamespaceAndPath("touhou_world", "cirno_s_clothes"),
                    "main"
            );

    public static void register(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(RUMIA_S_CLOTHES, RumiaSClothes::createBodyLayer);
        event.registerLayerDefinition(CIRNO_S_CLOTHES, CirnoSClothes::createBodyLayer);
    }
}
