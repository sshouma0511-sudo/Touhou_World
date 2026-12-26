package com.touhou_world.touhou_world_mod.client.gui.SpellCard;

import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.*;

public class RemiliaScreen {
    //STAR_OF_DAVID
    private static final String star_of_david_small_bullet_color = SpellcardData.STAR_OF_DAVID.bullet("small_bullet").color;
    private static final String star_of_david_small_bullet_temperament = SpellcardData.STAR_OF_DAVID.bullet("small_bullet").temperament;
    private static final String star_of_david_small_bullet_power = SpellcardData.STAR_OF_DAVID.bullet("small_bullet").power;
    private static final String star_of_david_special_laser_color = SpellcardData.STAR_OF_DAVID.bullet("special_laser").color;
    private static final String star_of_david_special_laser_temperament = SpellcardData.STAR_OF_DAVID.bullet("special_laser").temperament;
    private static final String star_of_david_special_laser_power = SpellcardData.STAR_OF_DAVID.bullet("special_laser").power;
    public static void starOfDavid(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.star_of_david"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + star_of_david_small_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, star_of_david_small_bullet_temperament);
        renderPower(graphics, y, star_of_david_small_bullet_power);
        //
        y += 20;
        renderSpecialLaser(graphics, X - 16 + 20, Y - 8 + y + YR, "#" + star_of_david_special_laser_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, star_of_david_special_laser_temperament);
        renderPower(graphics, y, star_of_david_special_laser_power);
    }
    //CRIMSON_UNDERWORLD
    private static final String crimson_underworld_crystal_bullet_color = SpellcardData.CRIMSON_UNDERWORLD.bullet("crystal_bullet").color;
    private static final String crimson_underworld_crystal_bullet_temperament = SpellcardData.CRIMSON_UNDERWORLD.bullet("crystal_bullet").temperament;
    private static final String crimson_underworld_crystal_bullet_power = SpellcardData.CRIMSON_UNDERWORLD.bullet("crystal_bullet").power;
    public static void crimsonUnderworld(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.crimson_underworld"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderCrystalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + crimson_underworld_crystal_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, crimson_underworld_crystal_bullet_temperament);
        renderPower(graphics, y, crimson_underworld_crystal_bullet_power);
    }
    //THE_CURSE_OF_VLAD_TEPESH
    private static final String the_curse_of_vlad_tepesh_knife_bullet_color = SpellcardData.THE_CURSE_OF_VLAD_TEPESH.bullet("knife_bullet").color;
    private static final String the_curse_of_vlad_tepesh_knife_bullet_temperament = SpellcardData.THE_CURSE_OF_VLAD_TEPESH.bullet("knife_bullet").temperament;
    private static final String the_curse_of_vlad_tepesh_knife_bullet_power = SpellcardData.THE_CURSE_OF_VLAD_TEPESH.bullet("knife_bullet").power;
    private static final String the_curse_of_vlad_tepesh_small_bullet_color = SpellcardData.THE_CURSE_OF_VLAD_TEPESH.bullet("small_bullet").color;
    private static final String the_curse_of_vlad_tepesh_small_bullet_temperament = SpellcardData.THE_CURSE_OF_VLAD_TEPESH.bullet("small_bullet").temperament;
    private static final String the_curse_of_vlad_tepesh_small_bullet_power = SpellcardData.THE_CURSE_OF_VLAD_TEPESH.bullet("small_bullet").power;
    public static void theCurseOfVladTepesh(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.the_curse_of_vlad_tepesh"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderKnifeBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + the_curse_of_vlad_tepesh_knife_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, the_curse_of_vlad_tepesh_knife_bullet_temperament);
        renderPower(graphics, y, the_curse_of_vlad_tepesh_knife_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + the_curse_of_vlad_tepesh_small_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, the_curse_of_vlad_tepesh_small_bullet_temperament);
        renderPower(graphics, y, the_curse_of_vlad_tepesh_small_bullet_power);
    }
    //SCARLET_SHOOT
    private static final String scarlet_shoot_big_bullet_color = SpellcardData.SCARLET_SHOOT.bullet("big_bullet").color;
    private static final String scarlet_shoot_big_bullet_temperament = SpellcardData.SCARLET_SHOOT.bullet("big_bullet").temperament;
    private static final String scarlet_shoot_big_bullet_power = SpellcardData.SCARLET_SHOOT.bullet("big_bullet").power;
    private static final String scarlet_shoot_normal_bullet_color = SpellcardData.SCARLET_SHOOT.bullet("normal_bullet").color;
    private static final String scarlet_shoot_normal_bullet_temperament = SpellcardData.SCARLET_SHOOT.bullet("normal_bullet").temperament;
    private static final String scarlet_shoot_normal_bullet_power = SpellcardData.SCARLET_SHOOT.bullet("normal_bullet").power;
    private static final String scarlet_shoot_aura_bullet_color = SpellcardData.SCARLET_SHOOT.bullet("aura_bullet").color;
    private static final String scarlet_shoot_aura_bullet_temperament = SpellcardData.SCARLET_SHOOT.bullet("aura_bullet").temperament;
    private static final String scarlet_shoot_aura_bullet_power = SpellcardData.SCARLET_SHOOT.bullet("aura_bullet").power;
    public static void scarletShoot(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.scarlet_shoot"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderBigBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + scarlet_shoot_big_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, scarlet_shoot_big_bullet_temperament);
        renderPower(graphics, y, scarlet_shoot_big_bullet_power);
        //
        y += 20;
        renderNormalBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + scarlet_shoot_normal_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, scarlet_shoot_normal_bullet_temperament);
        renderPower(graphics, y, scarlet_shoot_normal_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + scarlet_shoot_aura_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, scarlet_shoot_aura_bullet_temperament);
        renderPower(graphics, y, scarlet_shoot_aura_bullet_power);
    }
    //RED_MAGIC
    private static final String red_magic_big_bullet_color = SpellcardData.RED_MAGIC.bullet("big_bullet").color;
    private static final String red_magic_big_bullet_temperament = SpellcardData.RED_MAGIC.bullet("big_bullet").temperament;
    private static final String red_magic_big_bullet_power = SpellcardData.RED_MAGIC.bullet("big_bullet").power;
    private static final String red_magic_small_bullet_color = SpellcardData.RED_MAGIC.bullet("small_bullet").color;
    private static final String red_magic_small_bullet_temperament = SpellcardData.RED_MAGIC.bullet("small_bullet").temperament;
    private static final String red_magic_small_bullet_power = SpellcardData.RED_MAGIC.bullet("small_bullet").power;
    public static void redMagic(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.red_magic"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderBigBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + red_magic_big_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, red_magic_big_bullet_temperament);
        renderPower(graphics, y, red_magic_big_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + red_magic_small_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, red_magic_small_bullet_temperament);
        renderPower(graphics, y, red_magic_small_bullet_power);
    }
}
