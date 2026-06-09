package com.touhou_world.touhou_world_mod.spell_card;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class SpellCardAttack {

    public static void performSpellcardAttack(LivingEntity user) {
        if (user == null) return;

        user.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();

            if ("Rumia".equals(soul)) RumiaSpellCard.moonKnightRay(user);
            if ("Cirno".equals(soul)) CirnoSpellCard.perfectFreeze(user);
            if ("Reimu".equals(soul)) ReimuSpellCard.peerlessSeal(user);
        });
    }
}
