package com.touhou_world.touhou_world_mod.spell_card;

import com.touhou_world.touhou_world_mod.capability.BulletPowerType.BulletPowerTypeCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.entity.NormalLaser;
import com.touhou_world.touhou_world_mod.entity.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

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
