package com.touhou_world.touhou_world_mod.spell_card;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.spell_card.CirnoSpellCard.*;
import com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard.*;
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
            user.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {
                int lightPower = statusCaps.getStatus(5);
                int darkPower = statusCaps.getStatus(6);

                if ("Reimu".equals(soul)) ReimuSpellCard.peerlessSeal(user);
                //rumia
                if ("night_birds".equals(spellName)) NightBirds.nightBirds(user, lightPower, darkPower);
                if ("demarcation".equals(spellName)) Demarcation.demarcation(user, lightPower, darkPower);
                if ("moonlight_ray".equals(spellName)) MoonlightRay.moonlightRay(user, lightPower, darkPower);
                //cirno
                if ("icicle_fall".equals(spellName)) IcicleFall.icicleFall(user, lightPower, darkPower);
                if ("perfect_freeze".equals(spellName)) PerfectFreeze.perfectFreeze(user, lightPower, darkPower);
                //meirin
                if ("resplendent_elegance".equals(spellName)) ResplendentElegance.resplendentElegance(user, lightPower, darkPower);
                if ("chime_of_the_rainbow_breeze".equals(spellName)) ChimeOfTheRainbowBreeze.chimeOfTheRainbowBreeze(user, lightPower, darkPower);
                if ("prismatic_cyclone".equals(spellName)) PrismaticCyclone.prismaticCyclone(user, lightPower, darkPower);
                //patchouli
                if ("agni_shine".equals(spellName)) AgniShine.agniShine(user, lightPower, darkPower);
                if ("lazy_trilliton".equals(spellName)) LazyTrilliton.lazyTrilliton(user, lightPower, darkPower);
                if ("lava_cromleck".equals(spellName)) LavaCromleck.lavaCromleck(user, lightPower, darkPower);
                if ("mercury_poison".equals(spellName)) MercuryPoison.mercuryPoison(user, lightPower, darkPower);
                //remilia
                if ("star_of_david".equals(spellName)) StarOfDavid.starOfDavid(user, lightPower, darkPower);
                if ("crimson_underworld".equals(spellName)) CrimsonUnderworld.crimsonUnderworld(user, lightPower, darkPower);
                if ("the_curse_of_vlad_tepesh".equals(spellName)) TheCurseOfVladTepesh.theCurseOfVladTepesh(user, lightPower, darkPower);
                if ("scarlet_shoot".equals(spellName)) ScarletShoot.scarletShoot(user, lightPower, darkPower);
                if ("red_magic".equals(spellName)) RedMagic.redMagic(user, lightPower, darkPower);
                //flandre
                if ("cranberry_trap".equals(spellName)) CranberryTrap.cranberryTrap(user, lightPower, darkPower);
                if ("levatein".equals(spellName)) Levatein.levatein(user, lightPower, darkPower);
                if ("four_of_a_kind".equals(spellName)) FourOfAKind.fourOfAKind(user, lightPower, darkPower);
                if ("kagome_kagome".equals(spellName)) KagomeKagome.kagomeKagome(user, lightPower, darkPower);
                if ("love_maze".equals(spellName)) LoveMaze.loveMaze(user, lightPower, darkPower);
                if ("star_bow_break".equals(spellName)) StarBowBreak.starBowBreak(user, lightPower, darkPower);
                if ("catadioptric".equals(spellName)) Catadioptric.catadioptric(user, lightPower, darkPower);
                if ("the_clock_that_marks_the_past".equals(spellName)) TheClockThatMarksThePast.theClockThatMarksThePast(user, lightPower, darkPower);
                if ("and_then_there_were_none".equals(spellName)) AndThenThereWereNone.andThenThereWereNone(user, lightPower, darkPower);
                if ("the_ripple_of_495".equals(spellName)) TheRippleOf495.theRippleOf495(user, lightPower, darkPower);
            });
        });
    }
}