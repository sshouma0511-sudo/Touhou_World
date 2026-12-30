package com.touhou_world.touhou_world_mod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.HUD.HUDOverlay;
import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.concurrent.atomic.AtomicReference;

public class BulletColorScreen extends Screen {

    private static final ResourceLocation BG_TEXTURE =
             new ResourceLocation("touhou_world", "textures/gui/color_menu.png");

    private static final ResourceLocation SMALL_OUT =
            new ResourceLocation("touhou_world", "textures/gui/small_bullet_out.png");
    private static final ResourceLocation SMALL_MID =
            new ResourceLocation("touhou_world", "textures/gui/small_bullet_mid.png");

    private static final ResourceLocation NORMAL_OUT =
            new ResourceLocation("touhou_world", "textures/gui/normal_bullet_out.png");
    private static final ResourceLocation NORMAL_MID =
            new ResourceLocation("touhou_world", "textures/gui/normal_bullet_mid.png");

    private static final ResourceLocation BIG_OUT =
            new ResourceLocation("touhou_world", "textures/gui/big_bullet_out.png");
    private static final ResourceLocation BIG_MID =
            new ResourceLocation("touhou_world", "textures/gui/big_bullet_mid.png");

    private static final ResourceLocation AURA_OUT =
            new ResourceLocation("touhou_world", "textures/gui/aura_bullet_out.png");
    private static final ResourceLocation AURA_MID =
            new ResourceLocation("touhou_world", "textures/gui/aura_bullet_mid.png");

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

    // colors[slot][channel] : slot 0〜3, channel 0=R,1=G,2=B
    private final int[][] colors = new int[4][3];

    public BulletColorScreen() {
        super(Component.literal("Bullet Color Settings"));
        // デフォルト色
        for (int i = 0; i < 4; i++) {
            colors[i][0] = 255; // R
            colors[i][1] = 0;   // G
            colors[i][2] = 0;   // B
        }
    }

    private Button[] powerButtons = new Button[4];

    @Override
    protected void init() {
        super.init();

        loadAllColorsFromCapability();

        int x = (this.width - 512) / 2;
        int xe = (this.width + 512) / 2;
        int y = (this.height - 256) / 2;

        for (int slot = 0; slot < 4; slot++) {
            int baseY = y + 30 + slot * 50;
            String labelPrefix = "Slot " + slot + " ";

            // R
            this.addRenderableWidget(new ColorSlider(
                    x + 50, baseY, 50, 20,
                    "R",
                    slot, 0,
                    colors[slot][0] / 255.0
            ));
            // G
            this.addRenderableWidget(new ColorSlider(
                    x + 110, baseY, 50, 20,
                    "G",
                    slot, 1,
                    colors[slot][1] / 255.0
            ));
            // B
            this.addRenderableWidget(new ColorSlider(
                    x + 170, baseY, 50, 20,
                    "B",
                    slot, 2,
                    colors[slot][2] / 255.0
            ));

            var player = Minecraft.getInstance().player;
            if (player == null) return;
            final int slotF = slot;

            String type = "";
            if (slotF == 0) Touhou_World.getBulletPower1();
            if (slotF == 1) Touhou_World.getBulletPower2();
            if (slotF == 2) Touhou_World.getBulletPower3();
            if (slotF == 3) Touhou_World.getBulletPower4();
            Component text;
            if ("陽気".equals(type)) {
                text = Component.translatable("gui.touhou_world.bullet_power_type.light");
            }else  {
                text = Component.translatable("gui.touhou_world.bullet_power_type.dark");
            }
            powerButtons[slot] = new Button.Builder(
                    text,
                    btn -> onButtonPressedChengePower(slotF)
            ).bounds(xe - 100, baseY, 40, 20).build();

            this.addRenderableWidget(powerButtons[slot]);

        }

        // 閉じるボタン
        this.addRenderableWidget(
                Button.builder(Component.literal("Close"), btn -> onClose())
                        .bounds(this.width, y + 220, 80, 20).build()
        );
    }

    private void onButtonPressedChengePower(int slot) {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        System.out.println("[DEBUG] Get player");
        String type = "";
        if (slot == 0) type = Touhou_World.getBulletPower1();
        if (slot == 1) type = Touhou_World.getBulletPower2();
        if (slot == 2) type = Touhou_World.getBulletPower3();
        if (slot == 3) type = Touhou_World.getBulletPower4();
        if ("陽気".equals(type)) {
            if (slot == 0) Touhou_World.setBulletPower1("陰気");
            if (slot == 1) Touhou_World.setBulletPower2("陰気");
            if (slot == 2) Touhou_World.setBulletPower3("陰気");
            if (slot == 3) Touhou_World.setBulletPower4("陰気");
            Component text = Component.translatable("gui.touhou_world.bullet_power_type.dark");
            powerButtons[slot].setMessage(text);
        }else {
            if (slot == 0) Touhou_World.setBulletPower1("陽気");
            if (slot == 1) Touhou_World.setBulletPower2("陽気");
            if (slot == 2) Touhou_World.setBulletPower3("陽気");
            if (slot == 3) Touhou_World.setBulletPower4("陽気");
            Component text = Component.translatable("gui.touhou_world.bullet_power_type.light");
            powerButtons[slot].setMessage(text);
        }
    }

    private void loadAllColorsFromCapability() {
        String hex = Touhou_World.getBulletColor1();
        int r = Integer.parseInt(hex.substring(1, 3), 16);
        int g = Integer.parseInt(hex.substring(3, 5), 16);
        int b = Integer.parseInt(hex.substring(5, 7), 16);
        colors[0][0] = r;
        colors[0][1] = g;
        colors[0][2] = b;
        //2
        hex = Touhou_World.getBulletColor2();
        r = Integer.parseInt(hex.substring(1, 3), 16);
        g = Integer.parseInt(hex.substring(3, 5), 16);
        b = Integer.parseInt(hex.substring(5, 7), 16);
        colors[1][0] = r;
        colors[1][1] = g;
        colors[1][2] = b;
        //3
        hex = Touhou_World.getBulletColor3();
        r = Integer.parseInt(hex.substring(1, 3), 16);
        g = Integer.parseInt(hex.substring(3, 5), 16);
        b = Integer.parseInt(hex.substring(5, 7), 16);
        colors[2][0] = r;
        colors[2][1] = g;
        colors[2][2] = b;
        //4
        hex = Touhou_World.getBulletColor4();
        r = Integer.parseInt(hex.substring(1, 3), 16);
        g = Integer.parseInt(hex.substring(3, 5), 16);
        b = Integer.parseInt(hex.substring(5, 7), 16);
        colors[3][0] = r;
        colors[3][1] = g;
        colors[3][2] = b;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        PoseStack poseStack = graphics.pose();
        this.renderBackground(graphics);
        var player = Minecraft.getInstance().player;

        int x = (this.width - 512) / 2;
        int xe = (this.width + 512) / 2;
        int y = (this.height - 256) / 2;

        RenderSystem.setShaderTexture(0, BG_TEXTURE);
        graphics.blit(BG_TEXTURE, x, y, 0, 0, 512, 256);

        AtomicReference<ResourceLocation> BULLET_T = new AtomicReference<>(BG_MU);

        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            String tem = Touhou_World.shotBulletTem(soul);
            if ("Mu".equals(tem)) BULLET_T.set(BG_MU);
            if ("Getu".equals(tem)) BULLET_T.set(BG_GETU);
            if ("Ka".equals(tem)) BULLET_T.set(BG_KA);
            if ("Sui".equals(tem)) BULLET_T.set(BG_SUI);
            if ("Moku".equals(tem)) BULLET_T.set(BG_MOKU);
            if ("Kin".equals(tem)) BULLET_T.set(BG_KIN);
            if ("Do".equals(tem)) BULLET_T.set(BG_DO);
            if ("Niti".equals(tem)) BULLET_T.set(BG_NITI);
        });

        // Small
        float r1 = colors[0][0] / 255.0f;
        float g1 = colors[0][1] / 255.0f;
        float b1 = colors[0][2] / 255.0f;
        RenderSystem.setShaderColor(r1, g1, b1, 1.0F);
        RenderSystem.setShaderTexture(0, SMALL_OUT);
        graphics.blit(SMALL_OUT, x + 15, y + 32, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, SMALL_MID);
        graphics.blit(SMALL_MID, x + 15, y + 32, 0, 0, 16, 16, 16, 16);
        poseStack.pushPose();
        poseStack.scale(0.5F, 0.5F, 1.0F);
        RenderSystem.setShaderTexture(0, BULLET_T.get());
        graphics.blit(BULLET_T.get(), (xe - 150)*2, (y + 32)*2, 0, 0, 32, 32, 32, 32);
        poseStack.popPose();
        // Normal
        float r2 = colors[1][0] / 255.0f;
        float g2 = colors[1][1] / 255.0f;
        float b2 = colors[1][2] / 255.0f;
        RenderSystem.setShaderColor(r2, g2, b2, 1.0F);
        RenderSystem.setShaderTexture(0, NORMAL_OUT);
        graphics.blit(NORMAL_OUT, x + 15, y + 82, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, NORMAL_MID);
        graphics.blit(NORMAL_MID, x + 15, y + 82, 0, 0, 16, 16, 16, 16);
        poseStack.pushPose();
        poseStack.scale(0.5F, 0.5F, 1.0F);
        RenderSystem.setShaderTexture(0, BULLET_T.get());
        graphics.blit(BULLET_T.get(), (xe - 150)*2, (y + 82)*2, 0, 0, 32, 32, 32, 32);
        poseStack.popPose();
        // Normal
        float r3 = colors[2][0] / 255.0f;
        float g3 = colors[2][1] / 255.0f;
        float b3 = colors[2][2] / 255.0f;
        RenderSystem.setShaderColor(r3, g3, b3, 1.0F);
        RenderSystem.setShaderTexture(0, BIG_MID);
        graphics.blit(BIG_MID, x + 15, y + 132, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, BIG_OUT);
        graphics.blit(BIG_OUT, x + 15, y + 132, 0, 0, 16, 16, 16, 16);
        poseStack.pushPose();
        poseStack.scale(0.5F, 0.5F, 1.0F);
        RenderSystem.setShaderTexture(0, BULLET_T.get());
        graphics.blit(BULLET_T.get(), (xe - 150)*2, (y + 132)*2, 0, 0, 32, 32, 32, 32);
        poseStack.popPose();
        // Aura
        float r4 = colors[3][0] / 255.0f;
        float g4 = colors[3][1] / 255.0f;
        float b4 = colors[3][2] / 255.0f;
        RenderSystem.setShaderColor(r4, g4, b4, 1.0F);
        RenderSystem.setShaderTexture(0, AURA_OUT);
        graphics.blit(AURA_OUT, x + 15, y + 182, 0, 0, 16, 16, 16, 16);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderTexture(0, AURA_MID);
        graphics.blit(AURA_MID, x + 15, y + 182, 0, 0, 16, 16, 16, 16);
        poseStack.pushPose();
        poseStack.scale(0.5F, 0.5F, 1.0F);
        RenderSystem.setShaderTexture(0, BULLET_T.get());
        graphics.blit(BULLET_T.get(), (xe - 150)*2, (y + 182)*2, 0, 0, 32, 32, 32, 32);
        poseStack.popPose();

        super.render(graphics, mouseX, mouseY, partialTicks);

        graphics.drawCenteredString(this.font, "Bullet Color Settings", this.width / 2, y + 10, 0xFFFFFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private class ColorSlider extends AbstractSliderButton {

        private final int slot;      // 0〜3
        private final int channel;   // 0=R,1=G,2=B
        private final String label;  // 表示用

        public ColorSlider(int x, int y, int width, int height,
                           String label,
                           int slot, int channel,
                           double value) {
            super(x, y, width, height, Component.literal(label), value);
            this.slot = slot;
            this.channel = channel;
            this.label = label;
            this.value = value;
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            int v = (int) (this.value * 255);
            this.setMessage(Component.literal(label + ": " + v));
        }

        @Override
        protected void applyValue() {
            int v = (int) (this.value * 255);
            colors[slot][channel] = v;

            int r = colors[slot][0];
            int g = colors[slot][1];
            int b = colors[slot][2];

            String newHex = String.format("#%02X%02X%02X", r, g, b);

            if (slot == 0) Touhou_World.setBulletColor1(newHex);
            if (slot == 1) Touhou_World.setBulletColor2(newHex);
            if (slot == 2) Touhou_World.setBulletColor3(newHex);
            if (slot == 3) Touhou_World.setBulletColor4(newHex);
            HUDOverlay.setBulletRGB();
        }
    }
}
