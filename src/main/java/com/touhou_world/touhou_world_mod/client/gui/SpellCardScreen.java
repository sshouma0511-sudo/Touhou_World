package com.touhou_world.touhou_world_mod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.awt.*;

public class SpellCardScreen extends Screen {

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

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        var player = Minecraft.getInstance().player;

        // 背景を暗くする（任意）
        this.renderBackground(graphics);

        // 画面中央に配置するための座標
        int x = (this.width - imageWidth) / 2;
        int xe = (this.width + imageWidth) / 2;
        int y = (this.height - imageHeight) / 2;
        int ye = (this.height + imageHeight) / 2;

        RenderSystem.setShaderTexture(0, BG_TEXTURE);
        graphics.blit(BG_TEXTURE, x, y, 0, 0, imageWidth, imageHeight);
        graphics.drawCenteredString(this.font, "Spell Card Information", this.width / 2, y + 10, 0xFFFFFF);
        if (player == null) return;
        int yR = 35;
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            Component text;
            int textWidth;
            if ("Rumia".equals(soul)) {
                graphics.drawCenteredString(this.font, "Moon　Knight　Ray", this.width / 2, y + 25, 0xFFFFFF);
                //
                renderSmallBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#00FFFF");
                text = Component.translatable("gui.touhou_world.player_status.dark_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 12 + yR, 0x000000);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, "Getu");
                //
                renderNormalLaser(graphics, x - 16 + 20, y - 8 + 32 + yR, "#00FFFF");
                text = Component.translatable("gui.touhou_world.player_status.light_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 32 + yR, 0xFFFFFF);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, "Mu");
            }

            if ("Cirno".equals(soul)) {
                graphics.drawCenteredString(this.font, "Perfect Freeze", this.width / 2, y + 25, 0xFFFFFF);
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#0016FF");
                text = Component.translatable("gui.touhou_world.player_status.dark_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 12 + yR, 0x000000);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, "Sui");
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 32 + yR, "#FF0000");
                text = Component.translatable("gui.touhou_world.player_status.light_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 32 + yR, 0xFFFFFF);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, "Ka");
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 52 + yR, "#02DD00");
                text = Component.translatable("gui.touhou_world.player_status.dark_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 52 + yR, 0x000000);
                renderTemperament(graphics, xe - 64, y - 8 + 52 + yR, "Moku");
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 72 + yR, "#FFFB00");
                text = Component.translatable("gui.touhou_world.player_status.light_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 72 + yR, 0xFFFFFF);
                renderTemperament(graphics, xe - 64, y - 8 + 72 + yR, "Niti");
                //
                renderAuraBullet(graphics, x - 8 + 20, y - 8 + 92 + yR, "#FFD000");
                text = Component.translatable("gui.touhou_world.player_status.light_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 92 + yR, 0xFFFFFF);
                renderTemperament(graphics, xe - 64, y - 8 + 92 + yR, "Do");
            }

            if ("Reimu".equals(soul)) {
                graphics.drawCenteredString(this.font, "Peerless Seal", this.width / 2, y + 25, 0xFFFFFF);
                //
                renderPeerlessSealBullet(graphics, x - 8 + 20, y - 8 + 12 + yR, "#FF00FF");
                text = Component.translatable("gui.touhou_world.player_status.light_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 12 + yR, 0xFFFFFF);
                renderTemperament(graphics, xe - 64, y - 8 + 12 + yR, "Niti");
                //
                renderPeerlessSealBullet(graphics, x - 8 + 20, y - 8 + 32 + yR, "#FFFF00");
                text = Component.translatable("gui.touhou_world.player_status.light_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 32 + yR, 0xFFFFFF);
                renderTemperament(graphics, xe - 64, y - 8 + 32 + yR, "Niti");
                //
                renderPeerlessSealBullet(graphics, x - 8 + 20, y - 8 + 52 + yR, "#00FFFF");
                text = Component.translatable("gui.touhou_world.player_status.light_power");
                textWidth = this.font.width(text);
                graphics.drawCenteredString(this.font, text, x + textWidth/2 + 40, y - 4 + 52 + yR, 0xFFFFFF);
                renderTemperament(graphics, xe - 64, y - 8 + 52 + yR, "Niti");
            }
        });

        super.render(graphics, mouseX, mouseY, partialTicks);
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
