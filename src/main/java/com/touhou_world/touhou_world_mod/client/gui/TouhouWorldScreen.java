package com.touhou_world.touhou_world_mod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.BulletPowerType.BulletPowerTypeCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import com.touhou_world.touhou_world_mod.network.SyncBulletPowerTypePacket;
import com.touhou_world.touhou_world_mod.network.SyncTouhouWorldSettingPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

public class TouhouWorldScreen extends Screen {
    private static final ResourceLocation BG_TEXTURE =
            new ResourceLocation("touhou_world", "textures/gui/touhou_world_menu.png");

    private final int imageWidth = 256;  // 画像の幅
    private final int imageHeight = 128; // 画像の高さ

    public TouhouWorldScreen() {
        super(Component.literal("Touhou World"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        var player = Minecraft.getInstance().player;
        if (player  == null) return;
        this.renderBackground(graphics);

        int x = (this.width - imageWidth) / 2;
        int xe = (this.width + imageWidth) / 2;
        int y = (this.height - imageHeight) / 2;
        int ye = (this.height + imageHeight) / 2;

        RenderSystem.setShaderTexture(0, BG_TEXTURE);
        graphics.blit(BG_TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        graphics.drawCenteredString(this.font, Component.literal("Touhou World Setting"), this.width/2, y + 5, 0xFFFFFF);

        Component text = Component.translatable("gui.touhou_world.touhou_world.notification");
        int textWidth = this.font.width(text);
        graphics.drawCenteredString(this.font, text, x + textWidth/2 + 5, y + 30, 0xFFFFFF);

        text = Component.translatable("gui.touhou_world.touhou_world.compact_ui");
        textWidth = this.font.width(text);
        graphics.drawCenteredString(this.font, text, x + textWidth/2 + 5, y + 55, 0xFFFFFF);

        text = Component.translatable("gui.touhou_world.touhou_world.offhand_item");
        textWidth = this.font.width(text);
        graphics.drawCenteredString(this.font, text, x + textWidth/2 + 5, y + 80, 0xFFFFFF);

        super.render(graphics, mouseX, mouseY, partialTicks);
    }

    private Button buttonNotification;
    private Button buttonCompactUI;
    private Button buttonOffhandItem;

    @Override
    protected void init() {
        var player = Minecraft.getInstance().player;
        if (player  == null) return;
        super.init();

        int x = (this.width - imageWidth) / 2;
        int xe = (this.width + imageWidth) / 2;
        int y = (this.height - imageHeight) / 2;
        int ye = (this.height + imageHeight) / 2;

        player.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
            boolean notification = cap.getNotification();
            String text = notification ? "True" : "False";
            buttonNotification =  new Button.Builder(
                    Component.literal(text),
                    btn -> setNotification(player)
            ).bounds(xe - 60, y + 25, 50, 20).build();
            boolean compactUI = cap.getCompactUI();
            text = compactUI ? "True" : "False";
            buttonCompactUI =  new Button.Builder(
                    Component.literal(text),
                    btn -> setCompactUI(player)
            ).bounds(xe - 60, y + 50, 50, 20).build();
            boolean offhandItem = cap.getOffhandItem();
            text = offhandItem ? "True" : "False";
            buttonOffhandItem =  new Button.Builder(
                    Component.literal(text),
                    btn -> setOffhandItem(player)
            ).bounds(xe - 60, y + 75, 50, 20).build();
        });

        this.addRenderableWidget(buttonNotification);
        this.addRenderableWidget(buttonCompactUI);
        this.addRenderableWidget(buttonOffhandItem);
    }

    private void setNotification(Player player) {
        player.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
            boolean boolN = cap.getNotification();
            boolean boolU = cap.getCompactUI();
            boolean boolO = cap.getOffhandItem();
            if (boolN) {
                NetworkHandler.INSTANCE.sendToServer(new SyncTouhouWorldSettingPacket(false, boolU, boolO));
                buttonNotification.setMessage(Component.literal("False"));
            } else {
                NetworkHandler.INSTANCE.sendToServer(new SyncTouhouWorldSettingPacket(true, boolU, boolO));
                buttonNotification.setMessage(Component.literal("True"));
            }
        });
    }

    private void setCompactUI(Player player) {
        player.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
            boolean boolN = cap.getNotification();
            boolean boolU = cap.getCompactUI();
            boolean boolO = cap.getOffhandItem();
            if (boolU) {
                NetworkHandler.INSTANCE.sendToServer(new SyncTouhouWorldSettingPacket(boolN, false, boolO));
                buttonCompactUI.setMessage(Component.literal("False"));
            } else {
                NetworkHandler.INSTANCE.sendToServer(new SyncTouhouWorldSettingPacket(boolN, true, boolO));
                buttonCompactUI.setMessage(Component.literal("True"));
            }
        });
    }

    private void setOffhandItem(Player player) {
        player.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
            boolean boolN = cap.getNotification();
            boolean boolU = cap.getCompactUI();
            boolean boolO = cap.getOffhandItem();
            if (boolO) {
                NetworkHandler.INSTANCE.sendToServer(new SyncTouhouWorldSettingPacket(boolN, boolU, false));
                buttonOffhandItem.setMessage(Component.literal("False"));
            } else {
                NetworkHandler.INSTANCE.sendToServer(new SyncTouhouWorldSettingPacket(boolN, boolU, true));
                buttonOffhandItem.setMessage(Component.literal("True"));
            }
        });
    }
}
