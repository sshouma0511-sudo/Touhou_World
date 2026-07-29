package com.touhou_world.touhou_world_mod.spell_card;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

public class SpellcardData {

    public static String getSpellCardName(String soul,int slot) {
        String name = "";
        if ("Rumia".equals(soul)) {
            if (slot == 0) name = "night_birds";
            if (slot == 1) name = "demarcation";
            if (slot == 2) name = "moonlight_ray";
        }
        if ("Cirno".equals(soul)) {

        }
        if ("Reimu".equals(soul)) {

        }
        return name;
    }

    public static final SpellCard NIGHT_BIRDS =
            new SpellCard(
                    Map.of(
                            "blue_bullet", new Bullet("4B00FF", "Getu", "陰気"),
                            "cyan_bullet", new Bullet("00FFFF", "Sui", "陽気")
                    )
            );

    public static final SpellCard DEMARCATION =
            new SpellCard(
                    Map.of(
                            "rice_cyan_bullet", new Bullet("00FFFF", "Mu", "陰気"),
                            "rice_green_bullet", new Bullet("00FF00", "Moku", "陽気"),
                            "aura_blue_bullet", new Bullet("4B00FF", "Getu", "陰気")
                    )
            );

    public static final SpellCard MOONLIGHT_RAY =
            new SpellCard(
                    Map.of(
                            "cyan_bullet", new Bullet("00FFFF", "Getu", "陰気"),
                            "cyan_laser", new Bullet("00FFFF", "Mu", "陽気")
                    )
            );
    public static final SpellCard PERFECT_FREEZE =
            new SpellCard(
                    Map.of(
                            "blue_bullet", new Bullet("0016FF", "Sui", "陰気"),
                            "red_bullet", new Bullet("FF0000", "Ka", "陽気"),
                            "green_bullet", new Bullet("02DD00", "Moku", "陰気"),
                            "yellow_bullet", new Bullet("FFFB00", "Niti", "陽気"),
                            "orange_bullet", new Bullet("FFD000", "Do", "陽気")
                    )
            );
}
