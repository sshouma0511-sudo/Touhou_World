package com.touhou_world.touhou_world_mod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.client.gui.SpellCard.*;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.awt.*;

public class SpellCardScreen extends Screen {

    public static String PageName = "Top";

    private static final ResourceLocation BG_TEXTURE =
            new ResourceLocation("touhou_world", "textures/gui/spell_card_menu.png");

    private static final ResourceLocation BG_BULLET_SMALL_M =
            new ResourceLocation("touhou_world", "textures/gui/small_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_SMALL_O =
            new ResourceLocation("touhou_world", "textures/gui/small_bullet_out.png");
    private static final ResourceLocation BG_BULLET_NORMAL_M =
            new ResourceLocation("touhou_world", "textures/gui/normal_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_NORMAL_O =
            new ResourceLocation("touhou_world", "textures/gui/normal_bullet_out.png");
    private static final ResourceLocation BG_BULLET_BIG_M =
            new ResourceLocation("touhou_world", "textures/gui/big_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_BIG_O =
            new ResourceLocation("touhou_world", "textures/gui/big_bullet_out.png");
    private static final ResourceLocation BG_BULLET_AURA_M =
            new ResourceLocation("touhou_world", "textures/gui/aura_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_AURA_O =
            new ResourceLocation("touhou_world", "textures/gui/aura_bullet_out.png");
    private static final ResourceLocation BG_BULLET_RICE_M =
            new ResourceLocation("touhou_world", "textures/gui/rice_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_RICE_O =
            new ResourceLocation("touhou_world", "textures/gui/rice_bullet_out.png");
    private static final ResourceLocation BG_BULLET_FLAME_M =
            new ResourceLocation("touhou_world", "textures/gui/flame_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_FLAME_O =
            new ResourceLocation("touhou_world", "textures/gui/flame_bullet_out.png");
    private static final ResourceLocation BG_BULLET_KNIFE_M =
            new ResourceLocation("touhou_world", "textures/gui/knife_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_KNIFE_O =
            new ResourceLocation("touhou_world", "textures/gui/knife_bullet_out.png");
    private static final ResourceLocation BG_BULLET_CRYSTAL =
            new ResourceLocation("touhou_world", "textures/gui/crystal_bullet.png");
    private static final ResourceLocation BG_BULLET_PEERLESS_SEAL_M =
            new ResourceLocation("touhou_world", "textures/gui/normal_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_PEERLESS_SEAL_O =
            new ResourceLocation("touhou_world", "textures/gui/normal_bullet_out.png");
    private static final ResourceLocation BG_NORMAL_LASER =
            new ResourceLocation("touhou_world", "textures/gui/normal_laser.png");
    private static final ResourceLocation BG_SPECIAL_LASER_M =
            new ResourceLocation("touhou_world", "textures/gui/special_laser_mid.png");
    private static final ResourceLocation BG_SPECIAL_LASER_O =
            new ResourceLocation("touhou_world", "textures/gui/special_laser_out.png");

    private static final ResourceLocation BG_MU =
            new ResourceLocation("touhou_world", "textures/gui/mu.png");
    private static final ResourceLocation BG_NITI =
            new ResourceLocation("touhou_world", "textures/gui/niti.png");
    private static final ResourceLocation BG_GETU =
            new ResourceLocation("touhou_world", "textures/gui/getu.png");
    private static final ResourceLocation BG_KA =
            new ResourceLocation("touhou_world", "textures/gui/ka.png");
    private static final ResourceLocation BG_SUI =
            new ResourceLocation("touhou_world", "textures/gui/sui.png");
    private static final ResourceLocation BG_MOKU =
            new ResourceLocation("touhou_world", "textures/gui/moku.png");
    private static final ResourceLocation BG_KIN =
            new ResourceLocation("touhou_world", "textures/gui/kin.png");
    private static final ResourceLocation BG_DO =
            new ResourceLocation("touhou_world", "textures/gui/do.png");

    private final int imageWidth = 192;  // 画像の幅
    private final int imageHeight = 256; // 画像の高さ

    public SpellCardScreen() {
        super(Component.literal("Spell Card"));
    }

    private static String powerTras(String string) {
        String powerTex = "";
        if ("陰気".equals(string)) powerTex = "dark";
        if ("陽気".equals(string)) powerTex = "light";
        return powerTex;
    }
    private static int powerCol(String string) {
        int powerColor = 0;
        if ("陰気".equals(string)) powerColor = 0x000000;
        if ("陽気".equals(string)) powerColor = 0xFFFFFF;
        return powerColor;
    }

    public static int X;
    public static int XE;
    public static int Y;
    public static int YE;
    public static final int YR = 35;
    public static Font FONT;
    public static int WIDTH;
    public static int HEIGHT;
    //[Reimu]
    //PEERLESS_SEAL
    private static final String peerless_seal_magenta_bullet_color = SpellcardData.PEERLESS_SEAL.bullet("magenta_bullet").color;
    private static final String peerless_seal_magenta_bullet_temperament = SpellcardData.PEERLESS_SEAL.bullet("magenta_bullet").temperament;
    private static final String peerless_seal_magenta_bullet_power = SpellcardData.PEERLESS_SEAL.bullet("magenta_bullet").power;
    private static final String peerless_seal_yellow_bullet_color = SpellcardData.PEERLESS_SEAL.bullet("yellow_bullet").color;
    private static final String peerless_seal_yellow_bullet_temperament = SpellcardData.PEERLESS_SEAL.bullet("yellow_bullet").temperament;
    private static final String peerless_seal_yellow_bullet_power = SpellcardData.PEERLESS_SEAL.bullet("yellow_bullet").power;
    private static final String peerless_seal_cyan_bullet_color = SpellcardData.PEERLESS_SEAL.bullet("cyan_bullet").color;
    private static final String peerless_seal_cyan_bullet_temperament = SpellcardData.PEERLESS_SEAL.bullet("cyan_bullet").temperament;
    private static final String peerless_seal_cyan_bullet_power = SpellcardData.PEERLESS_SEAL.bullet("cyan_bullet").power;

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        var player = Minecraft.getInstance().player;

        // 背景を暗くする（任意）
        this.renderBackground(graphics);

        // 画面中央に配置するための座標
        X = (this.width - imageWidth) / 2;
        XE = (this.width + imageWidth) / 2;
        Y = (this.height - imageHeight) / 2;
        YE = (this.height + imageHeight) / 2;
        Minecraft mc = Minecraft.getInstance();
        FONT = mc.font;
        WIDTH = mc.getWindow().getGuiScaledWidth();
        HEIGHT = mc.getWindow().getGuiScaledHeight();
        RenderSystem.setShaderTexture(0, BG_TEXTURE);
        graphics.blit(BG_TEXTURE, X, Y, 0, 0, imageWidth, imageHeight);
        graphics.drawCenteredString(this.font, "Spell Card Information", this.width / 2, Y + 10, 0xFFFFFF);
        if (player == null) return;
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            Component text;
            int textWidth;
            //Reimu
            if ("peerless_seal".equals(PageName)) {
                graphics.drawCenteredString(this.font, Component.translatable("spell_card.touhou_world.peerless_seal"), this.width / 2, Y + 25, 0xFFFFFF);
                //
                renderPeerlessSealBullet(graphics, X - 8 + 20, Y - 8 + 12 + YR, "#" + peerless_seal_magenta_bullet_color);
                renderPower(graphics, 12, peerless_seal_magenta_bullet_power);
                renderTemperament(graphics, XE - 64, Y - 8 + 12 + YR, peerless_seal_magenta_bullet_temperament);
                //
                renderPeerlessSealBullet(graphics, X - 8 + 20, Y - 8 + 32 + YR, "#" + peerless_seal_yellow_bullet_color);
                renderPower(graphics, 32, peerless_seal_yellow_bullet_power);
                renderTemperament(graphics, XE - 64, Y - 8 + 32 + YR, peerless_seal_yellow_bullet_temperament);
                //
                renderPeerlessSealBullet(graphics, X - 8 + 20, Y - 8 + 52 + YR, "#" + peerless_seal_cyan_bullet_color);
                renderPower(graphics, 52, peerless_seal_cyan_bullet_power);
                renderTemperament(graphics, XE - 64, Y - 8 + 52 + YR, peerless_seal_cyan_bullet_temperament);
            }
            //Rumia
            if ("night_birds".equals(PageName)) RumiaScreen.nightBirds(graphics);
            if ("demarcation".equals(PageName)) RumiaScreen.demarcation(graphics);
            if ("moonlight_ray".equals(PageName)) RumiaScreen.moonlightRay(graphics);
            //Cirno
            if ("icicle_fall".equals(PageName)) CirnoScreen.icicleFall(graphics);
            if ("perfect_freeze".equals(PageName)) CirnoScreen.perfectFreeze(graphics);
            //Meirin
            if ("resplendent_elegance".equals(PageName)) MeirinScreen.resplendentElegance(graphics);
            if ("chime_of_the_rainbow_breeze".equals(PageName)) MeirinScreen.chimeOfTheRainbowBreeze(graphics);
            if ("prismatic_cyclone".equals(PageName)) MeirinScreen.prismaticCyclone(graphics);
            //Patchouli
            if ("agni_shine".equals(PageName)) PatchouliScreen.agniShine(graphics);
            if ("lazy_trilliton".equals(PageName)) PatchouliScreen.lazyTrilliton(graphics);
            if ("lava_cromleck".equals(PageName)) PatchouliScreen.lavaCromleck(graphics);
            if ("mercury_poison".equals(PageName)) PatchouliScreen.mercuryPoison(graphics);
            //Remilia
            if ("star_of_david".equals(PageName)) RemiliaScreen.starOfDavid(graphics);
            if ("crimson_underworld".equals(PageName)) RemiliaScreen.crimsonUnderworld(graphics);
            if ("the_curse_of_vlad_tepesh".equals(PageName)) RemiliaScreen.theCurseOfVladTepesh(graphics);
            if ("scarlet_shoot".equals(PageName)) RemiliaScreen.scarletShoot(graphics);
            if ("red_magic".equals(PageName)) RemiliaScreen.redMagic(graphics);
            //Flandre
            if ("cranberry_trap".equals(PageName)) FlandreScreen.cranberry_trap(graphics);
            if ("levatein".equals(PageName)) FlandreScreen.levatein(graphics);
            if ("four_of_a_kind".equals(PageName)) FlandreScreen.four_of_a_kind(graphics);
            if ("kagome_kagome".equals(PageName)) FlandreScreen.kagome_kagome(graphics);
            if ("love_maze".equals(PageName)) FlandreScreen.love_maze(graphics);
            if ("star_bow_break".equals(PageName)) FlandreScreen.star_bow_break(graphics);
            if ("catadioptric".equals(PageName)) FlandreScreen.catadioptric(graphics);
            if ("the_clock_that_marks_the_past".equals(PageName)) FlandreScreen.the_clock_that_marks_the_past(graphics);
            if ("and_then_there_were_none".equals(PageName)) FlandreScreen.and_then_there_were_none(graphics);
            if ("the_ripple_of_495".equals(PageName)) FlandreScreen.the_ripple_of_495(graphics);
        });

        super.render(graphics, mouseX, mouseY, partialTicks);
    }

    public static void renderPower(GuiGraphics graphics, int y, String power) {
        Minecraft mc = Minecraft.getInstance();
        Component text = Component.translatable("gui.touhou_world.bullet_power_type." + powerTras(power));
        int textWidth = mc.font.width(text);
        int yR = 35;
        graphics.drawCenteredString(mc.font, text, X + textWidth / 2 + 40, Y - 4 + y + YR, powerCol(power));
    }
    public static void renderTemperament (GuiGraphics graphics, int x, int y, String temperament) {
        PoseStack poseStack = graphics.pose();
        ResourceLocation TEMPERAMENT = BG_MU;
        if ("Niti".equals(temperament)) TEMPERAMENT = BG_NITI;
        if ("Getu".equals(temperament)) TEMPERAMENT = BG_GETU;
        if ("Ka".equals(temperament)) TEMPERAMENT = BG_KA;
        if ("Sui".equals(temperament)) TEMPERAMENT = BG_SUI;
        if ("Moku".equals(temperament)) TEMPERAMENT = BG_MOKU;
        if ("Kin".equals(temperament)) TEMPERAMENT = BG_KIN;
        if ("Do".equals(temperament)) TEMPERAMENT = BG_DO;
        poseStack.pushPose();
        poseStack.scale(0.5F, 0.5F, 1.0F);
        RenderSystem.setShaderTexture(0, TEMPERAMENT);
        graphics.blit(TEMPERAMENT, x*2, y*2, 0, 0, 32, 32, 32, 32);
        poseStack.popPose();
    }
    public static void renderSmallBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_SMALL_O);
        graphics.blit(BG_BULLET_SMALL_O, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_BULLET_SMALL_M);
        graphics.blit(BG_BULLET_SMALL_M, x, y, 0, 0, 16, 16, 16, 16);
    }
    public static void renderNormalBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_NORMAL_O);
        graphics.blit(BG_BULLET_NORMAL_O, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_BULLET_NORMAL_M);
        graphics.blit(BG_BULLET_NORMAL_M, x, y, 0, 0, 16, 16, 16, 16);
    }
    public static void renderBigBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_BIG_M);
        graphics.blit(BG_BULLET_BIG_M, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_BULLET_BIG_O);
        graphics.blit(BG_BULLET_BIG_O, x, y, 0, 0, 16, 16, 16, 16);
    }
    public static void renderAuraBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_AURA_O);
        graphics.blit(BG_BULLET_AURA_O, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_BULLET_AURA_M);
        graphics.blit(BG_BULLET_AURA_M, x, y, 0, 0, 16, 16, 16, 16);
    }
    public static void renderRiceBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_RICE_O);
        graphics.blit(BG_BULLET_RICE_O, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_BULLET_RICE_M);
        graphics.blit(BG_BULLET_RICE_M, x, y, 0, 0, 16, 16, 16, 16);
    }
    public static void renderCrystalBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_CRYSTAL);
        graphics.blit(BG_BULLET_CRYSTAL, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
    }
    public static void renderFlameBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_FLAME_O);
        graphics.blit(BG_BULLET_FLAME_O, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_BULLET_FLAME_M);
        graphics.blit(BG_BULLET_FLAME_M, x, y, 0, 0, 16, 16, 16, 16);
    }
    public static void renderKnifeBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_KNIFE_O);
        graphics.blit(BG_BULLET_KNIFE_O, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_BULLET_KNIFE_M);
        graphics.blit(BG_BULLET_KNIFE_M, x, y, 0, 0, 16, 16, 16, 16);
    }
    public static void renderPeerlessSealBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_AURA_O);
        graphics.blit(BG_BULLET_PEERLESS_SEAL_O, x, y, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_BULLET_AURA_M);
        graphics.blit(BG_BULLET_PEERLESS_SEAL_M, x, y, 0, 0, 16, 16, 16, 16);
    }
    public static void renderNormalLaser (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_NORMAL_LASER);
        graphics.blit(BG_NORMAL_LASER, x, y, 0, 0, 32, 16, 32, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
    }
    public static void renderSpecialLaser (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_SPECIAL_LASER_O);
        graphics.blit(BG_SPECIAL_LASER_O, x, y, 0, 0, 32, 16, 32, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BG_SPECIAL_LASER_M);
        graphics.blit(BG_SPECIAL_LASER_M, x, y, 0, 0, 32, 16, 32, 16);
    }

    private static int[] getColor(String hex) {
        int r = Integer.parseInt(hex.substring(1, 3), 16);
        int g = Integer.parseInt(hex.substring(3, 5), 16);
        int b = Integer.parseInt(hex.substring(5, 7), 16);
        return new int[]{r, g, b};
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
