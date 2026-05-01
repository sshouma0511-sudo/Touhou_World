package com.touhou_world.touhou_world_mod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.network.SyncBulletColorPacket;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusPacket;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusToClientPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.components.Button;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.awt.*;

public class PlayerStatusScreen extends Screen {

    private static final ResourceLocation BG_TEXTURE =
            new ResourceLocation("touhou_world", "textures/gui/status_menu.png");

    private final int imageWidth = 256;  // 画像の幅
    private final int imageHeight = 256; // 画像の高さ

    public PlayerStatusScreen() {
        super(Component.literal("Player Status"));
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

        // テクスチャ描画
        RenderSystem.setShaderTexture(0, BG_TEXTURE);
        graphics.blit(BG_TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        super.render(graphics, mouseX, mouseY, partialTicks);
        //PlayerStatus Slot 0:経験値 1:必要経験値増加量　2:必要経験値 3:残高ステータス値 4:最大体力 5:陽攻 6:陰攻 7:最大魔力
        graphics.drawCenteredString(this.font, "Player Status Settings", this.width / 2, y + 5, 0xFFFFFF);
        if (player == null) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusPoint = cap.getStatus(3);
            Component text = Component.translatable("gui.touhou_world.player_status.balance_status_value");
            Component display = Component.empty().append(text).append(": ").append(String.valueOf(statusPoint));
            graphics.drawCenteredString(this.font, display, this.width / 2, y + 30, 0x00FF00);
            int statusNameX = 5;
            int statusValueX = 100;
            //体力
            int colorHP = 0xFF0000;
            text = Component.translatable("gui.touhou_world.player_status.hp");
            int textWidth = this.font.width(text);
            graphics.drawCenteredString(this.font, text, x + statusNameX + textWidth/2, y + 55, colorHP);
            statusPoint = cap.getStatus(4);
            text = Component.empty().append(String.valueOf(statusPoint));
            textWidth = this.font.width(text);
            graphics.drawCenteredString(this.font, text, xe - statusValueX - textWidth/2, y + 55, colorHP);
            //陽攻
            int colorLightPower= 0xFFFF00;
            text = Component.translatable("gui.touhou_world.player_status.light_power");
            textWidth = this.font.width(text);
            graphics.drawCenteredString(this.font, text, x + statusNameX + textWidth/2, y + 80, colorLightPower);
            statusPoint = cap.getStatus(5);
            text = Component.empty().append(String.valueOf(statusPoint));
            textWidth = this.font.width(text);
            graphics.drawCenteredString(this.font, text, xe - statusValueX - textWidth/2, y + 80, colorLightPower);
            //陰攻
            int colorDarkPower= 0x0000FF;
            text = Component.translatable("gui.touhou_world.player_status.dark_power");
            textWidth = this.font.width(text);
            graphics.drawCenteredString(this.font, text, x + statusNameX + textWidth/2, y + 105, colorDarkPower);
            statusPoint = cap.getStatus(6);
            text = Component.empty().append(String.valueOf(statusPoint));
            textWidth = this.font.width(text);
            graphics.drawCenteredString(this.font, text, xe - statusValueX - textWidth/2, y + 105, colorDarkPower);
            //最大魔力
            int colorMaximumMagicPower= 0xFF00FF;
            text = Component.translatable("gui.touhou_world.player_status.maximum_magic_power");
            textWidth = this.font.width(text);
            graphics.drawCenteredString(this.font, text, x + statusNameX + textWidth/2, y + 130, colorMaximumMagicPower);
            statusPoint = cap.getStatus(7);
            text = Component.empty().append(String.valueOf(statusPoint));
            textWidth = this.font.width(text);
            graphics.drawCenteredString(this.font, text, xe - statusValueX - textWidth/2, y + 130, colorMaximumMagicPower);

            player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capS -> {
                String soul = capS.getSoul();
                if ("Rumia".equals(soul)) {
                    float comValue = cap.getCompatibilityRumia();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_rumia").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, ye - 10, 0x00FF00);
                }
                if ("Cirno".equals(soul)) {
                    float comValue = cap.getCompatibilityCirno();
                    Component textC = Component.translatable("gui.touhou_world.player_status.compatibility_cirno").append(": ").append(Integer.toString((int) Math.floor(comValue))).append("%");
                    graphics.drawCenteredString(this.font, textC, this.width / 2, ye - 10, 0x00FF00);
                }
            });
        });
    }

    @Override
    protected void init() {
        super.init();

        int x = (this.width - imageWidth) / 2;
        int xe = (this.width + imageWidth) / 2;
        int y = (this.height - imageHeight) / 2;

        int xP = 80;
        int xM = 25;

        //体力
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), button -> {
                    onButtonPressedHP();
                }).bounds(xe - xP, y + 50, 20, 20).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("-"), button -> {
                    onButtonPressedHPMinus();
                }).bounds(xe - xM, y + 50, 20, 20).build()
        );
        //陽攻
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), button -> {
                    onButtonPressedLightPower();
                }).bounds(xe - xP, y + 75, 20, 20).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("-"), button -> {
                    onButtonPressedLightPowerMinus();
                }).bounds(xe - xM, y + 75, 20, 20).build()
        );
        //陰攻
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), button -> {
                    onButtonPressedDarkPower();
                }).bounds(xe - xP, y + 100, 20, 20).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("-"), button -> {
                    onButtonPressedDarkPowerMinus();
                }).bounds(xe - xM, y + 100, 20, 20).build()
        );
        //最大魔力
        this.addRenderableWidget(
                Button.builder(Component.literal("+"), button -> {
                    onButtonPressedMaximumMagicPower();
                }).bounds(xe - xP, y + 125, 20, 20).build()
        );
        this.addRenderableWidget(
                Button.builder(Component.literal("-"), button -> {
                    onButtonPressedMaximumMagicPowerMinus();
                }).bounds(xe - xM, y + 125, 20, 20).build()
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
