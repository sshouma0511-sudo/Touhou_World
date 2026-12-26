package com.touhou_world.touhou_world_mod.spell_card;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.spell_card.CirnoSpellCard.*;
import com.touhou_world.touhou_world_mod.spell_card.MeirinSpellCard.*;
import com.touhou_world.touhou_world_mod.spell_card.PatchouliSpellCard.*;
import com.touhou_world.touhou_world_mod.spell_card.RemiliaSpellCard.*;
import com.touhou_world.touhou_world_mod.spell_card.RumiaSpellCard.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class SpellCardAttack {

    public static void performSpellcardAttack(LivingEntity user) {
        if (user == null) return;

        user.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            String spellName = SpellcardData.getSpellCardName(soul, cap.getSpellSlot());

            if ("Reimu".equals(soul)) ReimuSpellCard.peerlessSeal(user);
            //rumia
            if ("night_birds".equals(spellName)) NightBirds.nightBirds(user);
            if ("demarcation".equals(spellName)) Demarcation.demarcation(user);
            if ("moonlight_ray".equals(spellName)) MoonlightRay.moonlightRay(user);
            //cirno
            if ("icicle_fall".equals(spellName)) IcicleFall.icicleFall(user);
            if ("perfect_freeze".equals(spellName)) PerfectFreeze.perfectFreeze(user);
            //meirin
            if ("resplendent_elegance".equals(spellName)) ResplendentElegance.resplendentElegance(user);
            if ("chime_of_the_rainbow_breeze".equals(spellName)) ChimeOfTheRainbowBreeze.chimeOfTheRainbowBreeze(user);
            if ("prismatic_cyclone".equals(spellName)) PrismaticCyclone.prismaticCyclone(user);
            //patchouli
            if ("agni_shine".equals(spellName)) AgniShine.agniShine(user);
            if ("lazy_trilliton".equals(spellName)) LazyTrilliton.lazyTrilliton(user);
            if ("lava_cromleck".equals(spellName)) LavaCromleck.lavaCromleck(user);
            if ("mercury_poison".equals(spellName)) MercuryPoison.mercuryPoison(user);
            //remilia
            if ("star_of_david".equals(spellName)) StarOfDavid.starOfDavid(user);
            if ("crimson_underworld".equals(spellName)) CrimsonUnderworld.crimsonUnderworld(user);
            if ("the_curse_of_vlad_tepesh".equals(spellName)) TheCurseOfVladTepesh.theCurseOfVladTepesh(user);
            if ("scarlet_shoot".equals(spellName)) ScarletShoot.scarletShoot(user);
            if ("red_magic".equals(spellName)) RedMagic.redMagic(user);
        });
    }
}