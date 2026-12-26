package com.touhou_world.touhou_world_mod.client.gui.SpellCard;

import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.*;

public class CirnoScreen {
    //ICICLE_FALL
    private static final String icicle_fall_crystal_bullet_color = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").color;
    private static final String icicle_fall_crystal_bullet_temperament = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").temperament;
    private static final String icicle_fall_crystal_bullet_power = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").power;
    private static final String icicle_fall_small_bullet_color = SpellcardData.ICICLE_FALL.bullet("small_bullet").color;
    private static final String icicle_fall_small_bullet_temperament = SpellcardData.ICICLE_FALL.bullet("small_bullet").temperament;
    private static final String icicle_fall_small_bullet_power = SpellcardData.ICICLE_FALL.bullet("small_bullet").power;
    public static void icicleFall(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.icicle_fall"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + 12 + YR, "#" + icicle_fall_crystal_bullet_color);
        renderPower(graphics, 12, icicle_fall_crystal_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 12 + YR, icicle_fall_crystal_bullet_temperament);
        //
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + 32 + YR, "#" + icicle_fall_small_bullet_color);
        renderPower(graphics, 32, icicle_fall_small_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 32 + YR, icicle_fall_small_bullet_temperament);
    }
    //PERFECT_FREEZE
    private static final String perfect_freeze_blue_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").color;
    private static final String perfect_freeze_blue_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").temperament;
    private static final String perfect_freeze_blue_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").power;
    private static final String perfect_freeze_red_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("red_bullet").color;
    private static final String perfect_freeze_red_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("red_bullet").temperament;
    private static final String perfect_freeze_red_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("red_bullet").power;
    private static final String perfect_freeze_green_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("green_bullet").color;
    private static final String perfect_freeze_green_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("green_bullet").temperament;
    private static final String perfect_freeze_green_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("green_bullet").power;
    private static final String perfect_freeze_yellow_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").color;
    private static final String perfect_freeze_yellow_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").temperament;
    private static final String perfect_freeze_yellow_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").power;
    private static final String perfect_freeze_orange_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").color;
    private static final String perfect_freeze_orange_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").temperament;
    private static final String perfect_freeze_orange_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").power;
    public static void perfectFreeze(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.perfect_freeze"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 12 + YR, "#" + perfect_freeze_blue_bullet_color);
        renderPower(graphics, 12, perfect_freeze_blue_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 12 + YR, perfect_freeze_blue_bullet_temperament);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 32 + YR, "#" + perfect_freeze_red_bullet_color);
        renderPower(graphics, 32, perfect_freeze_red_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 32 + YR, perfect_freeze_red_bullet_temperament);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 52 + YR, "#" + perfect_freeze_green_bullet_color);
        renderPower(graphics, 52, perfect_freeze_green_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 52 + YR, perfect_freeze_green_bullet_temperament);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 72 + YR, "#" + perfect_freeze_yellow_bullet_color);
        renderPower(graphics, 72, perfect_freeze_yellow_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 72 + YR, perfect_freeze_yellow_bullet_temperament);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 92 + YR, "#" + perfect_freeze_orange_bullet_color);
        renderPower(graphics, 92, perfect_freeze_orange_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 92 + YR, perfect_freeze_orange_bullet_temperament);
    }
}
