package com.touhou_world.touhou_world_mod.spell_card;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.entity.bullet.CrystalBullet;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

public class SpellcardData {

    public static String getSpellCardName(String soul,int slot) {
        String name = "";
        if ("Reimu".equals(soul)) {
            if (slot == 0) name = "peerless_seal";
        }
        if ("Rumia".equals(soul)) {
            if (slot == 0) name = "night_birds";
            if (slot == 1) name = "demarcation";
            if (slot == 2) name = "moonlight_ray";
        }
        if ("Cirno".equals(soul)) {
            if (slot == 0) name = "icicle_fall";
            if (slot == 1) name = "perfect_freeze";
        }
        if ("Meirin".equals(soul)) {
            if (slot == 0) name = "resplendent_elegance";
            if (slot == 1) name = "chime_of_the_rainbow_breeze";
            if (slot == 2) name = "prismatic_cyclone";
        }
        if ("Patchouli".equals(soul)) {
            if (slot == 0) name = "agni_shine";
            if (slot == 1) name = "lazy_trilliton";
            if (slot == 2) name = "lava_cromleck";
            if (slot == 3) name = "mercury_poison";
        }
        if ("Sakuya".equals(soul)) {

        }
        if ("Remilia".equals(soul)) {
            if (slot == 0) name = "star_of_david";
            if (slot == 1) name = "crimson_underworld";
            if (slot == 2) name = "the_curse_of_vlad_tepesh";
            if (slot == 3) name = "scarlet_shoot";
            if (slot == 4) name = "red_magic";
        }
        if ("Flandre".equals(soul)) {
            if (slot == 0) name = "cranberry_trap";
            if (slot == 1) name = "levatein";
            if (slot == 2) name = "four_of_a_kind";
            if (slot == 3) name = "kagome_kagome";
            if (slot == 4) name = "love_maze";
            if (slot == 5) name = "star_bow_break";
            if (slot == 6) name = "catadioptric";
            if (slot == 7) name = "the_clock_that_marks_the_past";
            if (slot == 8) name = "and_then_there_were_none";
            if (slot == 9) name = "the_ripple_of_495";
        }
        return name;
    }
    private static final Map<String, Component> SPELL_NAME_CACHE = new HashMap<>();
    public static Component getCachedComponent(String key) {
        return SPELL_NAME_CACHE.computeIfAbsent(
                key,
                k -> Component.translatable("spell_card.touhou_world." + k)
        );
    }

    public static final SpellCard PEERLESS_SEAL =
            new SpellCard(
                    Map.of(
                            "magenta_bullet", new Bullet("FF00FF", "Niti", "陽気"),
                            "yellow_bullet", new Bullet("FFFF00", "Niti", "陽気"),
                            "cyan_bullet", new Bullet("00FFFF", "Niti", "陽気")
                    )
            );
    //Rumia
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
    //Cirno
    public static final SpellCard ICICLE_FALL =
            new SpellCard(
                    Map.of(
                            "crystal_bullet", new Bullet("0000FF", "Sui", "陽気"),
                            "small_bullet", new Bullet("FFFF00", "Kin", "陽気")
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
    //Meirin
    public static final SpellCard RESPLENDENT_ELEGANCE =
            new SpellCard(
                    Map.of(
                            "yellow_bullet", new Bullet("FFFF00", "Kin", "陽気"),
                            "red_bullet", new Bullet("FF0000", "ka", "陽気")
                    )
            );
    public static final SpellCard CHIME_OF_THE_RAINBOW_BREEZE =
            new SpellCard(
                    Map.of(
                            "purple_bullet", new Bullet("AD00FF", "Mu", "陽気"),
                            "blue_bullet", new Bullet("0000FF", "Mu", "陽気"),
                            "cyan_bullet", new Bullet("00FFFF", "Mu", "陽気"),
                            "lemon_bullet", new Bullet("D2FF00", "Mu", "陽気"),
                            "yellow_bullet", new Bullet("F1FF00", "Mu", "陽気"),
                            "orange_bullet", new Bullet("FFDC00", "Mu", "陽気"),
                            "red_bullet", new Bullet("FF2B00", "Mu", "陽気")
                    )
            );
    public static final SpellCard PRISMATIC_CYCLONE =
            new SpellCard(
                    Map.of(
                            "blue_bullet", new Bullet("0000FF", "Ka", "陽気"),
                            "green_bullet", new Bullet("A1FF00", "Ka", "陽気"),
                            "yellow_bullet", new Bullet("F1FF00", "Ka", "陽気"),
                            "cyan_bullet", new Bullet("00FFFF", "Ka", "陽気"),
                            "orange_bullet", new Bullet("FF2B00", "Ka", "陽気"),
                            "purple_bullet", new Bullet("8F00FF", "Ka", "陽気"),
                            "pink_bullet", new Bullet("FF00FB", "Ka", "陽気")
                    )
            );
    //Patchouli
    public static final SpellCard AGNI_SHINE =
            new SpellCard(
                    Map.of(
                            "flame_bullet", new Bullet("FF0000", "Ka", "陽気")
                    )
            );
    public static final SpellCard LAZY_TRILLITON =
            new SpellCard(
                    Map.of(
                            "aura_bullet", new Bullet("FFFF00", "Do", "陰気")
                    )
            );
    public static final SpellCard LAVA_CROMLECK =
            new SpellCard(
                    Map.of(
                            "flame_bullet", new Bullet("FF0000", "Ka", "陽気"),
                            "aura_bullet", new Bullet("FFFF00", "Do", "陰気")
                    )
            );
    public static final SpellCard MERCURY_POISON =
            new SpellCard(
                    Map.of(
                            "yellow_bullet", new Bullet("FFFF00", "Kin", "陽気"),
                            "cyan_bullet", new Bullet("00FFFF", "Sui", "陰気")
                    )
            );
    //Sakuya

    //Remilia
    public static final SpellCard STAR_OF_DAVID =
            new SpellCard(
                    Map.of(
                            "small_bullet", new Bullet("0000FF", "Mu", "陰気"),
                            "special_laser", new Bullet("FF0000", "Mu", "陰気")
                    )
            );
    public static final SpellCard CRIMSON_UNDERWORLD =
            new SpellCard(
                    Map.of(
                            "crystal_bullet", new Bullet("FF0000", "Mu", "陰気")
                    )
            );
    public static final SpellCard THE_CURSE_OF_VLAD_TEPESH =
            new SpellCard(
                    Map.of(
                            "knife_bullet", new Bullet("0000FF", "Getu", "陰気"),
                            "small_bullet", new Bullet("FF0000", "Ka", "陰気")
                    )
            );
    public static final SpellCard SCARLET_SHOOT =
            new SpellCard(
                    Map.of(
                            "big_bullet", new Bullet("FF0000", "Ka", "陽気"),
                            "normal_bullet", new Bullet("FF0000", "Ka", "陰気"),
                            "aura_bullet", new Bullet("FF0000", "Ka", "陰気")
                    )
            );
    public static final SpellCard RED_MAGIC =
            new SpellCard(
                    Map.of(
                            "big_bullet", new Bullet("FF0000", "Getu", "陰気"),
                            "small_bullet", new Bullet("FF0000", "Ka", "陰気")
                    )
            );
    //Flandre
    public static final SpellCard CRANBERRY_TRAP =
            new SpellCard(
                    Map.of(
                            "purple_bullet", new Bullet("FF00FF", "Mu", "陽気"),
                            "blue_bullet", new Bullet("0000FF", "Getu", "陰気")
                    )
            );
    public static final SpellCard LEVATEIN =
            new SpellCard(
                    Map.of(
                            "special_laser", new Bullet("FF0000", "Ka", "陰気"),
                            "rice_bullet", new Bullet("FF0000", "Ka", "陰気")
                    )
            );
    public static final SpellCard FOUR_OF_A_KIND =
            new SpellCard(
                    Map.of(
                            "rice_bullet", new Bullet("FF0000", "Mu", "陰気"),
                            "yellow_bullet", new Bullet("FFFF00", "Kin", "陰気"),
                            "green_bullet", new Bullet("00FF00", "Moku", "陰気"),
                            "blue_bullet", new Bullet("0000FF", "Getu", "陰気")
                    )
            );
    public static final SpellCard KAGOME_KAGOME =
            new SpellCard(
                    Map.of(
                            "green_bullet", new Bullet("00FF00", "Mu", "陰気"),
                            "yellow_bullet", new Bullet("FFFF00", "Kin", "陽気")
                    )
            );
    public static final SpellCard LOVE_MAZE =
            new SpellCard(
                    Map.of(
                            "cyan_bullet", new Bullet("00FFFF", "Mu", "陰気"),
                            "blue_bullet", new Bullet("0000FF", "Getu", "陰気"),
                            "yellow_bullet", new Bullet("FFFF00", "Mu", "陽気"),
                            "red_bullet", new Bullet("FF0000", "Ka", "陽気")
                    )
            );
    public static final SpellCard STAR_BOW_BREAK =
            new SpellCard(
                    Map.of(
                            "purple_bullet", new Bullet("FF00FF", "Mu", "陰気"),
                            "blue_bullet", new Bullet("0000FF", "Getu", "陰気"),
                            "cyan_bullet", new Bullet("00FFFF", "Sui", "陰気"),
                            "green_bullet", new Bullet("00FF00", "Moku", "陰気"),
                            "yellow_bullet", new Bullet("FFFF00", "Kin", "陰気"),
                            "red_bullet", new Bullet("FF0000", "Ka", "陰気")
                    )
            );
    public static final SpellCard CATADIOPTRIC =
            new SpellCard(
                    Map.of(
                            "big_bullet", new Bullet("0000FF", "Getu", "陰気"),
                            "normal_bullet", new Bullet("0000FF", "Getu", "陰気"),
                            "aura_bullet", new Bullet("0000FF", "Getu", "陰気")
                    )
            );
    public static final SpellCard THE_CLOCK_THAT_MARKS_THE_PAST =
            new SpellCard(
                    Map.of(
                            "special_laser", new Bullet("0000FF", "Getu", "陽気"),
                            "small_bullet", new Bullet("FF0000", "Ka", "陰気")
                    )
            );
    public static final SpellCard AND_THEN_THERE_WERE_NONE =
            new SpellCard(
                    Map.of(
                            "small_bullet", new Bullet("0000FF", "Mu", "陰気"),
                            "red_bullet", new Bullet("FF0000", "ka", "陰気"),
                            "blue_bullet", new Bullet("0000FF", "Getu", "陰気"),
                            "green_bullet", new Bullet("00FF00", "Moku", "陰気"),
                            "orange_bullet", new Bullet("FFBC00", "Do", "陰気"),
                            "yellow_bullet", new Bullet("FFFF00", "Kin", "陰気")
                    )
            );
    public static final SpellCard THE_RIPPLE_OF_495 =
            new SpellCard(
                    Map.of(
                            "rice_bullet", new Bullet("0000FF", "Mu", "陰気")
                    )
            );
}
