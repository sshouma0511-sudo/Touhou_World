package com.touhou_world.touhou_world_mod.spell_card;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.spell_card.CirnoSpellCard.IcicleFall;
import com.touhou_world.touhou_world_mod.spell_card.CirnoSpellCard.PerfectFreeze;
import com.touhou_world.touhou_world_mod.spell_card.RumiaSpellCard.Demarcation;
import com.touhou_world.touhou_world_mod.spell_card.RumiaSpellCard.MoonlightRay;
import com.touhou_world.touhou_world_mod.spell_card.RumiaSpellCard.NightBirds;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class SpellCardAttack {

    public static void performSpellcardAttack(LivingEntity user) {
        if (user == null) return;

        user.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            String spellName = SpellcardData.getSpellCardName(soul, cap.getSpellSlot());
            if ("night_birds".equals(spellName)) NightBirds.nightBirds(user);
            if ("demarcation".equals(spellName)) Demarcation.demarcation(user);
            if ("moonlight_ray".equals(spellName)) MoonlightRay.moonlightRay(user);
            if ("icicle_fall".equals(spellName)) IcicleFall.icicleFall(user);
            if ("perfect_freeze".equals(spellName)) PerfectFreeze.perfectFreeze(user);
            if ("Reimu".equals(soul)) ReimuSpellCard.peerlessSeal(user);
        });
    }
}
