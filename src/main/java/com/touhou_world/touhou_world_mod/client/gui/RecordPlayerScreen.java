package com.touhou_world.touhou_world_mod.client.gui;

import com.touhou_world.touhou_world_mod.client.menu.RecordPlayerMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class RecordPlayerScreen extends AbstractContainerScreen<RecordPlayerMenu> {

    private static final ResourceLocation GUI = new ResourceLocation("touhou_world", "textures/gui/status_menu.png");

    private double duration = 0.0;

    public RecordPlayerScreen(RecordPlayerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);

        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        this.addRenderableWidget(new SeekSlider(
                leftPos, topPos+50, this.imageWidth, 20,
                "Time",
                0
        ));

        int x = leftPos;
        int y = topPos;

        addRenderableWidget(
                Button.builder(
                                Component.literal("再生"),
                                button -> {
                                    menu.pressPlay();
                                }
                        )
                        .bounds(x + 10, y + 20, 50, 20)
                        .build()
        );

        addRenderableWidget(
                Button.builder(
                                Component.literal("停止"),
                                button -> {
                                    menu.pressStop();
                                }
                        )
                        .bounds(x + imageWidth - 10, y + 20, 50, 20)
                        .build()
        );
    }
    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        // 背景を描く場所
        int x = leftPos;
        int y = topPos;

        graphics.blit(GUI, leftPos, topPos, 0, 0, imageWidth, imageHeight, imageWidth, imageHeight);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {

        renderBackground(graphics);

        super.render(graphics, mouseX, mouseY, partialTick);

        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {

        graphics.drawString(this.font, "Dandelion Generator", 8, 6, 0x404040, false);
        String title = menu.getTitle();
        graphics.drawString(this.font, title, 8, 10, 0x404040, false);
        duration = menu.getDuration();
        graphics.drawString(this.font, duration + "s", 8, 20, 0x404040, false);
    }


    private class SeekSlider extends AbstractSliderButton {
        private final String label;  // 表示用

        public SeekSlider(int x, int y, int width, int height,
                           String label,
                           double value) {
            super(x, y, width, height, Component.literal(label), value);
            this.label = label;
            this.value = value;
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            int v = (int) (this.value * duration);
            this.setMessage(Component.literal(label + ": " + v + "s"));
        }

        @Override
        protected void applyValue() {
            int v = (int) (this.value * duration);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}