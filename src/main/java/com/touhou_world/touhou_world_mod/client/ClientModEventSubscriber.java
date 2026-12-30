package com.touhou_world.touhou_world_mod.client;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.client.gui.RecordPlayerScreen;
import com.touhou_world.touhou_world_mod.client.menu.Touhou_World_Menus;
import com.touhou_world.touhou_world_mod.client.model.*;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModel;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModelHalloween;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModelSummer;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModelWinter;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModel;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModelHalloween;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModelSummer;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModelWinter;
import com.touhou_world.touhou_world_mod.client.model.armor.CirnoSClothes;
import com.touhou_world.touhou_world_mod.client.model.armor.RumiaSClothes;
import com.touhou_world.touhou_world_mod.client.model.item.LevateinModel;
import com.touhou_world.touhou_world_mod.client.model.item.MaroonModel;
import com.touhou_world.touhou_world_mod.client.model.item.SpearTheGungnirModel;
import com.touhou_world.touhou_world_mod.client.renderer.*;
import com.touhou_world.touhou_world_mod.client.renderer.boss.*;
import com.touhou_world.touhou_world_mod.client.renderer.bullet.*;
import com.touhou_world.touhou_world_mod.client.renderer.fairy.*;
import com.touhou_world.touhou_world_mod.client.renderer.friendly.*;
import com.touhou_world.touhou_world_mod.client.renderer.maid.MaidDeliveryRenderer;
import com.touhou_world.touhou_world_mod.client.renderer.maid.*;
import com.touhou_world.touhou_world_mod.client.sound.RecordAudioEvents;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEventSubscriber {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // エンティティレンダラー登録
        event.registerEntityRenderer(Touhou_World_Entities.P_POINT.get(), PPointRenderer::new);

        event.registerEntityRenderer(Touhou_World_Entities.VENGEFULSPIRIT.get(), VengefulSpiritRenderer::new);

        event.registerEntityRenderer(Touhou_World_Entities.GRAIN_BULLET.get(), GrainBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.SMALL_BULLET.get(), SmallBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.NORMAL_BULLET.get(), NormalBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.BIG_BULLET.get(), BigBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.AURA_BULLET.get(), AuraBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.RICE_BULLET.get(), RiceBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.CRYSTAL_BULLET.get(), CrystalBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.KNIFE_BULLET.get(), KnifeBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.KUNAI_BULLET.get(), KunaiBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FLAME_BULLET.get(), FlameBulletRenderer::new);


        event.registerEntityRenderer(Touhou_World_Entities.NORMAL_LASER.get(), NormalLaserRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.SPECIAL_LASER.get(), SpecialLaserRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.PEERLESS_SEAL_BULLET.get(), PeerlessSealBulletRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.DARK_AURA.get(), DarkAuraRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FREEZE.get(), FreezeRenderer::new);

        event.registerEntityRenderer(Touhou_World_Entities.FAIRY_BLUE.get(), FairyBlueRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FAIRY_GREEN.get(), FairyGreenRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FAIRY_PURPLE.get(), FairyPurpleRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FAIRY_RED.get(), FairyRedRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FAIRY_YELLOW.get(), FairyYellowRenderer::new);

        event.registerEntityRenderer(Touhou_World_Entities.MAID_FARMER.get(), MaidFarmerRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.MAID_DELIVERY.get(), MaidDeliveryRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.MAID_BATTLE.get(), MaidBattleRenderer::new);


        event.registerEntityRenderer(Touhou_World_Entities.REIMU.get(), ReimuRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.MARISA.get(), MarisaRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.RUMIA.get(), RumiaRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.RUMIA_FRIENDLY.get(), RumiaFriendlyRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.CIRNO.get(), CirnoRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.CIRNO_FRIENDLY.get(), CirnoFriendlyRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.MEIRIN.get(), MeirinRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.MEIRIN_FRIENDLY.get(), MeirinFriendlyRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.PATCHOULI.get(), PatchouliRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.PATCHOULI_FRIENDLY.get(), PatchouliFriendlyRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.SAKUYA.get(), SakuyaRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.REMILIA.get(), RemiliaRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.REMILIA_FRIENDLY.get(), RemiliaFriendlyRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FLANDRE.get(), FlandreRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FLANDRE_CLONE.get(), FlandreCloneRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FLANDRE_FRIENDLY.get(), FlandreFriendlyRenderer::new);
        event.registerEntityRenderer(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), FlandreFriendlyCloneRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LaserModel.LAYER_LOCATION, LaserModel::createBodyLayer);
        event.registerLayerDefinition(DarkAuraModel.LAYER_LOCATION, DarkAuraModel::createBodyLayer);

        event.registerLayerDefinition(FairyModel.LAYER_LOCATION, FairyModel::createBodyLayer);

        event.registerLayerDefinition(MaidFarmerModel.LAYER_LOCATION, MaidFarmerModel::createBodyLayer);
        event.registerLayerDefinition(MaidDeliveryModel.LAYER_LOCATION, MaidDeliveryModel::createBodyLayer);
        event.registerLayerDefinition(MaidBattleModel.LAYER_LOCATION, MaidBattleModel::createBodyLayer);


        event.registerLayerDefinition(ReimuModel.LAYER_LOCATION, ReimuModel::createBodyLayer);
        event.registerLayerDefinition(MarisaModel.LAYER_LOCATION, MarisaModel::createBodyLayer);
        event.registerLayerDefinition(RumiaModel.LAYER_LOCATION, RumiaModel::createBodyLayer);
        event.registerLayerDefinition(RumiaModelSummer.LAYER_LOCATION, RumiaModelSummer::createBodyLayer);
        event.registerLayerDefinition(RumiaModelHalloween.LAYER_LOCATION, RumiaModelHalloween::createBodyLayer);
        event.registerLayerDefinition(RumiaModelWinter.LAYER_LOCATION, RumiaModelWinter::createBodyLayer);
        event.registerLayerDefinition(CirnoModel.LAYER_LOCATION, CirnoModel::createBodyLayer);
        event.registerLayerDefinition(CirnoModelSummer.LAYER_LOCATION, CirnoModelSummer::createBodyLayer);
        event.registerLayerDefinition(CirnoModelHalloween.LAYER_LOCATION, CirnoModelHalloween::createBodyLayer);
        event.registerLayerDefinition(CirnoModelWinter.LAYER_LOCATION, CirnoModelWinter::createBodyLayer);
        event.registerLayerDefinition(MeirinModel.LAYER_LOCATION, MeirinModel::createBodyLayer);
        event.registerLayerDefinition(PatchouliModel.LAYER_LOCATION, PatchouliModel::createBodyLayer);
        event.registerLayerDefinition(SakuyaModel.LAYER_LOCATION, SakuyaModel::createBodyLayer);
        event.registerLayerDefinition(RemiliaModel.LAYER_LOCATION, RemiliaModel::createBodyLayer);
        event.registerLayerDefinition(FlandreModel.LAYER_LOCATION, FlandreModel::createBodyLayer);

        event.registerLayerDefinition(MaroonModel.LAYER_LOCATION, MaroonModel::createBodyLayer);
        event.registerLayerDefinition(SpearTheGungnirModel.LAYER_LOCATION, SpearTheGungnirModel::createBodyLayer);
        event.registerLayerDefinition(LevateinModel.LAYER_LOCATION, LevateinModel::createBodyLayer);

        event.registerLayerDefinition(RumiaSClothes.LAYER_LOCATION, RumiaSClothes::createBodyLayer);
        event.registerLayerDefinition(CirnoSClothes.LAYER_LOCATION, CirnoSClothes::createBodyLayer);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            Item rumiaTrophy = Touhou_World_Items.RUMIA_TROPHY.get();
            ItemProperties.register(rumiaTrophy, new ResourceLocation("touhou_world", "custom"), (stack, world, entity, seed) -> 1.0F);
            Item cirnoTrophy = Touhou_World_Items.CIRNO_TROPHY.get();
            ItemProperties.register(cirnoTrophy, new ResourceLocation("touhou_world", "custom"), (stack, world, entity, seed) -> 1.0F);
            Item reimuTrophy = Touhou_World_Items.REIMU_TROPHY.get();
            ItemProperties.register(reimuTrophy, new ResourceLocation("touhou_world", "custom"), (stack, world, entity, seed) -> 1.0F);

            Item Maroon = Touhou_World_Items.MAROON.get();
            ItemProperties.register(Maroon, new ResourceLocation("touhou_world", "custom"), (stack, world, entity, seed) -> 1.0F);
            Item SpearTheGungnir = Touhou_World_Items.SPEAR_THE_GUNGNIR.get();
            ItemProperties.register(SpearTheGungnir, new ResourceLocation("touhou_world", "custom"), (stack, world, entity, seed) -> 1.0F);
            Item Levatein = Touhou_World_Items.LEVATEIN.get();
            ItemProperties.register(Levatein, new ResourceLocation("touhou_world", "custom"), (stack, world, entity, seed) -> 1.0F);

            ItemBlockRenderTypes.setRenderLayer(Touhou_World_Blocks.SCARLET_DEVIL_MANSION_WINDOW_BLOCK.get(), RenderType.translucent());
        });
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {

        event.enqueueWork(() -> {
            MenuScreens.register(Touhou_World_Menus.RECORD_PLAYER.get(), RecordPlayerScreen::new);
            RecordAudioEvents.register();
        });
    }
}
