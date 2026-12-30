package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.boss.*;
import com.touhou_world.touhou_world_mod.entity.fairy.*;
import com.touhou_world.touhou_world_mod.entity.friendly.*;
import com.touhou_world.touhou_world_mod.entity.maid.MaidBattle;
import com.touhou_world.touhou_world_mod.entity.maid.MaidDelivery;
import com.touhou_world.touhou_world_mod.entity.maid.MaidFarmer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonModEventSubscriber {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(Touhou_World_Entities.FAIRY_BLUE.get(), FairyBlue.createAttributes().build());
        event.put(Touhou_World_Entities.FAIRY_GREEN.get(), FairyGreen.createAttributes().build());
        event.put(Touhou_World_Entities.FAIRY_PURPLE.get(), FairyPurple.createAttributes().build());
        event.put(Touhou_World_Entities.FAIRY_RED.get(), FairyRed.createAttributes().build());
        event.put(Touhou_World_Entities.FAIRY_YELLOW.get(), FairyYellow.createAttributes().build());

        event.put(Touhou_World_Entities.MAID_FARMER.get(), MaidFarmer.createAttributes().build());
        event.put(Touhou_World_Entities.MAID_DELIVERY.get(), MaidDelivery.createAttributes().build());
        event.put(Touhou_World_Entities.MAID_BATTLE.get(), MaidBattle.createAttributes().build());


        event.put(Touhou_World_Entities.VENGEFULSPIRIT.get(), VengefulSpirit.createAttributes().build());

        event.put(Touhou_World_Entities.REIMU.get(), Reimu.createAttributes().build());
        event.put(Touhou_World_Entities.MARISA.get(), Marisa.createAttributes().build());
        event.put(Touhou_World_Entities.RUMIA.get(), Rumia.createAttributes().build());
        event.put(Touhou_World_Entities.RUMIA_FRIENDLY.get(), Rumia.createAttributes().build());
        event.put(Touhou_World_Entities.CIRNO.get(), Cirno.createAttributes().build());
        event.put(Touhou_World_Entities.CIRNO_FRIENDLY.get(), CirnoFriendly.createAttributes().build());
        event.put(Touhou_World_Entities.MEIRIN.get(), Meirin.createAttributes().build());
        event.put(Touhou_World_Entities.MEIRIN_FRIENDLY.get(), MeirinFriendly.createAttributes().build());
        event.put(Touhou_World_Entities.PATCHOULI.get(), Patchouli.createAttributes().build());
        event.put(Touhou_World_Entities.PATCHOULI_FRIENDLY.get(), PatchouliFriendly.createAttributes().build());
        event.put(Touhou_World_Entities.SAKUYA.get(), Sakuya.createAttributes().build());
        event.put(Touhou_World_Entities.REMILIA.get(), Remilia.createAttributes().build());
        event.put(Touhou_World_Entities.REMILIA_FRIENDLY.get(), RemiliaFriendly.createAttributes().build());
        event.put(Touhou_World_Entities.FLANDRE.get(), Flandre.createAttributes().build());
        event.put(Touhou_World_Entities.FLANDRE_CLONE.get(), FlandreClone.createAttributes().build());
        event.put(Touhou_World_Entities.FLANDRE_FRIENDLY.get(), FlandreFriendly.createAttributes().build());
        event.put(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), FlandreFriendlyClone.createAttributes().build());
    }
}
