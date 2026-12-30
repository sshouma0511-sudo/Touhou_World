package com.touhou_world.touhou_world_mod.client.gui.SpellCard;

import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.*;
import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.X;
import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.XE;
import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.Y;
import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.YR;
import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.renderPower;
import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.renderSmallBullet;
import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.renderSpecialLaser;
import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.renderTemperament;

public class FlandreScreen {
    //CRANBERRY_TRAP
    private static final String cranberry_trap_purple_bullet_color = SpellcardData.CRANBERRY_TRAP.bullet("purple_bullet").color;
    private static final String cranberry_trap_purple_bullet_temperament = SpellcardData.CRANBERRY_TRAP.bullet("purple_bullet").temperament;
    private static final String cranberry_trap_purple_bullet_power = SpellcardData.CRANBERRY_TRAP.bullet("purple_bullet").power;
    private static final String cranberry_trap_blue_bullet_color = SpellcardData.CRANBERRY_TRAP.bullet("blue_bullet").color;
    private static final String cranberry_trap_blue_bullet_temperament = SpellcardData.CRANBERRY_TRAP.bullet("blue_bullet").temperament;
    private static final String cranberry_trap_blue_bullet_power = SpellcardData.CRANBERRY_TRAP.bullet("blue_bullet").power;
    public static void cranberry_trap(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.cranberry_trap"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + cranberry_trap_purple_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, cranberry_trap_purple_bullet_temperament);
        renderPower(graphics, y, cranberry_trap_purple_bullet_power);
        //
        y += 20;
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + cranberry_trap_blue_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, cranberry_trap_blue_bullet_temperament);
        renderPower(graphics, y, cranberry_trap_blue_bullet_power);
    }
    //LEVATEIN
    private static final String levatein_special_laser_color = SpellcardData.LEVATEIN.bullet("special_laser").color;
    private static final String levatein_special_laser_temperament = SpellcardData.LEVATEIN.bullet("special_laser").temperament;
    private static final String levatein_special_laser_power = SpellcardData.LEVATEIN.bullet("special_laser").power;
    private static final String levatein_rice_bullet_color = SpellcardData.LEVATEIN.bullet("rice_bullet").color;
    private static final String levatein_rice_bullet_temperament = SpellcardData.LEVATEIN.bullet("rice_bullet").temperament;
    private static final String levatein_rice_bullet_power = SpellcardData.LEVATEIN.bullet("rice_bullet").power;
    public static void levatein(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.levatein"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderSpecialLaser(graphics, X - 16 + 20, Y - 8 + y + YR, "#" + levatein_special_laser_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, levatein_special_laser_temperament);
        renderPower(graphics, y, levatein_special_laser_power);
        //
        y += 20;
        renderRiceBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + levatein_rice_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, levatein_rice_bullet_temperament);
        renderPower(graphics, y, levatein_rice_bullet_power);
    }
    //FOUR_OF_A_KIND
    private static final String four_of_a_kind_rice_bullet_color = SpellcardData.FOUR_OF_A_KIND.bullet("rice_bullet").color;
    private static final String four_of_a_kind_rice_bullet_temperament = SpellcardData.FOUR_OF_A_KIND.bullet("rice_bullet").temperament;
    private static final String four_of_a_kind_rice_bullet_power = SpellcardData.FOUR_OF_A_KIND.bullet("rice_bullet").power;
    private static final String four_of_a_kind_yellow_bullet_color = SpellcardData.FOUR_OF_A_KIND.bullet("yellow_bullet").color;
    private static final String four_of_a_kind_yellow_bullet_temperament = SpellcardData.FOUR_OF_A_KIND.bullet("yellow_bullet").temperament;
    private static final String four_of_a_kind_yellow_bullet_power = SpellcardData.FOUR_OF_A_KIND.bullet("yellow_bullet").power;
    private static final String four_of_a_kind_green_bullet_color = SpellcardData.FOUR_OF_A_KIND.bullet("green_bullet").color;
    private static final String four_of_a_kind_green_bullet_temperament = SpellcardData.FOUR_OF_A_KIND.bullet("green_bullet").temperament;
    private static final String four_of_a_kind_green_bullet_power = SpellcardData.FOUR_OF_A_KIND.bullet("green_bullet").power;
    private static final String four_of_a_kind_blue_bullet_color = SpellcardData.FOUR_OF_A_KIND.bullet("blue_bullet").color;
    private static final String four_of_a_kind_blue_bullet_temperament = SpellcardData.FOUR_OF_A_KIND.bullet("blue_bullet").temperament;
    private static final String four_of_a_kind_blue_bullet_power = SpellcardData.FOUR_OF_A_KIND.bullet("blue_bullet").power;
    public static void four_of_a_kind(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.four_of_a_kind"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderRiceBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + four_of_a_kind_rice_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, four_of_a_kind_rice_bullet_temperament);
        renderPower(graphics, y, four_of_a_kind_rice_bullet_power);
        //
        y += 20;
        renderNormalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + four_of_a_kind_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, four_of_a_kind_yellow_bullet_temperament);
        renderPower(graphics, y, four_of_a_kind_yellow_bullet_power);
        //
        y += 20;
        renderNormalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + four_of_a_kind_green_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, four_of_a_kind_green_bullet_temperament);
        renderPower(graphics, y, four_of_a_kind_green_bullet_power);
        //
        y += 20;
        renderNormalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + four_of_a_kind_blue_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, four_of_a_kind_blue_bullet_temperament);
        renderPower(graphics, y, four_of_a_kind_blue_bullet_power);
    }
    //KAGOME_KAGOME
    private static final String kagome_kagome_green_bullet_color = SpellcardData.KAGOME_KAGOME.bullet("green_bullet").color;
    private static final String kagome_kagome_green_bullet_temperament = SpellcardData.KAGOME_KAGOME.bullet("green_bullet").temperament;
    private static final String kagome_kagome_green_bullet_power = SpellcardData.KAGOME_KAGOME.bullet("green_bullet").power;
    private static final String kagome_kagome_yellow_bullet_color = SpellcardData.KAGOME_KAGOME.bullet("yellow_bullet").color;
    private static final String kagome_kagome_yellow_bullet_temperament = SpellcardData.KAGOME_KAGOME.bullet("yellow_bullet").temperament;
    private static final String kagome_kagome_yellow_bullet_power = SpellcardData.KAGOME_KAGOME.bullet("yellow_bullet").power;
    public static void kagome_kagome(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.kagome_kagome"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + kagome_kagome_green_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, kagome_kagome_green_bullet_temperament);
        renderPower(graphics, y, kagome_kagome_green_bullet_power);
        //
        y += 20;
        renderBigBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + kagome_kagome_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, kagome_kagome_yellow_bullet_temperament);
        renderPower(graphics, y, kagome_kagome_yellow_bullet_power);
    }
    //LOVE_MAZE
    private static final String love_maze_cyan_bullet_color = SpellcardData.LOVE_MAZE.bullet("cyan_bullet").color;
    private static final String love_maze_cyan_bullet_temperament = SpellcardData.LOVE_MAZE.bullet("cyan_bullet").temperament;
    private static final String love_maze_cyan_bullet_power = SpellcardData.LOVE_MAZE.bullet("cyan_bullet").power;
    private static final String love_maze_blue_bullet_color = SpellcardData.LOVE_MAZE.bullet("blue_bullet").color;
    private static final String love_maze_blue_bullet_temperament = SpellcardData.LOVE_MAZE.bullet("blue_bullet").temperament;
    private static final String love_maze_blue_bullet_power = SpellcardData.LOVE_MAZE.bullet("blue_bullet").power;
    private static final String love_maze_yellow_bullet_color = SpellcardData.LOVE_MAZE.bullet("yellow_bullet").color;
    private static final String love_maze_yellow_bullet_temperament = SpellcardData.LOVE_MAZE.bullet("yellow_bullet").temperament;
    private static final String love_maze_yellow_bullet_power = SpellcardData.LOVE_MAZE.bullet("yellow_bullet").power;
    private static final String love_maze_red_bullet_color = SpellcardData.LOVE_MAZE.bullet("red_bullet").color;
    private static final String love_maze_red_bullet_temperament = SpellcardData.LOVE_MAZE.bullet("red_bullet").temperament;
    private static final String love_maze_red_bullet_power = SpellcardData.LOVE_MAZE.bullet("red_bullet").power;
    public static void love_maze(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.love_maze"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderRiceBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + love_maze_cyan_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, love_maze_cyan_bullet_temperament);
        renderPower(graphics, y, love_maze_cyan_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + love_maze_blue_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, love_maze_blue_bullet_temperament);
        renderPower(graphics, y, love_maze_blue_bullet_power);
        //
        y += 20;
        renderRiceBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + love_maze_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, love_maze_yellow_bullet_temperament);
        renderPower(graphics, y, love_maze_yellow_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + love_maze_red_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, love_maze_red_bullet_temperament);
        renderPower(graphics, y, love_maze_red_bullet_power);
    }
    //STAR_BOW_BREAK
    private static final String star_bow_break_purple_bullet_color = SpellcardData.STAR_BOW_BREAK.bullet("purple_bullet").color;
    private static final String star_bow_break_purple_bullet_temperament = SpellcardData.STAR_BOW_BREAK.bullet("purple_bullet").temperament;
    private static final String star_bow_break_purple_bullet_power = SpellcardData.STAR_BOW_BREAK.bullet("purple_bullet").power;
    private static final String star_bow_break_blue_bullet_color = SpellcardData.STAR_BOW_BREAK.bullet("blue_bullet").color;
    private static final String star_bow_break_blue_bullet_temperament = SpellcardData.STAR_BOW_BREAK.bullet("blue_bullet").temperament;
    private static final String star_bow_break_blue_bullet_power = SpellcardData.STAR_BOW_BREAK.bullet("blue_bullet").power;
    private static final String star_bow_break_cyan_bullet_color = SpellcardData.STAR_BOW_BREAK.bullet("cyan_bullet").color;
    private static final String star_bow_break_cyan_bullet_temperament = SpellcardData.STAR_BOW_BREAK.bullet("cyan_bullet").temperament;
    private static final String star_bow_break_cyan_bullet_power = SpellcardData.STAR_BOW_BREAK.bullet("cyan_bullet").power;
    private static final String star_bow_break_green_bullet_color = SpellcardData.STAR_BOW_BREAK.bullet("green_bullet").color;
    private static final String star_bow_break_green_bullet_temperament = SpellcardData.STAR_BOW_BREAK.bullet("green_bullet").temperament;
    private static final String star_bow_break_green_bullet_power = SpellcardData.STAR_BOW_BREAK.bullet("green_bullet").power;
    private static final String star_bow_break_yellow_bullet_color = SpellcardData.STAR_BOW_BREAK.bullet("yellow_bullet").color;
    private static final String star_bow_break_yellow_bullet_temperament = SpellcardData.STAR_BOW_BREAK.bullet("yellow_bullet").temperament;
    private static final String star_bow_break_yellow_bullet_power = SpellcardData.STAR_BOW_BREAK.bullet("yellow_bullet").power;
    private static final String star_bow_break_red_bullet_color = SpellcardData.STAR_BOW_BREAK.bullet("red_bullet").color;
    private static final String star_bow_break_red_bullet_temperament = SpellcardData.STAR_BOW_BREAK.bullet("red_bullet").temperament;
    private static final String star_bow_break_red_bullet_power = SpellcardData.STAR_BOW_BREAK.bullet("red_bullet").power;
    public static void star_bow_break(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.star_bow_break"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + star_bow_break_purple_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, star_bow_break_purple_bullet_temperament);
        renderPower(graphics, y, star_bow_break_purple_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + star_bow_break_blue_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, star_bow_break_blue_bullet_temperament);
        renderPower(graphics, y, star_bow_break_blue_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + star_bow_break_cyan_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, star_bow_break_cyan_bullet_temperament);
        renderPower(graphics, y, star_bow_break_cyan_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + star_bow_break_green_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, star_bow_break_green_bullet_temperament);
        renderPower(graphics, y, star_bow_break_green_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + star_bow_break_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, star_bow_break_yellow_bullet_temperament);
        renderPower(graphics, y, star_bow_break_yellow_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + star_bow_break_red_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, star_bow_break_red_bullet_temperament);
        renderPower(graphics, y, star_bow_break_red_bullet_power);
    }
    //CATADIOPTRIC
    private static final String catadioptric_big_bullet_color = SpellcardData.CATADIOPTRIC.bullet("big_bullet").color;
    private static final String catadioptric_big_bullet_temperament = SpellcardData.CATADIOPTRIC.bullet("big_bullet").temperament;
    private static final String catadioptric_big_bullet_power = SpellcardData.CATADIOPTRIC.bullet("big_bullet").power;
    private static final String catadioptric_normal_bullet_color = SpellcardData.CATADIOPTRIC.bullet("normal_bullet").color;
    private static final String catadioptric_normal_bullet_temperament = SpellcardData.CATADIOPTRIC.bullet("normal_bullet").temperament;
    private static final String catadioptric_normal_bullet_power = SpellcardData.CATADIOPTRIC.bullet("normal_bullet").power;
    private static final String catadioptric_aura_bullet_color = SpellcardData.CATADIOPTRIC.bullet("aura_bullet").color;
    private static final String catadioptric_aura_bullet_temperament = SpellcardData.CATADIOPTRIC.bullet("aura_bullet").temperament;
    private static final String catadioptric_aura_bullet_power = SpellcardData.CATADIOPTRIC.bullet("aura_bullet").power;
    public static void catadioptric(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.catadioptric"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderBigBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + catadioptric_big_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, catadioptric_big_bullet_temperament);
        renderPower(graphics, y, catadioptric_big_bullet_power);
        //
        y += 20;
        renderNormalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + catadioptric_normal_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, catadioptric_normal_bullet_temperament);
        renderPower(graphics, y, catadioptric_normal_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + catadioptric_aura_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, catadioptric_aura_bullet_temperament);
        renderPower(graphics, y, catadioptric_aura_bullet_power);
    }
    //THE_CLOCK_THAT_MARKS_THE_PAST
    private static final String the_clock_that_marks_the_past_special_laser_color = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("special_laser").color;
    private static final String the_clock_that_marks_the_past_special_laser_temperament = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("special_laser").temperament;
    private static final String the_clock_that_marks_the_past_special_laser_power = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("special_laser").power;
    private static final String the_clock_that_marks_the_past_small_bullet_color = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("small_bullet").color;
    private static final String the_clock_that_marks_the_past_small_bullet_temperament = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("small_bullet").temperament;
    private static final String the_clock_that_marks_the_past_small_bullet_power = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("small_bullet").power;
    public static void the_clock_that_marks_the_past(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.the_clock_that_marks_the_past"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderSpecialLaser(graphics, X - 16 + 20, Y - 8 + y + YR, "#" + the_clock_that_marks_the_past_special_laser_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, the_clock_that_marks_the_past_special_laser_temperament);
        renderPower(graphics, y, the_clock_that_marks_the_past_special_laser_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + the_clock_that_marks_the_past_small_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, the_clock_that_marks_the_past_small_bullet_temperament);
        renderPower(graphics, y, the_clock_that_marks_the_past_small_bullet_power);
    }
    //AND_THEN_THERE_WERE_NONE
    private static final String and_then_there_were_none_small_bullet_color = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("small_bullet").color;
    private static final String and_then_there_were_none_small_bullet_temperament = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("small_bullet").temperament;
    private static final String and_then_there_were_none_small_bullet_power = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("small_bullet").power;
    private static final String and_then_there_were_none_red_bullet_color = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("red_bullet").color;
    private static final String and_then_there_were_none_red_bullet_temperament = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("red_bullet").temperament;
    private static final String and_then_there_were_none_red_bullet_power = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("red_bullet").power;
    private static final String and_then_there_were_none_blue_bullet_color = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("blue_bullet").color;
    private static final String and_then_there_were_none_blue_bullet_temperament = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("blue_bullet").temperament;
    private static final String and_then_there_were_none_blue_bullet_power = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("blue_bullet").power;
    private static final String and_then_there_were_none_green_bullet_color = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("green_bullet").color;
    private static final String and_then_there_were_none_green_bullet_temperament = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("green_bullet").temperament;
    private static final String and_then_there_were_none_green_bullet_power = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("green_bullet").power;
    private static final String and_then_there_were_none_orange_bullet_color = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("orange_bullet").color;
    private static final String and_then_there_were_none_orange_bullet_temperament = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("orange_bullet").temperament;
    private static final String and_then_there_were_none_orange_bullet_power = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("orange_bullet").power;
    private static final String and_then_there_were_none_yellow_bullet_color = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("yellow_bullet").color;
    private static final String and_then_there_were_none_yellow_bullet_temperament = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("yellow_bullet").temperament;
    private static final String and_then_there_were_none_yellow_bullet_power = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("yellow_bullet").power;
    public static void and_then_there_were_none(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.and_then_there_were_none"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + and_then_there_were_none_small_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, and_then_there_were_none_small_bullet_temperament);
        renderPower(graphics, y, and_then_there_were_none_small_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + and_then_there_were_none_red_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, and_then_there_were_none_red_bullet_temperament);
        renderPower(graphics, y, and_then_there_were_none_red_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + and_then_there_were_none_blue_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, and_then_there_were_none_blue_bullet_temperament);
        renderPower(graphics, y, and_then_there_were_none_blue_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + and_then_there_were_none_green_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, and_then_there_were_none_green_bullet_temperament);
        renderPower(graphics, y, and_then_there_were_none_green_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + and_then_there_were_none_orange_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, and_then_there_were_none_orange_bullet_temperament);
        renderPower(graphics, y, and_then_there_were_none_orange_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + and_then_there_were_none_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, and_then_there_were_none_yellow_bullet_temperament);
        renderPower(graphics, y, and_then_there_were_none_yellow_bullet_power);
    }
    //THE_RIPPLE_OF_495
    private static final String the_ripple_of_495_the_ripple_of_rice_bullet_color = SpellcardData.THE_RIPPLE_OF_495.bullet("rice_bullet").color;
    private static final String the_ripple_of_495_the_ripple_of_rice_bullet_temperament = SpellcardData.THE_RIPPLE_OF_495.bullet("rice_bullet").temperament;
    private static final String the_ripple_of_495_the_ripple_of_rice_bullet_power = SpellcardData.THE_RIPPLE_OF_495.bullet("rice_bullet").power;
    public static void the_ripple_of_495(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.the_ripple_of_495"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderRiceBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + the_ripple_of_495_the_ripple_of_rice_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, the_ripple_of_495_the_ripple_of_rice_bullet_temperament);
        renderPower(graphics, y, the_ripple_of_495_the_ripple_of_rice_bullet_power);
    }
}
