package com.touhou_world.touhou_world_mod.client.gui.SpellCard;

import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

import static com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen.*;

public class PatchouliScreen {
    //AGNI_SHINE
    private static final String agni_shine_flame_bullet_color = SpellcardData.AGNI_SHINE.bullet("flame_bullet").color;
    private static final String agni_shine_flame_bullet_temperament = SpellcardData.AGNI_SHINE.bullet("flame_bullet").temperament;
    private static final String agni_shine_flame_bullet_power = SpellcardData.AGNI_SHINE.bullet("flame_bullet").power;
    public static void agniShine(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.agni_shine"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderFlameBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + agni_shine_flame_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, agni_shine_flame_bullet_temperament);
        renderPower(graphics, y, agni_shine_flame_bullet_power);
    }
    //LAZY_TRILLITON
    private static final String lazy_trilliton_aura_bullet_color = SpellcardData.LAZY_TRILLITON.bullet("aura_bullet").color;
    private static final String lazy_trilliton_aura_bullet_temperament = SpellcardData.LAZY_TRILLITON.bullet("aura_bullet").temperament;
    private static final String lazy_trilliton_aura_bullet_power = SpellcardData.LAZY_TRILLITON.bullet("aura_bullet").power;
    public static void lazyTrilliton(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.lazy_trilliton"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + lazy_trilliton_aura_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, lazy_trilliton_aura_bullet_temperament);
        renderPower(graphics, y, lazy_trilliton_aura_bullet_power);
    }
    //LAVA_CROMLECK
    private static final String lava_cromleck_flame_bullet_color = SpellcardData.LAVA_CROMLECK.bullet("flame_bullet").color;
    private static final String lava_cromleck_flame_bullet_temperament = SpellcardData.LAVA_CROMLECK.bullet("flame_bullet").temperament;
    private static final String lava_cromleck_flame_bullet_power = SpellcardData.LAVA_CROMLECK.bullet("flame_bullet").power;
    private static final String lava_cromleck_aura_bullet_color = SpellcardData.LAVA_CROMLECK.bullet("aura_bullet").color;
    private static final String lava_cromleck_aura_bullet_temperament = SpellcardData.LAVA_CROMLECK.bullet("aura_bullet").temperament;
    private static final String lava_cromleck_aura_bullet_power = SpellcardData.LAVA_CROMLECK.bullet("aura_bullet").power;
    public static void lavaCromleck(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.lava_cromleck"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderFlameBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + lava_cromleck_flame_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, lava_cromleck_flame_bullet_temperament);
        renderPower(graphics, y, lava_cromleck_flame_bullet_power);
        //
        y += 20;
        renderAuraBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + lava_cromleck_aura_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, lava_cromleck_aura_bullet_temperament);
        renderPower(graphics, y, lava_cromleck_aura_bullet_power);
    }
    //MERCURY_POISON
    private static final String mercury_poison_yellow_bullet_color = SpellcardData.MERCURY_POISON.bullet("yellow_bullet").color;
    private static final String mercury_poison_yellow_bullet_temperament = SpellcardData.MERCURY_POISON.bullet("yellow_bullet").temperament;
    private static final String mercury_poison_yellow_bullet_power = SpellcardData.MERCURY_POISON.bullet("yellow_bullet").power;
    private static final String mercury_poison_cyan_bullet_color = SpellcardData.MERCURY_POISON.bullet("cyan_bullet").color;
    private static final String mercury_poison_cyan_bullet_temperament = SpellcardData.MERCURY_POISON.bullet("cyan_bullet").temperament;
    private static final String mercury_poison_cyan_bullet_power = SpellcardData.MERCURY_POISON.bullet("cyan_bullet").power;
    public static void mercuryPoison(GuiGraphics graphics) {
        graphics.drawCenteredString(FONT, Component.translatable("spell_card.touhou_world.mercury_poison"), WIDTH / 2, Y + 25, 0XFFFFFF);
        //
        int y = 12;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + mercury_poison_yellow_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, mercury_poison_yellow_bullet_temperament);
        renderPower(graphics, y, mercury_poison_yellow_bullet_power);
        //
        y += 20;
        renderSmallBullet(graphics, X - 8 + 20, Y - 8 + y + YR, "#" + mercury_poison_cyan_bullet_color);
        renderTemperament(graphics, XE - 64, Y - 8 + y + YR, mercury_poison_cyan_bullet_temperament);
        renderPower(graphics, y, mercury_poison_cyan_bullet_power);
    }
}
