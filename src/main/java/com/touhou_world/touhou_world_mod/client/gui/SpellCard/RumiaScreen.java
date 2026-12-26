package com.touhou_world.touhou_world_mod.client.gui.SpellCard;

import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.*;

public class RumiaScreen {
    //NIGHT_BIRDS
    private static final String night_birds_blue_bullet_color = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").color;
    private static final String night_birds_blue_bullet_temperament = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").temperament;
    private static final String night_birds_blue_bullet_power = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").power;
    private static final String night_birds_cyan_bullet_color = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").color;
    private static final String night_birds_cyan_bullet_temperament = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").temperament;
    private static final String night_birds_cyan_bullet_power = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").power;
    public static void nightBirds(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.night_birds"), WIDTH / 2, Y + 25, 0xFFFFFF);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 12 + YR, "#" + night_birds_blue_bullet_color);
        renderPower(graphics, 12, night_birds_blue_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 12 + YR, night_birds_blue_bullet_temperament);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 32 + YR, "#" + night_birds_cyan_bullet_color);
        renderPower(graphics, 32, night_birds_cyan_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 32 + YR, night_birds_cyan_bullet_temperament);
    }
    //DEMARCATION
    private static final String rice_cyan_bullet_color = SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").color;
    private static final String rice_cyan_bullet_temperament = SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").temperament;
    private static final String rice_cyan_bullet_power = SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").power;
    private static final String rice_green_bullet_color = SpellcardData.DEMARCATION.bullet("rice_green_bullet").color;
    private static final String rice_green_bullet_temperament = SpellcardData.DEMARCATION.bullet("rice_green_bullet").temperament;
    private static final String rice_green_bullet_power = SpellcardData.DEMARCATION.bullet("rice_green_bullet").power;
    private static final String aura_blue_bullet_color = SpellcardData.DEMARCATION.bullet("aura_blue_bullet").color;
    private static final String aura_blue_bullet_temperament = SpellcardData.DEMARCATION.bullet("aura_blue_bullet").temperament;
    private static final String aura_blue_bullet_power = SpellcardData.DEMARCATION.bullet("aura_blue_bullet").power;
    public static void demarcation(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.demarcation"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        renderRiceBullet(graphics, X - 8 + 20, Y - 8 + 12 + YR, "#" + rice_cyan_bullet_color);
        renderPower(graphics, 12, rice_cyan_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 12 + YR, rice_cyan_bullet_temperament);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 32 + YR, "#" + rice_green_bullet_color);
        renderPower(graphics, 32, rice_green_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 32 + YR, rice_green_bullet_temperament);
        //
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + 52 + YR, "#" + aura_blue_bullet_color);
        renderPower(graphics, 52, aura_blue_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 52 + YR, aura_blue_bullet_temperament);
    }
    //MOONLIGHT_RAY
    private static final String moonlight_ray_cyan_bullet_color = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").color;
    private static final String moonlight_ray_cyan_bullet_temperament = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").temperament;
    private static final String moonlight_ray_cyan_bullet_power = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").power;
    private static final String moonlight_ray_cyan_laser_color = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").color;
    private static final String moonlight_ray_cyan_laser_temperament = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").temperament;
    private static final String moonlight_ray_cyan_laser_power = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").power;
    public static void moonlightRay(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.moonlight_ray"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + 12 + YR, "#" + moonlight_ray_cyan_bullet_color);
        renderPower(graphics, 12, moonlight_ray_cyan_bullet_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 12 + YR, moonlight_ray_cyan_bullet_temperament);
        //
        renderNormalLaser(graphics, X - 16 + 20, Y - 8 + 32 + YR, "#" + moonlight_ray_cyan_laser_color);
        renderPower(graphics, 32, moonlight_ray_cyan_laser_power);
        renderTemperament(graphics, XE - 64, Y - 8 + 32 + YR, moonlight_ray_cyan_laser_temperament);
    }
}
