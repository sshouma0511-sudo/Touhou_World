package com.touhou_world.touhou_world_mod.client.gui.SpellCard;

import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.*;

public class MeirinScreen {
    //RESPLENDENT_ELEGANCE
    private static final String resplendent_elegance_yellow_bullet_color = SpellcardData.RESPLENDENT_ELEGANCE.bullet("yellow_bullet").color;
    private static final String resplendent_elegance_yellow_bullet_temperament = SpellcardData.RESPLENDENT_ELEGANCE.bullet("yellow_bullet").temperament;
    private static final String resplendent_elegance_yellow_bullet_power = SpellcardData.RESPLENDENT_ELEGANCE.bullet("yellow_bullet").power;
    private static final String resplendent_elegance_red_bullet_color = SpellcardData.RESPLENDENT_ELEGANCE.bullet("red_bullet").color;
    private static final String resplendent_elegance_red_bullet_temperament = SpellcardData.RESPLENDENT_ELEGANCE.bullet("red_bullet").temperament;
    private static final String resplendent_elegance_red_bullet_power = SpellcardData.RESPLENDENT_ELEGANCE.bullet("red_bullet").power;
    public static void resplendentElegance(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.resplendent_elegance"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + resplendent_elegance_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, resplendent_elegance_yellow_bullet_temperament);
        renderPower(graphics, y, resplendent_elegance_yellow_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + resplendent_elegance_red_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, resplendent_elegance_red_bullet_temperament);
        renderPower(graphics, y, resplendent_elegance_red_bullet_power);
    }
    //CHIME_OF_THE_RAINBOW_BREEZE
    private static final String chime_of_the_rainbow_breeze_purple_bullet_color = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("purple_bullet").color;
    private static final String chime_of_the_rainbow_breeze_purple_bullet_temperament = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("purple_bullet").temperament;
    private static final String chime_of_the_rainbow_breeze_purple_bullet_power = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("purple_bullet").power;
    private static final String chime_of_the_rainbow_breeze_blue_bullet_color = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("blue_bullet").color;
    private static final String chime_of_the_rainbow_breeze_blue_bullet_temperament = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("blue_bullet").temperament;
    private static final String chime_of_the_rainbow_breeze_blue_bullet_power = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("blue_bullet").power;
    private static final String chime_of_the_rainbow_breeze_cyan_bullet_color = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("cyan_bullet").color;
    private static final String chime_of_the_rainbow_breeze_cyan_bullet_temperament = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("cyan_bullet").temperament;
    private static final String chime_of_the_rainbow_breeze_cyan_bullet_power = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("cyan_bullet").power;
    private static final String chime_of_the_rainbow_breeze_lemon_bullet_color = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("lemon_bullet").color;
    private static final String chime_of_the_rainbow_breeze_lemon_bullet_temperament = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("lemon_bullet").temperament;
    private static final String chime_of_the_rainbow_breeze_lemon_bullet_power = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("lemon_bullet").power;
    private static final String chime_of_the_rainbow_breeze_yellow_bullet_color = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("yellow_bullet").color;
    private static final String chime_of_the_rainbow_breeze_yellow_bullet_temperament = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("yellow_bullet").temperament;
    private static final String chime_of_the_rainbow_breeze_yellow_bullet_power = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("yellow_bullet").power;
    private static final String chime_of_the_rainbow_breeze_orange_bullet_color = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("orange_bullet").color;
    private static final String chime_of_the_rainbow_breeze_orange_bullet_temperament = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("orange_bullet").temperament;
    private static final String chime_of_the_rainbow_breeze_orange_bullet_power = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("orange_bullet").power;
    private static final String chime_of_the_rainbow_breeze_red_bullet_color = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("red_bullet").color;
    private static final String chime_of_the_rainbow_breeze_red_bullet_temperament = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("red_bullet").temperament;
    private static final String chime_of_the_rainbow_breeze_red_bullet_power = SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("red_bullet").power;
    public static void chimeOfTheRainbowBreeze(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.chime_of_the_rainbow_breeze"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + chime_of_the_rainbow_breeze_purple_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, chime_of_the_rainbow_breeze_purple_bullet_temperament);
        renderPower(graphics, y, chime_of_the_rainbow_breeze_purple_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + chime_of_the_rainbow_breeze_blue_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, chime_of_the_rainbow_breeze_blue_bullet_temperament);
        renderPower(graphics, y, chime_of_the_rainbow_breeze_blue_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + chime_of_the_rainbow_breeze_cyan_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, chime_of_the_rainbow_breeze_cyan_bullet_temperament);
        renderPower(graphics, y, chime_of_the_rainbow_breeze_cyan_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + chime_of_the_rainbow_breeze_lemon_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, chime_of_the_rainbow_breeze_lemon_bullet_temperament);
        renderPower(graphics, y, chime_of_the_rainbow_breeze_lemon_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + chime_of_the_rainbow_breeze_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, chime_of_the_rainbow_breeze_yellow_bullet_temperament);
        renderPower(graphics, y, chime_of_the_rainbow_breeze_yellow_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + chime_of_the_rainbow_breeze_orange_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, chime_of_the_rainbow_breeze_orange_bullet_temperament);
        renderPower(graphics, y, chime_of_the_rainbow_breeze_orange_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + chime_of_the_rainbow_breeze_red_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, chime_of_the_rainbow_breeze_red_bullet_temperament);
        renderPower(graphics, y, chime_of_the_rainbow_breeze_red_bullet_power);
    }
    //CHIME_OF_THE_RAINBOW_BREEZE
    private static final String prismatic_cyclone_blue_bullet_color = SpellcardData.PRISMATIC_CYCLONE.bullet("blue_bullet").color;
    private static final String prismatic_cyclone_blue_bullet_temperament = SpellcardData.PRISMATIC_CYCLONE.bullet("blue_bullet").temperament;
    private static final String prismatic_cyclone_blue_bullet_power = SpellcardData.PRISMATIC_CYCLONE.bullet("blue_bullet").power;
    private static final String prismatic_cyclone_green_bullet_color = SpellcardData.PRISMATIC_CYCLONE.bullet("green_bullet").color;
    private static final String prismatic_cyclone_green_bullet_temperament = SpellcardData.PRISMATIC_CYCLONE.bullet("green_bullet").temperament;
    private static final String prismatic_cyclone_green_bullet_power = SpellcardData.PRISMATIC_CYCLONE.bullet("green_bullet").power;
    private static final String prismatic_cyclone_yellow_bullet_color = SpellcardData.PRISMATIC_CYCLONE.bullet("yellow_bullet").color;
    private static final String prismatic_cyclone_yellow_bullet_temperament = SpellcardData.PRISMATIC_CYCLONE.bullet("yellow_bullet").temperament;
    private static final String prismatic_cyclone_yellow_bullet_power = SpellcardData.PRISMATIC_CYCLONE.bullet("yellow_bullet").power;
    private static final String prismatic_cyclone_cyan_bullet_color = SpellcardData.PRISMATIC_CYCLONE.bullet("cyan_bullet").color;
    private static final String prismatic_cyclone_cyan_bullet_temperament = SpellcardData.PRISMATIC_CYCLONE.bullet("cyan_bullet").temperament;
    private static final String prismatic_cyclone_cyan_bullet_power = SpellcardData.PRISMATIC_CYCLONE.bullet("cyan_bullet").power;
    private static final String prismatic_cyclone_orange_bullet_color = SpellcardData.PRISMATIC_CYCLONE.bullet("orange_bullet").color;
    private static final String prismatic_cyclone_orange_bullet_temperament = SpellcardData.PRISMATIC_CYCLONE.bullet("orange_bullet").temperament;
    private static final String prismatic_cyclone_orange_bullet_power = SpellcardData.PRISMATIC_CYCLONE.bullet("orange_bullet").power;
    private static final String prismatic_cyclone_purple_bullet_color = SpellcardData.PRISMATIC_CYCLONE.bullet("purple_bullet").color;
    private static final String prismatic_cyclone_purple_bullet_temperament = SpellcardData.PRISMATIC_CYCLONE.bullet("purple_bullet").temperament;
    private static final String prismatic_cyclone_purple_bullet_power = SpellcardData.PRISMATIC_CYCLONE.bullet("purple_bullet").power;
    private static final String prismatic_cyclone_pink_bullet_color = SpellcardData.PRISMATIC_CYCLONE.bullet("pink_bullet").color;
    private static final String prismatic_cyclone_pink_bullet_temperament = SpellcardData.PRISMATIC_CYCLONE.bullet("pink_bullet").temperament;
    private static final String prismatic_cyclone_pink_bullet_power = SpellcardData.PRISMATIC_CYCLONE.bullet("pink_bullet").power;
    public static void prismaticCyclone(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.prismatic_cyclone"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + prismatic_cyclone_blue_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, prismatic_cyclone_blue_bullet_temperament);
        renderPower(graphics, y, prismatic_cyclone_blue_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + prismatic_cyclone_green_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, prismatic_cyclone_green_bullet_temperament);
        renderPower(graphics, y, prismatic_cyclone_green_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + prismatic_cyclone_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, prismatic_cyclone_yellow_bullet_temperament);
        renderPower(graphics, y, prismatic_cyclone_yellow_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + prismatic_cyclone_cyan_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, prismatic_cyclone_cyan_bullet_temperament);
        renderPower(graphics, y, prismatic_cyclone_cyan_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + prismatic_cyclone_orange_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, prismatic_cyclone_orange_bullet_temperament);
        renderPower(graphics, y, prismatic_cyclone_orange_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + prismatic_cyclone_purple_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, prismatic_cyclone_purple_bullet_temperament);
        renderPower(graphics, y, prismatic_cyclone_purple_bullet_power);
        //
        y += 20;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + prismatic_cyclone_pink_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, prismatic_cyclone_pink_bullet_temperament);
        renderPower(graphics, y, prismatic_cyclone_pink_bullet_power);
    }
}
