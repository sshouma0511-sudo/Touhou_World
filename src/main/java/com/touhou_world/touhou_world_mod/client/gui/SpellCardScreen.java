package com.touhou_world.touhou_world_mod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.Minecraft;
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
    private static final ResourceLocation BG_BULLET_CRYSTAL =
            new ResourceLocation("touhou_world", "textures/gui/crystal_bullet.png");
    private static final ResourceLocation BG_BULLET_PEERLESS_SEAL_M =
            new ResourceLocation("touhou_world", "textures/gui/normal_bullet_mid.png");
    private static final ResourceLocation BG_BULLET_PEERLESS_SEAL_O =
            new ResourceLocation("touhou_world", "textures/gui/normal_bullet_out.png");
    private static final ResourceLocation BG_NORMAL_LASER =
            new ResourceLocation("touhou_world", "textures/gui/normal_laser.png");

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

    private String powerTras (String string) {
        String powerTex = "";
        if ("陰気".equals(string)) powerTex = "dark";
        if ("陽気".equals(string)) powerTex = "light";
        return powerTex;
    }
    private int powerCol (String string) {
        int powerColor = 0;
        if ("陰気".equals(string)) powerColor = 0x000000;
        if ("陽気".equals(string)) powerColor = 0xFFFFFF;
        return powerColor;
    }

    private int x;
    private int xe;
    private int y;
    private int ye;
    private final int yR = 35;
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
    //[Rumia]
    //NIGHT_BIRDS
    private final String night_birds_blue_bullet_color = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").color;
    private final String night_birds_blue_bullet_temperament = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").temperament;
    private final String night_birds_blue_bullet_power = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").power;
    private final String night_birds_cyan_bullet_color = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").color;
    private final String night_birds_cyan_bullet_temperament = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").temperament;
    private final String night_birds_cyan_bullet_power = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").power;
    //DEMARCATION
    private final String rice_cyan_bullet_color = SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").color;
    private final String rice_cyan_bullet_temperament = SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").temperament;
    private final String rice_cyan_bullet_power = SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").power;
    private final String rice_green_bullet_color = SpellcardData.DEMARCATION.bullet("rice_green_bullet").color;
    private final String rice_green_bullet_temperament = SpellcardData.DEMARCATION.bullet("rice_green_bullet").temperament;
    private final String rice_green_bullet_power = SpellcardData.DEMARCATION.bullet("rice_green_bullet").power;
    private final String aura_blue_bullet_color = SpellcardData.DEMARCATION.bullet("aura_blue_bullet").color;
    private final String aura_blue_bullet_temperament = SpellcardData.DEMARCATION.bullet("aura_blue_bullet").temperament;
    private final String aura_blue_bullet_power = SpellcardData.DEMARCATION.bullet("aura_blue_bullet").power;
    //MOONLIGHT_RAY
    private final String moonlight_ray_cyan_bullet_color = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").color;
    private final String moonlight_ray_cyan_bullet_temperament = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").temperament;
    private final String moonlight_ray_cyan_bullet_power = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").power;
    private final String moonlight_ray_cyan_laser_color = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").color;
    private final String moonlight_ray_cyan_laser_temperament = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").temperament;
    private final String moonlight_ray_cyan_laser_power = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").power;
    //[Cirno]
    //ICICLE_FALL
    private final String icicle_fall_crystal_bullet_color = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").color;
    private final String icicle_fall_crystal_bullet_temperament = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").temperament;
    private final String icicle_fall_crystal_bullet_power = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").power;
    private final String icicle_fall_small_bullet_color = SpellcardData.ICICLE_FALL.bullet("small_bullet").color;
    private final String icicle_fall_small_bullet_temperament = SpellcardData.ICICLE_FALL.bullet("small_bullet").temperament;
    private final String icicle_fall_small_bullet_power = SpellcardData.ICICLE_FALL.bullet("small_bullet").power;
    //PERFECT_FREEZE
    private final String perfect_freeze_blue_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").color;
    private final String perfect_freeze_blue_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").temperament;
    private final String perfect_freeze_blue_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").power;
    private final String perfect_freeze_red_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("red_bullet").color;
    private final String perfect_freeze_red_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("red_bullet").temperament;
    private final String perfect_freeze_red_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("red_bullet").power;
    private final String perfect_freeze_green_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("green_bullet").color;
    private final String perfect_freeze_green_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("green_bullet").temperament;
    private final String perfect_freeze_green_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("green_bullet").power;
    private final String perfect_freeze_yellow_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").color;
    private final String perfect_freeze_yellow_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").temperament;
    private final String perfect_freeze_yellow_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").power;
    private final String perfect_freeze_orange_bullet_color = SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").color;
    private final String perfect_freeze_orange_bullet_temperament = SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").temperament;
    private final String perfect_freeze_orange_bullet_power = SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").power;

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        var player = Minecraft.getInstance().player;

        // 背景を暗くする（任意）
        this.renderBackground(graphics);

        // 画面中央に配置するための座標
        x = (this.width - imageWidth) / 2;
        xe = (this.width + imageWidth) / 2;
        y = (this.height - imageHeight) / 2;
        ye = (this.height + imageHeight) / 2;
        RenderSystem.setShaderTexture(0, BG_TEXTURE);
        graphics.blit(BG_TEXTURE, x, y, 0, 0, imageWidth, imageHeight);
        graphics.drawCenteredString(this.font, "Spell Card Information", this.width / 2, y + 10, 0xFFFFFF);
        if (player == null) return;
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            Component text;
            int textWidth;
            //Reimu
            if ("peerless_seal".equals(PageName)) {
                graphics.drawCenteredString(this.font, Component.translatable("spell_card.touhou_world.peerless_seal"), this.width / 2, y + 25, 0xFFFFFF);
                //
                renderPeerlessSealBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#" + peerless_seal_magenta_bullet_color);
                renderPower(graphics, 12, peerless_seal_magenta_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, peerless_seal_magenta_bullet_temperament);
                //
                renderPeerlessSealBullet(graphics, x - 8 + 20, y - 8 + 32 + yR, "#" + peerless_seal_yellow_bullet_color);
                renderPower(graphics, 32, peerless_seal_yellow_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, peerless_seal_yellow_bullet_temperament);
                //
                renderPeerlessSealBullet(graphics, x - 8 + 20, y - 8 + 52 + yR, "#" + peerless_seal_cyan_bullet_color);
                renderPower(graphics, 52, peerless_seal_cyan_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 52 + yR, peerless_seal_cyan_bullet_temperament);
            }
            //Rumia
            if ("night_birds".equals(PageName)) {
                graphics.drawCenteredString(this.font, Component.translatable("spell_card.touhou_world.night_birds"), this.width / 2, y + 25, 0xFFFFFF);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#" + night_birds_blue_bullet_color);
                renderPower(graphics, 12, night_birds_blue_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, night_birds_blue_bullet_temperament);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 32 + yR, "#" + night_birds_cyan_bullet_color);
                renderPower(graphics, 32, night_birds_cyan_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, night_birds_cyan_bullet_temperament);
            }
            if ("demarcation".equals(PageName)) {
                graphics.drawCenteredString(this.font, Component.translatable("spell_card.touhou_world.demarcation"), this.width / 2, y + 25, 0xFFFFFF);
                //
                renderRiceBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#" + rice_cyan_bullet_color);
                renderPower(graphics, 12, rice_cyan_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, rice_cyan_bullet_temperament);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 32 + yR, "#" + rice_green_bullet_color);
                renderPower(graphics, 32, rice_green_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, rice_green_bullet_temperament);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 52 + yR, "#" + aura_blue_bullet_color);
                renderPower(graphics, 52, aura_blue_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 52 + yR, aura_blue_bullet_temperament);
            }
            if ("moonlight_ray".equals(PageName)) {
                graphics.drawCenteredString(this.font, Component.translatable("spell_card.touhou_world.moonlight_ray"), this.width / 2, y + 25, 0xFFFFFF);
                //
                renderSmallBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#" + moonlight_ray_cyan_bullet_color);
                renderPower(graphics, 12, moonlight_ray_cyan_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, moonlight_ray_cyan_bullet_temperament);
                //
                renderNormalLaser(graphics, x - 16 + 20, y - 8 + 32 + yR, "#" + moonlight_ray_cyan_laser_color);
                renderPower(graphics, 32, moonlight_ray_cyan_laser_power);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, moonlight_ray_cyan_laser_temperament);
            }
            //Cirno
            if ("icicle_fall".equals(PageName)) {
                graphics.drawCenteredString(this.font, Component.translatable("spell_card.touhou_world.icicle_fall"), this.width / 2, y + 25, 0xFFFFFF);
                //
                renderCrystalBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#" + icicle_fall_crystal_bullet_color);
                renderPower(graphics, 12, icicle_fall_crystal_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, icicle_fall_crystal_bullet_temperament);
                //
                renderSmallBullet(graphics, x - 8 + 20, y - 8 + 32 + yR, "#" + icicle_fall_small_bullet_color);
                renderPower(graphics, 32, icicle_fall_small_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, icicle_fall_small_bullet_temperament);
            }
            if ("perfect_freeze".equals(PageName)) {
                graphics.drawCenteredString(this.font, Component.translatable("spell_card.touhou_world.perfect_freeze"), this.width / 2, y + 25, 0xFFFFFF);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#" + perfect_freeze_blue_bullet_color);
                renderPower(graphics, 12, perfect_freeze_blue_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, perfect_freeze_blue_bullet_temperament);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 32 + yR, "#" + perfect_freeze_red_bullet_color);
                renderPower(graphics, 32, perfect_freeze_red_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, perfect_freeze_red_bullet_temperament);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 52 + yR, "#" + perfect_freeze_green_bullet_color);
                renderPower(graphics, 52, perfect_freeze_green_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 52 + yR, perfect_freeze_green_bullet_temperament);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 72 + yR, "#" + perfect_freeze_yellow_bullet_color);
                renderPower(graphics, 72, perfect_freeze_yellow_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 72 + yR, perfect_freeze_yellow_bullet_temperament);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 92 + yR, "#" + perfect_freeze_orange_bullet_color);
                renderPower(graphics, 92, perfect_freeze_orange_bullet_power);
                renderTemperament(graphics, xe - 64, y - 8 + 92 + yR, perfect_freeze_orange_bullet_temperament);
            }
        });

        super.render(graphics, mouseX, mouseY, partialTicks);
    }


    private void renderPower(GuiGraphics graphics, int y, String power) {
        Component text;
        int textWidth;
        int yR = 35;
        text = Component.translatable("gui.touhou_world.bullet_power_type." + powerTras(power));
        textWidth = this.font.width(text);
        graphics.drawCenteredString(this.font, text, this.x + textWidth / 2 + 40, this.y - 4 + y + yR, powerCol(power));
    }
    private void renderTemperament (GuiGraphics graphics, int x, int y, String temperament) {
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
    private void renderSmallBullet (GuiGraphics graphics, int x, int y, String color) {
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
    private void renderNormalBullet (GuiGraphics graphics, int x, int y, String color) {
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
    private void renderBigBullet (GuiGraphics graphics, int x, int y, String color) {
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
    private void renderAuraBullet (GuiGraphics graphics, int x, int y, String color) {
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
    private void renderRiceBullet (GuiGraphics graphics, int x, int y, String color) {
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
    private void renderCrystalBullet (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_BULLET_CRYSTAL);
        graphics.blit(BG_BULLET_CRYSTAL, x, y, 0, 0, 16, 16, 16, 16);
    }
    private void renderPeerlessSealBullet (GuiGraphics graphics, int x, int y, String color) {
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
    private void renderNormalLaser (GuiGraphics graphics, int x, int y, String color) {
        int[] rgb = getColor(color);
        float r = rgb[0] / 255.0F;
        float g = rgb[1] / 255.0F;
        float b = rgb[2] / 255.0F;
        RenderSystem.setShaderColor(r, g, b, 1.0F);
        RenderSystem.setShaderTexture(0, BG_NORMAL_LASER);
        graphics.blit(BG_NORMAL_LASER, x, y, 0, 0, 32, 16, 32, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
    }

    private int[] getColor(String hex) {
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
