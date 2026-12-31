package com.touhou_world.touhou_world_mod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.components.Button;

public class PlayerStatusScreen extends Screen {

    private static final ResourceLocation BG_TEXTURE = new ResourceLocation("touhou_world", "textures/gui/status_menu/status_menu.png");
    private static final ResourceLocation HEALTH_TEXTURE = new ResourceLocation("touhou_world", "textures/gui/status_menu/health.png");
    private static final ResourceLocation MAGIC_TEXTURE = new ResourceLocation("touhou_world", "textures/gui/status_menu/magic.png");
    private static final ResourceLocation LIGHT_TEXTURE = new ResourceLocation("touhou_world", "textures/gui/status_menu/light.png");
    private static final ResourceLocation DARK_TEXTURE = new ResourceLocation("touhou_world", "textures/gui/status_menu/dark.png");

    private final int IMAGE_WIDTH = 256;  // 画像の幅
    private final int IMAGE_HEIGHT = 256; // 画像の高さ

    private int X = 0;
    private int XE = 0;
    private int Y = 0;
    private int YE = 0;
    private int Text_HRIGHT = 0;

    private Component text;

    private int HEALTH_X = 0;
    private int HEALTH_Y = 0;
    private int HEALTH_VALUE = 0;
    private final int HEALTH_COLOR = 0xFF0000;
    private final Component HEALTH_TEXT = Component.translatable("gui.touhou_world.player_status.hp");
    private int MAGIC_X = 0;
    private int MAGIC_Y = 0;
    private int MAGIC_VALUE = 0;
    private final int MAGIC_COLOR = 0xFF00FF;
    private final Component MAGIC_TEXT = Component.translatable("gui.touhou_world.player_status.maximum_magic_power");
    private int LIGHT_X = 0;
    private int LIGHT_Y = 0;
    private int LIGHT_VALUE = 0;
    private final int LIGHT_COLOR = 0xFFFF00;
    private final Component LIGHT_TEXT = Component.translatable("gui.touhou_world.player_status.light_power");
    private int DARK_X = 0;
    private int DARK_Y = 0;
    private int DARK_VALUE = 0;
    private final int DARK_COLOR = 0x0000FF;
    private final Component DARK_TEXT = Component.translatable("gui.touhou_world.player_status.dark_power");

    public PlayerStatusScreen() {
        super(Component.literal("Player Status"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        Text_HRIGHT = this.font.lineHeight / 2;
        var player = Minecraft.getInstance().player;
        float angle = (Minecraft.getInstance().level.getGameTime() % 360) * 4;
        PoseStack pose = graphics.pose();
        // 背景を暗くする（任意）
        this.renderBackground(graphics);

        // テクスチャ描画
        RenderSystem.setShaderTexture(0, BG_TEXTURE);
        graphics.blit(BG_TEXTURE, X, Y, 0, 0, IMAGE_WIDTH, IMAGE_HEIGHT);

        super.render(graphics, mouseX, mouseY, partialTicks);
        //PlayerStatus Slot 0:経験値 1:必要経験値増加量　2:必要経験値 3:残高ステータス値 4:最大体力 5:陽攻 6:陰攻 7:最大魔力
        graphics.drawCenteredString(this.font, Component.translatable("title.touhou_world.player_status_setting"), this.width / 2, Y + 10, 0x2C2C2C);
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            Component display = Component.empty().append(String.valueOf(statusPoint));
            graphics.drawCenteredString(this.font, display, this.width / 2, this.height / 2 - Text_HRIGHT, 0x00FF00);
            int statusNameX = 5;
            int statusValueX = 100;
            //体力
            pose.pushPose();
                pose.translate(HEALTH_X, HEALTH_Y, 0);
                pose.mulPose(Axis.ZP.rotationDegrees(angle));
                RenderSystem.setShaderTexture(0, HEALTH_TEXTURE);
                graphics.blit(HEALTH_TEXTURE, -16, -16, 0, 0, 32, 32, 32, 32);
            pose.popPose();
            HEALTH_VALUE = cap.getStatus(4);
            graphics.drawCenteredString(this.font, HEALTH_TEXT, HEALTH_X, HEALTH_Y - 24 - this.font.lineHeight/2, HEALTH_COLOR);
            text = Component.empty().append(String.valueOf(HEALTH_VALUE));
            graphics.drawCenteredString(this.font, text, HEALTH_X, HEALTH_Y + 24 - this.font.lineHeight/2, HEALTH_COLOR);
            text = Component.empty().append(String.valueOf((HEALTH_VALUE-20)/4));
            graphics.drawCenteredString(this.font, text, HEALTH_X, HEALTH_Y - this.font.lineHeight/2, 0xFFFFFF);
            //最大魔力
            pose.pushPose();
                pose.translate(MAGIC_X, MAGIC_Y, 0);
                pose.mulPose(Axis.ZP.rotationDegrees(-angle));
                RenderSystem.setShaderTexture(0, MAGIC_TEXTURE);
                graphics.blit(MAGIC_TEXTURE, -16, -16, 0, 0, 32, 32, 32, 32);
            pose.popPose();
            MAGIC_VALUE = cap.getStatus(7);
            graphics.drawCenteredString(this.font, MAGIC_TEXT, MAGIC_X, MAGIC_Y - 24 - this.font.lineHeight/2, MAGIC_COLOR);
            text = Component.empty().append(String.valueOf(MAGIC_VALUE));
            graphics.drawCenteredString(this.font, text, MAGIC_X, MAGIC_Y + 24 - this.font.lineHeight/2, MAGIC_COLOR);
            text = Component.empty().append(String.valueOf((MAGIC_VALUE-100)/50));
            graphics.drawCenteredString(this.font, text, MAGIC_X, MAGIC_Y - this.font.lineHeight/2, 0xFFFFFF);
            //陽攻
            pose.pushPose();
                pose.translate(LIGHT_X, LIGHT_Y, 0);
                pose.mulPose(Axis.ZP.rotationDegrees(-angle));
                RenderSystem.setShaderTexture(0, LIGHT_TEXTURE);
                graphics.blit(LIGHT_TEXTURE, -16, -16, 0, 0, 32, 32, 32, 32);
            pose.popPose();
            LIGHT_VALUE = cap.getStatus(5);
            graphics.drawCenteredString(this.font, LIGHT_TEXT, LIGHT_X, LIGHT_Y - 24 - this.font.lineHeight/2, LIGHT_COLOR);
            text = Component.empty().append("+").append(String.format("%.2f",Touhou_World.getDamageRate(LIGHT_VALUE)));
            graphics.drawCenteredString(this.font, text, LIGHT_X, LIGHT_Y + 24 - this.font.lineHeight/2, LIGHT_COLOR);
            text = Component.empty().append(String.valueOf(LIGHT_VALUE));
            graphics.drawCenteredString(this.font, text, LIGHT_X, LIGHT_Y - this.font.lineHeight/2, 0xFFFFFF);
            //陰攻
            pose.pushPose();
                pose.translate(DARK_X, DARK_Y, 0);
                pose.mulPose(Axis.ZP.rotationDegrees(angle));
                RenderSystem.setShaderTexture(0, DARK_TEXTURE);
                graphics.blit(DARK_TEXTURE, -16, -16, 0, 0, 32, 32, 32, 32);
            pose.popPose();
            DARK_VALUE = cap.getStatus(6);
            graphics.drawCenteredString(this.font, DARK_TEXT, DARK_X, DARK_Y - 24 - this.font.lineHeight/2, DARK_COLOR);
            text = Component.empty().append("+").append(String.format("%.2f",Touhou_World.getDamageRate(DARK_VALUE)));
            graphics.drawCenteredString(this.font, text, DARK_X, DARK_Y + 24 - this.font.lineHeight/2, DARK_COLOR);
            text = Component.empty().append(String.valueOf(DARK_VALUE));
            graphics.drawCenteredString(this.font, text, DARK_X, DARK_Y - this.font.lineHeight/2, 0xFFFFFF);

            player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capS -> {
                String soul = capS.getSoul();
                if ("Reimu".equals(soul)) {
                    float comValue = cap.getCompatibilityReimu();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_reimu").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
                if ("Marisa".equals(soul)) {
                    float comValue = cap.getCompatibilityMarisa();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_marisa").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
                if ("Rumia".equals(soul)) {
                    float comValue = cap.getCompatibilityRumia();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_rumia").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
                if ("Cirno".equals(soul)) {
                    float comValue = cap.getCompatibilityCirno();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_cirno").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
                if ("Meirin".equals(soul)) {
                    float comValue = cap.getCompatibilityMeirin();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_meirin").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
                if ("Patchouli".equals(soul)) {
                    float comValue = cap.getCompatibilityPatchouli();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_patchouli").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
                if ("Sakuya".equals(soul)) {
                    float comValue = cap.getCompatibilitySakuya();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_sakuya").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
                if ("Remilia".equals(soul)) {
                    float comValue = cap.getCompatibilityRemilia();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_remilia").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
                if ("Flandre".equals(soul)) {
                    float comValue = cap.getCompatibilityFlandre();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_flandre").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, YE - 20, 0x00FF00);
                }
            });
        });
    }

    @Override
    protected void init() {
        super.init();
        X = (this.width - IMAGE_WIDTH) / 2;
        XE = (this.width + IMAGE_WIDTH) / 2;
        Y = (this.height - IMAGE_HEIGHT) / 2;
        YE = (this.height + IMAGE_HEIGHT) / 2;
        int xm = 50;

        //体力
        HEALTH_X = X + 64;
        HEALTH_Y = Y + 64;
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), button -> {
                    onButtonPressedHP();
                }).bounds(HEALTH_X - xm, HEALTH_Y - 10, 20, 20).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("-"), button -> {
                    onButtonPressedHPMinus();
                }).bounds(HEALTH_X + xm - 20, HEALTH_Y - 10, 20, 20).build()
        );
        //最大魔力
        MAGIC_X = X + 192;
        MAGIC_Y = Y + 64;
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), button -> {
                    onButtonPressedMaximumMagicPower();
                }).bounds(MAGIC_X - xm, MAGIC_Y - 10, 20, 20).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("-"), button -> {
                    onButtonPressedMaximumMagicPowerMinus();
                }).bounds(MAGIC_X + xm - 20, MAGIC_Y - 10, 20, 20).build()
        );
        //陽攻
        LIGHT_X = X + 64;
        LIGHT_Y = Y + 192;
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), button -> {
                    onButtonPressedLightPower();
                }).bounds(LIGHT_X - xm, LIGHT_Y - 10, 20, 20).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("-"), button -> {
                    onButtonPressedLightPowerMinus();
                }).bounds(LIGHT_X + xm - 20, LIGHT_Y - 10, 20, 20).build()
        );
        //陰攻
        DARK_X = X + 192;
        DARK_Y = Y + 192;
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), button -> {
                    onButtonPressedDarkPower();
                }).bounds(DARK_X - xm, DARK_Y - 10, 20, 20).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("-"), button -> {
                    onButtonPressedDarkPowerMinus();
                }).bounds(DARK_X + xm - 20, DARK_Y - 10, 20, 20).build()
        );
    }

    // 0:経験値 1:必要経験値増加量　2:必要経験値 3:残高ステータス値 4:最大体力 5:陽攻 6:陰攻 7:最大魔力
    private void onButtonPressedHP() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            if (statusPoint >= 1) {
                int statusHP = cap.getStatus(4);
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(4, statusHP + 4));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint  - 1));
            }
        });
    }
    private void onButtonPressedHPMinus() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            int statusHP = cap.getStatus(4);
            if (statusHP > 20) {
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(4, Math.max(20, statusHP - 4)));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint  + 1));
            }
        });
    }
    private void onButtonPressedLightPower() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            if (statusPoint >= 1) {
                int statusLightPower = cap.getStatus(5);
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(5, statusLightPower + 1));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint  - 1));
            }
        });
    }
    private void onButtonPressedLightPowerMinus() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            int statusLightPower = cap.getStatus(5);
            if (statusLightPower > 0) {
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(5, Math.max(0, statusLightPower - 1)));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint  + 1));
            }
        });
    }
    private void onButtonPressedDarkPower() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            if (statusPoint >= 1) {
                int statusDarkPower = cap.getStatus(6);
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(6, statusDarkPower + 1));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint  - 1));
            }
        });
    }
    private void onButtonPressedDarkPowerMinus() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            int statusDarkPower = cap.getStatus(6);
            if (statusDarkPower > 0) {
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(6, Math.max(0, statusDarkPower - 1)));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint  + 1));
            }
        });
    }
    private void onButtonPressedMaximumMagicPower() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            if (statusPoint >= 1) {
                int statusMaximumMagicPower = cap.getStatus(7);
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(7, statusMaximumMagicPower + 50));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint  - 1));
            }
        });
    }
    private void onButtonPressedMaximumMagicPowerMinus() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            int statusMaximumMagicPower = cap.getStatus(7);
            if (statusMaximumMagicPower > 100) {
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(7, Math.max(100, statusMaximumMagicPower - 50)));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint  + 1));
            }
        });
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
