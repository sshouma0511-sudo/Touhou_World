package com.touhou_world.touhou_world_mod.client.HUD;

import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.KeyInputHandler;
import com.touhou_world.touhou_world_mod.ShootBulletPacket;
import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;
import org.joml.Vector4f;

import java.util.Map;

import static com.touhou_world.touhou_world_mod.Touhou_World_Events.useSpell;

@Mod.EventBusSubscriber(modid = "touhou_world", value = Dist.CLIENT)
public class HUDOverlay {
    private static final ResourceLocation UI_XP_GAGE = new ResourceLocation("touhou_world", "textures/gui/xp_gage.png");
    private static final Component TEXT_MODE = Component.translatable("text.touhou_world.mode");
    private static final Component TEXT_SPELL_CARD = Component.translatable("text.touhou_world.spell_card");
    private static final Component TEXT_SHOOT_BULLET = Component.translatable("text.touhou_world.shoot_bullet");
    private static final Component TEXT_USE_SPELL_CARD = Component.translatable("text.touhou_world.use_spell_card");
    private static final Component TEXT_USE_TACTICAL_ABILITY = Component.translatable("text.touhou_world.use_tactical_ability");
    private static final Component TEXT_OFF = Component.translatable("text.touhou_world.off");
    //Bullet UI Texture
    private static final ResourceLocation UI_SMALL_BULLET_OUT = new ResourceLocation("touhou_world", "textures/gui/small_bullet_out.png"); //Color
    private static final ResourceLocation UI_SMALL_BULLET_MID = new ResourceLocation("touhou_world", "textures/gui/small_bullet_mid.png"); //White
    private static final ResourceLocation UI_NORMAL_BULLET_OUT = new ResourceLocation("touhou_world", "textures/gui/normal_bullet_out.png"); //Color
    private static final ResourceLocation UI_NORMAL_BULLET_MID = new ResourceLocation("touhou_world", "textures/gui/normal_bullet_mid.png"); //White
    private static final ResourceLocation UI_BIG_BULLET_MID = new ResourceLocation("touhou_world", "textures/gui/big_bullet_mid.png"); //Color
    private static final ResourceLocation UI_BIG_BULLET_OUT = new ResourceLocation("touhou_world", "textures/gui/big_bullet_out.png"); //White
    private static final ResourceLocation UI_AURA_BULLET_OUT = new ResourceLocation("touhou_world", "textures/gui/aura_bullet_out.png"); //Color
    private static final ResourceLocation UI_AURA_BULLET_MID = new ResourceLocation("touhou_world", "textures/gui/aura_bullet_mid.png"); //White
    private static final ResourceLocation UI_SELECT_BULLET = new ResourceLocation("touhou_world", "textures/gui/bullet_select.png");
    private static final ResourceLocation UI_SELECT_BULLET_OFF = new ResourceLocation("touhou_world", "textures/gui/bullet_select_off.png");
    //Temperament UI Texture
    private static final String[] temperamentName = {"niti", "getu", "ka", "sui", "moku", "kin", "do"};
    private static final ResourceLocation UI_TEMPERAMENT_EFFECT_DOWN_MINUS = new ResourceLocation("touhou_world", "textures/gui/down_minus.png");
    private static final ResourceLocation UI_TEMPERAMENT_EFFECT_DOWN = new ResourceLocation("touhou_world", "textures/gui/down.png");
    private static final ResourceLocation UI_TEMPERAMENT_EFFECT_UP = new ResourceLocation("touhou_world", "textures/gui/up.png");
    private static final ResourceLocation UI_TEMPERAMENT_EFFECT_UP_PLUS = new ResourceLocation("touhou_world", "textures/gui/up_plus.png");
    private static final Map<String, ResourceLocation> UI_TEMPERAMENT = Map.of(
            "niti", new ResourceLocation("touhou_world", "textures/gui/niti.png"),
            "getu", new ResourceLocation("touhou_world", "textures/gui/getu.png"),
            "ka", new ResourceLocation("touhou_world", "textures/gui/ka.png"),
            "sui", new ResourceLocation("touhou_world", "textures/gui/sui.png"),
            "moku", new ResourceLocation("touhou_world", "textures/gui/moku.png"),
            "kin", new ResourceLocation("touhou_world", "textures/gui/kin.png"),
            "do", new ResourceLocation("touhou_world", "textures/gui/do.png")
    );
    //Spell Card UI Texture
    private static final ResourceLocation UI_SPELL_POINT  = new ResourceLocation("touhou_world", "textures/gui/spell_point.png");
    private static final ResourceLocation UI_SPELL_DISC = new ResourceLocation("touhou_world", "textures/gui/spell_card/spell_disc.png");
    private static final Map<String, ResourceLocation> UI_SPELL = Map.ofEntries(
            Map.entry("peerless_seal", new ResourceLocation("touhou_world", "textures/gui/spell_card/reimu_peerless_seal.png")),
            Map.entry("night_birds", new ResourceLocation("touhou_world", "textures/gui/spell_card/rumia_night_birds.png")),
            Map.entry("demarcation", new ResourceLocation("touhou_world", "textures/gui/spell_card/rumia_demarcation.png")),
            Map.entry("moonlight_ray", new ResourceLocation("touhou_world", "textures/gui/spell_card/rumia_moonlight_ray.png")),

            Map.entry("icicle_fall", new ResourceLocation("touhou_world", "textures/gui/spell_card/cirno_icicle_fall.png")),
            Map.entry("perfect_freeze", new ResourceLocation("touhou_world", "textures/gui/spell_card/cirno_perfect_freeze.png")),

            Map.entry("resplendent_elegance", new ResourceLocation("touhou_world", "textures/gui/spell_card/meirin_resplendent_elegance.png")),
            Map.entry("chime_of_the_rainbow_breeze", new ResourceLocation("touhou_world", "textures/gui/spell_card/meirin_chime_of_the_rainbow_breeze.png")),
            Map.entry("prismatic_cyclone", new ResourceLocation("touhou_world", "textures/gui/spell_card/meirin_prismatic_cyclone.png")),

            Map.entry("agni_shine", new ResourceLocation("touhou_world", "textures/gui/spell_card/patchouli_agni_shine.png")),
            Map.entry("lazy_trilliton", new ResourceLocation("touhou_world", "textures/gui/spell_card/patchouli_lazy_trilliton.png")),
            Map.entry("lava_cromleck", new ResourceLocation("touhou_world", "textures/gui/spell_card/patchouli_lava_cromleck.png")),
            Map.entry("mercury_poison", new ResourceLocation("touhou_world", "textures/gui/spell_card/patchouli_mercury_poison.png")),

            Map.entry("star_of_david", new ResourceLocation("touhou_world", "textures/gui/spell_card/remilia_star_of_david.png")),
            Map.entry("crimson_underworld", new ResourceLocation("touhou_world", "textures/gui/spell_card/remilia_crimson_underworld.png")),
            Map.entry("the_curse_of_vlad_tepesh", new ResourceLocation("touhou_world", "textures/gui/spell_card/remilia_the_curse_of_vlad_tepesh.png")),
            Map.entry("scarlet_shoot", new ResourceLocation("touhou_world", "textures/gui/spell_card/remilia_scarlet_shoot.png")),
            Map.entry("red_magic", new ResourceLocation("touhou_world", "textures/gui/spell_card/remilia_red_magic.png")),

            Map.entry("cranberry_trap", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_cranberry_trap.png")),
            Map.entry("levatein", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_levatein.png")),
            Map.entry("four_of_a_kind", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_four_of_a_kind.png")),
            Map.entry("kagome_kagome", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_kagome_kagome.png")),
            Map.entry("love_maze", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_love_maze.png")),
            Map.entry("star_bow_break", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_star_bow_break.png")),
            Map.entry("catadioptric", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_catadioptric.png")),
            Map.entry("the_clock_that_marks_the_past", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_the_clock_that_marks_the_past.png")),
            Map.entry("and_then_there_were_none", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_and_then_there_were_none.png")),
            Map.entry("the_ripple_of_495", new ResourceLocation("touhou_world", "textures/gui/spell_card/flandre_the_ripple_of_495.png"))

    );
    //Tactical Ability UI Texture
    private static final Component TEXT_TACTICAL_ABILITY = Component.translatable("text.touhou_world.tactical_ability");
    private static final ResourceLocation UI_FRAME_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/frame.png");
    private static final ResourceLocation UI_FRAME_SELECT_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/frame_select.png");
    private static final ResourceLocation UI_FRAME_SELECT_OFF_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/frame_select_off.png");
    private static final ResourceLocation UI_RUMIA_DARKNESS_ROOM_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/rumia_darkness_room.png");
    private static final ResourceLocation UI_RUMIA_COLLECT_DARKNESS_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/rumia_collect_darkness.png");
    private static final ResourceLocation UI_RUMIA_DARK_AURA_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/rumia_dark_aura.png");
    private static final ResourceLocation UI_RUMIA_DARK_SIDE_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/rumia_dark_side.png");
    private static final Component TEXT_RUMIA_DARKNESS_ROOM = Component.translatable("text.touhou_world.darkness_room");
    private static final Component TEXT_RUMIA_COLLECT_DARKNESS = Component.translatable("text.touhou_world.collect_darkness");
    private static final Component TEXT_RUMIA_DARK_AURA = Component.translatable("text.touhou_world.dark_aura");
    private static final Component TEXT_RUMIA_DARK_SIDE = Component.translatable("text.touhou_world.dark_side");
    private static final ResourceLocation UI_CIRNO_COOLING_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/cirno_cooling.png");
    private static final ResourceLocation UI_CIRNO_FREEZE_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/cirno_freeze.png");
    private static final ResourceLocation UI_CIRNO_ICE_FIELD_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/cirno_ice_field.png");
    private static final ResourceLocation UI_CIRNO_PROTECT_FIRE_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/cirno_protect_fire.png");
    private static final Component TEXT_CIRNO_COOLING = Component.translatable("text.touhou_world.cooling");
    private static final Component TEXT_CIRNO_FREEZE = Component.translatable("text.touhou_world.freeze");
    private static final Component TEXT_CIRNO_ICE_FIELD = Component.translatable("text.touhou_world.ice_field");
    private static final Component TEXT_CIRNO_PROTECT_FIRE = Component.translatable("text.touhou_world.protect_fire");
    private static final ResourceLocation UI_MEIRIN_POWER_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/meirin_power.png");
    private static final ResourceLocation UI_MEIRIN_DIG_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/meirin_dig.png");
    private static final ResourceLocation UI_MEIRIN_SPEED_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/meirin_speed.png");
    private static final ResourceLocation UI_MEIRIN_JUMP_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/meirin_jump.png");
    private static final Component TEXT_MEIRIN_POWER = Component.translatable("text.touhou_world.power");
    private static final Component TEXT_MEIRIN_DIG = Component.translatable("text.touhou_world.dig");
    private static final Component TEXT_MEIRIN_SPEED = Component.translatable("text.touhou_world.speed");
    private static final Component TEXT_MEIRIN_JUMP = Component.translatable("text.touhou_world.jump");
    private static final ResourceLocation UI_PATCHOULI_FLAME_FIRE_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/patchouli_flame_fire.png");
    private static final ResourceLocation UI_PATCHOULI_FLAME_WOOD_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/patchouli_flame_wood.png");
    private static final ResourceLocation UI_PATCHOULI_FLAME_WATER_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/patchouli_flame_water.png");
    private static final ResourceLocation UI_PATCHOULI_FLAME_GOLD_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/patchouli_flame_gold.png");
    private static final Component TEXT_PATCHOULI_FLAME_FIRE = Component.translatable("text.touhou_world.flame_fire");
    private static final Component TEXT_PATCHOULI_FLAME_WOOD = Component.translatable("text.touhou_world.flame_wood");
    private static final Component TEXT_PATCHOULI_FLAME_WATER = Component.translatable("text.touhou_world.flame_water");
    private static final Component TEXT_PATCHOULI_FLAME_GOLD = Component.translatable("text.touhou_world.flame_gold");
    private static final ResourceLocation UI_SAKUYA_TIME_BARRIER_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/sakuya_time_barrier.png");
    private static final ResourceLocation UI_SAKUYA_TIME_HEAL_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/sakuya_time_heal.png");
    private static final ResourceLocation UI_SAKUYA_COMPLETELY_STEALTHY_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/sakuya_completely_stealthy.png");
    private static final ResourceLocation UI_SAKUYA_PERFECT_WORLD_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/sakuya_perfect_world.png");
    private static final Component TEXT_SAKUYA_TIME_BARRIER = Component.translatable("text.touhou_world.time_barrier");
    private static final Component TEXT_SAKUYA_TIME_HEAL = Component.translatable("text.touhou_world.time_heal");
    private static final Component TEXT_SAKUYA_COMPLETELY_STEALTHY = Component.translatable("text.touhou_world.completely_stealthy");
    private static final Component TEXT_SAKUYA_PERFECT_WORLD = Component.translatable("text.touhou_world.perfect_world");
    private static final ResourceLocation UI_REMILIA_BLOOD_HEAL_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/remilia_blood_heal.png");
    private static final ResourceLocation UI_REMILIA_BLOOD_MANA_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/remilia_blood_mana.png");
    private static final ResourceLocation UI_REMILIA_BLOOD_POWER_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/remilia_blood_power.png");
    private static final ResourceLocation UI_REMILIA_BLOOD_SPEED_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/remilia_blood_speed.png");
    private static final Component TEXT_REMILIA_BLOOD_HEAL = Component.translatable("text.touhou_world.blood_heal");
    private static final Component TEXT_REMILIA_BLOOD_MANA = Component.translatable("text.touhou_world.blood_mana");
    private static final Component TEXT_REMILIA_BLOOD_POWER = Component.translatable("text.touhou_world.blood_power");
    private static final Component TEXT_REMILIA_BLOOD_SPEED = Component.translatable("text.touhou_world.blood_speed");
    private static final ResourceLocation UI_FLANDRE_BAT_HEAL_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/flandre_bat_heal.png");
    private static final ResourceLocation UI_FLANDRE_BAT_POWER_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/flandre_bat_power.png");
    private static final ResourceLocation UI_FLANDRE_EXPROTION_BLOCK_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/flandre_exprotion_block.png");
    private static final ResourceLocation UI_FLANDRE_GRIP_AND_BREAK_DOWN_ABILITY = new ResourceLocation("touhou_world", "textures/gui/ability/flandre_grip_and_break_down.png");
    private static final Component TEXT_FLANDRE_BLOOD_HEAL = Component.translatable("text.touhou_world.bat_heal");
    private static final Component TEXT_FLANDRE_BAT_POWER = Component.translatable("text.touhou_world.bat_power");
    private static final Component TEXT_FLANDRE_EXPROTION_BLOCK = Component.translatable("text.touhou_world.exprotion_block");
    private static final Component TEXT_FLANDRE_GRIP_AND_BREAK_DOWN = Component.translatable("text.touhou_world.grip_and_break_down");
    //BADGE UI Texture
    private static final ResourceLocation UI_REIMU_BADGE = new ResourceLocation("touhou_world", "textures/item/reimu_badge.png");
    private static final ResourceLocation UI_MARISA_BADGE = new ResourceLocation("touhou_world", "textures/item/marisa_badge.png");
    private static final ResourceLocation UI_RUMIA_BADGE = new ResourceLocation("touhou_world", "textures/item/rumia_badge.png");
    private static final ResourceLocation UI_CIRNO_BADGE = new ResourceLocation("touhou_world", "textures/item/cirno_badge.png");
    private static final ResourceLocation UI_MEIRIN_BADGE = new ResourceLocation("touhou_world", "textures/item/meirin_badge.png");
    private static final ResourceLocation UI_PATCHOULI_BADGE = new ResourceLocation("touhou_world", "textures/item/patchouli_badge.png");
    private static final ResourceLocation UI_SAKUYA_BADGE = new ResourceLocation("touhou_world", "textures/item/sakuya_badge.png");
    private static final ResourceLocation UI_REMILIA_BADGE = new ResourceLocation("touhou_world", "textures/item/remilia_badge.png");
    private static final ResourceLocation UI_FLANDRE_BADGE = new ResourceLocation("touhou_world", "textures/item/flandre_badge.png");

    private static float[] red = new float[4];
    private static float[] green = new float[4];
    private static float[] blue = new float[4];

    private static int screenWidth = 0;
    private static int screenHeight = 0;

    public static void setBulletRGB() {
        //1
        String hex = Touhou_World.getBulletColor1();
        int r = Integer.parseInt(hex.substring(1, 3), 16);
        int g = Integer.parseInt(hex.substring(3, 5), 16);
        int b = Integer.parseInt(hex.substring(5, 7), 16);
        red[0] = r / 255.0f;
        green[0] = g / 255.0f;
        blue[0] = b / 255.0f;
        //2
        hex = Touhou_World.getBulletColor2();
        r = Integer.parseInt(hex.substring(1, 3), 16);
        g = Integer.parseInt(hex.substring(3, 5), 16);
        b = Integer.parseInt(hex.substring(5, 7), 16);
        red[1] = r / 255.0f;
        green[1] = g / 255.0f;
        blue[1] = b / 255.0f;
        //3
        hex = Touhou_World.getBulletColor3();
        r = Integer.parseInt(hex.substring(1, 3), 16);
        g = Integer.parseInt(hex.substring(3, 5), 16);
        b = Integer.parseInt(hex.substring(5, 7), 16);
        red[2] = r / 255.0f;
        green[2] = g / 255.0f;
        blue[2] = b / 255.0f;
        //4
        hex = Touhou_World.getBulletColor4();
        r = Integer.parseInt(hex.substring(1, 3), 16);
        g = Integer.parseInt(hex.substring(3, 5), 16);
        b = Integer.parseInt(hex.substring(5, 7), 16);
        red[3] = r / 255.0f;
        green[3] = g / 255.0f;
        blue[3] = b / 255.0f;
    }

    public static int cooldown1 = 0;
    public static int cooldown2 = 0;
    public static int cooldown3 = 0;
    public static int cooldown4 = 0;


    private static boolean compuctUI = false;
    private static int beforeP = 0;
    public static int beforePTime = 0;

    @SubscribeEvent
    public static void onRenderGui(RenderGuiOverlayEvent.Post event) {
        if (event.getOverlay() == VanillaGuiOverlay.BOSS_EVENT_PROGRESS.type()) return;
        GuiGraphics guiGraphics = event.getGuiGraphics();
        Minecraft mc = Minecraft.getInstance();
        Window window = mc.getWindow();
        screenWidth = window.getGuiScaledWidth();
        screenHeight = window.getGuiScaledHeight();

        PoseStack poseStack = guiGraphics.pose();

        compuctUI = Touhou_World.getCompactUI();

        renderBullet(guiGraphics);
        renderSpellCard(guiGraphics, event, mc);
        renderTemperament(guiGraphics, mc);
        renderTacticalAbility(guiGraphics, event, mc);

        var player = mc.player;
        if (player != null) {
            int badgeX = 10;
            int badgeY;
            int spellY;
            if (compuctUI) {
                badgeY = screenHeight - 60;
                spellY = screenHeight - 92;
            } else {
                badgeY = 10;
                spellY = 42;
            }
            player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                String soul = cap.getSoul();
                if ("Reimu".equals(soul)) {
                    guiGraphics.blit(UI_REIMU_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                if ("Marisa".equals(soul)) {
                    guiGraphics.blit(UI_MARISA_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                if ("Rumia".equals(soul)) {
                    guiGraphics.blit(UI_RUMIA_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                if ("Cirno".equals(soul)) {
                    guiGraphics.blit(UI_CIRNO_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                if ("Meirin".equals(soul)) {
                    guiGraphics.blit(UI_MEIRIN_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                if ("Patchouli".equals(soul)) {
                    guiGraphics.blit(UI_PATCHOULI_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                if ("Sakuya".equals(soul)) {
                    guiGraphics.blit(UI_SAKUYA_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                if ("Remilia".equals(soul)) {
                    guiGraphics.blit(UI_REMILIA_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                if ("Flandre".equals(soul)) {
                    guiGraphics.blit(UI_FLANDRE_BADGE, badgeX, badgeY, 0, 0, 32, 32, 32, 32);
                }
                //SpellCardUI
                guiGraphics.blit(UI_SPELL_DISC, badgeX, spellY, 0, 0, 32, 32, 32, 32);
                    String spellName = SpellcardData.getSpellCardName(soul, cap.getSpellSlot());
                    ResourceLocation UI_SPELL_CARD = null;
                    if (!"".equals(spellName)) UI_SPELL_CARD = UI_SPELL.get(spellName);
                    if (UI_SPELL_CARD != null) guiGraphics.blit(UI_SPELL_CARD, badgeX, spellY, 0, 0, 32, 32, 32, 32);
                if (KeyInputHandler.canShoot() == 2) {
                    float angle = (Minecraft.getInstance().level.getGameTime() % 360) * 4;
                    poseStack.pushPose();
                    poseStack.translate(badgeX + 16, spellY +  16, 0);
                    poseStack.mulPose(Axis.ZP.rotationDegrees(angle));
                    poseStack.translate(-16, -16, 0);
                    guiGraphics.blit(UI_SPELL_DISC, 0, 0, 0, 0, 32, 32, 32, 32);
                    poseStack.popPose();
                }
            });
        }
    }

    @SubscribeEvent
    public static void onRenderGuiOverlay(RenderGuiOverlayEvent.Post event) {
        var mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) return;

        player.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(cap -> {
            player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(capPS -> {
                int mp = cap.getMagicalPower();
                int mpMax = capPS.getStatus(7);

                var guiGraphics = event.getGuiGraphics();
                Window window = mc.getWindow();
                int screenHeight = window.getGuiScaledHeight();
                int x = 3, y = screenHeight - 4, width = 5, height = 100;
                if (compuctUI) {
                    x = 6; width = 3;
                }
                if (!compuctUI || mp < mpMax) {
                    guiGraphics.fill(x, y, x + width, y - height, 0xFF555555);
                    int barHeight = (int) ((Math.min((double) mp / mpMax, 1)) * height);
                    guiGraphics.fill(x, y, x + width, y - barHeight, 0xFF800080);
                    int needMP = 0;
                    if (Touhou_World.getSelectBulletType() == 1) needMP = ShootBulletPacket.mpCost1;
                    if (Touhou_World.getSelectBulletType() == 2) needMP = ShootBulletPacket.mpCost2;
                    if (Touhou_World.getSelectBulletType() == 3) needMP = ShootBulletPacket.mpCost3;
                    if (Touhou_World.getSelectBulletType() == 4) needMP = ShootBulletPacket.mpCost4;
                    int barMpHeight = (int) (((double) needMP / mpMax) * height);
                    guiGraphics.fill(x, y, x + width, y - barMpHeight, 0x40FF0000);
                }
            });
        });
        if (!compuctUI) {
            Window window = mc.getWindow();
            int screenHeight = window.getGuiScaledHeight();
            var guiGraphics = event.getGuiGraphics();
            for (int i = 0; i < 4; i++) {
                String type = "";
                if (i == 0) type = Touhou_World.getBulletPower1();
                if (i == 1) type = Touhou_World.getBulletPower2();
                if (i == 2) type = Touhou_World.getBulletPower3();
                if (i == 3) type = Touhou_World.getBulletPower4();
                if ("陽気".equals(type)) {
                    guiGraphics.fill(30, screenHeight - 64 + 20 * i, 35, screenHeight - 80 + 20 * i, 0xFFFFFFFF);
                } else {
                    guiGraphics.fill(30, screenHeight - 64 + 20 * i, 35, screenHeight - 80 + 20 * i, 0xFF000000);
                }
            }
        }else {
            Window window = mc.getWindow();
            int screenHeight = window.getGuiScaledHeight();
            var guiGraphics = event.getGuiGraphics();
            String type = "";
            if (Touhou_World.getSelectBulletType() - 1 == 0) type = Touhou_World.getBulletPower1();
            if (Touhou_World.getSelectBulletType() - 1 == 1) type = Touhou_World.getBulletPower2();
            if (Touhou_World.getSelectBulletType() - 1 == 2) type = Touhou_World.getBulletPower3();
            if (Touhou_World.getSelectBulletType() - 1 == 3) type = Touhou_World.getBulletPower4();
            if ("陽気".equals(type)) {
                guiGraphics.fill(30, screenHeight - 4, 35, screenHeight - 20, 0xFFFFFFFF);
            } else {
                guiGraphics.fill(30, screenHeight - 4, 35, screenHeight - 20, 0xFF000000);
            }
        }
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            int sg = cap.getSpellGauge();

            var guiGraphics = event.getGuiGraphics();
            Window window = mc.getWindow();
            int screenHeight = window.getGuiScaledHeight();
            int x = 3, y = screenHeight - 120, width = 5, height = 160;
            if (compuctUI) {
                x = 1; y = screenHeight - 4; width = 3; height = 160;
            }

            if (!compuctUI || sg != 0) {
                guiGraphics.fill(x, y, x + width, y - height, 0xFF2E6B32);
                int barHeight = (int) ((sg / 600.0) * height);
                guiGraphics.fill(x, y, x + width, y - barHeight, useSpell() ? 0xFF28C532 : 0xFF1B8622);
            }

            //point
            int p = cap.getPoint();
            x = 10; y = screenHeight - 120; width = 3; height = 160;
            if (compuctUI) {
                x = 4; y = screenHeight - 4; width = 2; height = 160;
            }

            if (beforeP != p) beforePTime = 0;
            if (!compuctUI || beforePTime < 20) {
                guiGraphics.fill(x, y, x + width, y - height, 0xFF350000);
                int barHeight = (int) ((p / 100.0) * height);
                guiGraphics.fill(x, y, x + width, y - barHeight, 0xFFFF0000);
                if (compuctUI) {
                    beforeP = p;
                }
            }
        });
        //上部経験値
        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();
        GuiGraphics guiGraphics = event.getGuiGraphics();
        PoseStack poseStack = guiGraphics.pose();
        int x = screenWidth / 2;
        if (!compuctUI) {
            guiGraphics.blit(UI_XP_GAGE, screenWidth - 64, 0, 0, 0, 64, 64, 64, 64);
            player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                Font font = mc.font;
                int s0 = cap.getStatus(0);
                int s2 = cap.getStatus(2);
                //ゲージ
                guiGraphics.fill(screenWidth - 64, 0, screenWidth, 64, 0x40000000);
                guiGraphics.fill(screenWidth - 64, 0, screenWidth, 64 - (64 * s0 / s2), 0x40000000);
                // 表示したいテキスト
                String text = s0 < 252550 ? s0 + "/" + s2 : "Max";
                int textWidth = font.width(text);
                // 色 (ARGB) 0xAARRGGBB
                int color = 0xFFFFFFFF; // 白
                event.getGuiGraphics().drawString(font, text, screenWidth - 32 - textWidth / 2, 30, color, false);
            });
        }else {
            player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                Font font = mc.font;
                int s0 = cap.getStatus(0);
                int s2 = cap.getStatus(2);
                //ゲージ
                guiGraphics.fill(80, screenHeight - 4, 150, screenHeight - 20, 0xFFFFFFFF);
                guiGraphics.fill(80, screenHeight - 4, 150, screenHeight - 20, 0x40000000);
                guiGraphics.fill(80, screenHeight - 4, 150 - (70*s0/s2), screenHeight - 20, 0x40000000);
                // 表示したいテキスト
                String text = s0 < 252550 ? s0 + "/" + s2 : "Max";
                int textWidth = font.width(text);
                // 色 (ARGB) 0xAARRGGBB
                int color = 0xFFFFFFFF; // 白
                event.getGuiGraphics().drawString(font, text, 115 - textWidth / 2, screenHeight - 15, color, false);
            });
        }

        if (compuctUI) {
            Font font = mc.font;
            String text = "";
            if (KeyInputHandler.canShoot() == 1) text = TEXT_MODE.getString() + " " + TEXT_SHOOT_BULLET.getString();
            if (KeyInputHandler.canShoot() == 2) text = TEXT_MODE.getString() + " " + TEXT_USE_SPELL_CARD.getString();
            if (KeyInputHandler.canShoot() == 3) text = TEXT_MODE.getString() + " " + TEXT_USE_TACTICAL_ABILITY.getString();
            if (KeyInputHandler.canShoot() == 4) text = TEXT_MODE.getString() + " " + TEXT_OFF.getString();
            event.getGuiGraphics().drawString(font, text, 50, screenHeight - 30, 0xFFFFFFFF, false);

            player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                String soul = cap.getSoul();
                player.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(capT -> {
                    int type = capT.getType();
                    String textA = "";
                    if ("Rumia".equals(soul)) {
                        if (type == 1) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_RUMIA_DARKNESS_ROOM.getString();
                        if (type == 2) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_RUMIA_COLLECT_DARKNESS.getString();
                        if (type == 3) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_RUMIA_DARK_AURA.getString();
                        if (type == 4) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_RUMIA_DARK_SIDE.getString();
                    }
                    if ("Cirno".equals(soul)) {
                        if (type == 1) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_CIRNO_COOLING.getString();
                        if (type == 2) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_CIRNO_FREEZE.getString();
                        if (type == 3) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_CIRNO_ICE_FIELD.getString();
                        if (type == 4) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_CIRNO_PROTECT_FIRE.getString();
                    }
                    if ("Meirin".equals(soul)) {
                        if (type == 1) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_MEIRIN_POWER.getString();
                        if (type == 2) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_MEIRIN_DIG.getString();
                        if (type == 3) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_MEIRIN_SPEED.getString();
                        if (type == 4) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_MEIRIN_JUMP.getString();
                    }
                    if ("Patchouli".equals(soul)) {
                        if (type == 1) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_PATCHOULI_FLAME_FIRE.getString();
                        if (type == 2) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_PATCHOULI_FLAME_WOOD.getString();
                        if (type == 3) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_PATCHOULI_FLAME_WATER.getString();
                        if (type == 4) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_PATCHOULI_FLAME_GOLD.getString();
                    }
                    if ("Sakuya".equals(soul)) {
                        if (type == 1) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_SAKUYA_TIME_BARRIER.getString();
                        if (type == 2) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_SAKUYA_TIME_HEAL.getString();
                        if (type == 3) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_SAKUYA_COMPLETELY_STEALTHY.getString();
                        if (type == 4) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_SAKUYA_PERFECT_WORLD.getString();
                    }
                    if ("Remilia".equals(soul)) {
                        if (type == 1) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_REMILIA_BLOOD_HEAL.getString();
                        if (type == 2) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_REMILIA_BLOOD_MANA.getString();
                        if (type == 3) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_REMILIA_BLOOD_POWER.getString();
                        if (type == 4) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_REMILIA_BLOOD_SPEED.getString();
                    }
                    if ("Flandre".equals(soul)) {
                        if (type == 1) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_FLANDRE_BLOOD_HEAL.getString();
                        if (type == 2) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_FLANDRE_BAT_POWER.getString();
                        if (type == 3) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_FLANDRE_EXPROTION_BLOCK.getString();
                        if (type == 4) textA = TEXT_TACTICAL_ABILITY.getString() + " " + TEXT_FLANDRE_GRIP_AND_BREAK_DOWN.getString();
                    }
                    event.getGuiGraphics().drawString(font, textA, 50, screenHeight - 70, 0xFFFFFFFF, false);
                });
                String spellName = SpellcardData.getSpellCardName(soul, cap.getSpellSlot());
                if (!"".equals(spellName)) {
                    Component comp = SpellcardData.getCachedComponent(spellName);
                    event.getGuiGraphics().drawString(font, TEXT_SPELL_CARD.getString() + " " + comp.getString(), 50, screenHeight - 85, 0xFFFFFFFF, false);
                }
            });
        }
    }


    @SubscribeEvent
    public static void onRenderOverlay(RenderGuiOverlayEvent.Post event) {
        var mc = Minecraft.getInstance();
        var player = mc.player;
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            if ("Flandre".equals(soul)) {
                FlandreOverlay.flandreOnRenderOverlay(event);
            }
        });
    }



    private static void renderBullet(GuiGraphics guiGraphics) {
        int bulletIconSize = 16;
        Integer type = Touhou_World.getSelectBulletType();
        if (!compuctUI) {
            //Small
            float r1 = red[0];
            float g1 = green[0];
            float b1 = blue[0];
            RenderSystem.setShaderColor(r1, g1, b1, 1.0F);
            guiGraphics.blit(UI_SMALL_BULLET_OUT, 10, screenHeight - 80, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
            RenderSystem.setShaderColor(1F, 1F, 1F, 1.0F);
            guiGraphics.blit(UI_SMALL_BULLET_MID, 10, screenHeight - 80, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
            //Normal
            float r2 = red[1];
            float g2 = green[1];
            float b2 = blue[1];
            RenderSystem.setShaderColor(r2, g2, b2, 1.0F);
            guiGraphics.blit(UI_NORMAL_BULLET_OUT, 10, screenHeight - 60, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
            RenderSystem.setShaderColor(1F, 1F, 1F, 1.0F);
            guiGraphics.blit(UI_NORMAL_BULLET_MID, 10, screenHeight - 60, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
            //Big
            float r3 = red[2];
            float g3 = green[2];
            float b3 = blue[2];
            RenderSystem.setShaderColor(r3, g3, b3, 1.0F);
            guiGraphics.blit(UI_BIG_BULLET_MID, 10, screenHeight - 40, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
            RenderSystem.setShaderColor(1F, 1F, 1F, 1.0F);
            guiGraphics.blit(UI_BIG_BULLET_OUT, 10, screenHeight - 40, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
            //Aura
            float r4 = red[3];
            float g4 = green[3];
            float b4 = blue[3];
            RenderSystem.setShaderColor(r4, g4, b4, 1.0F);
            guiGraphics.blit(UI_AURA_BULLET_OUT, 10, screenHeight - 20, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
            RenderSystem.setShaderColor(1F, 1F, 1F, 1.0F);
            guiGraphics.blit(UI_AURA_BULLET_MID, 10, screenHeight - 20, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
            //Select
            int safeType = (type == null) ? 1 : type;
            ResourceLocation UI_BULLET5;
            if (KeyInputHandler.canShoot() == 1) {
                UI_BULLET5 = UI_SELECT_BULLET;
            }else {
                UI_BULLET5 = UI_SELECT_BULLET_OFF;
            }
            guiGraphics.blit(UI_BULLET5, 40, screenHeight - 100 + 20*safeType, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
        }else {
            ResourceLocation UI_BULLET_D = null;
            ResourceLocation UI_BULLET_C = null;
            if (type == 1) {
                UI_BULLET_D = UI_SMALL_BULLET_MID;
                UI_BULLET_C = UI_SMALL_BULLET_OUT;
            }
            if (type == 2) {
                UI_BULLET_D = UI_NORMAL_BULLET_MID;
                UI_BULLET_C = UI_NORMAL_BULLET_OUT;
            }
            if (type == 3) {
                UI_BULLET_D = UI_BIG_BULLET_OUT;
                UI_BULLET_C = UI_BIG_BULLET_MID;
            }
            if (type == 4) {
                UI_BULLET_D = UI_AURA_BULLET_MID;
                UI_BULLET_C = UI_AURA_BULLET_OUT;
            }
            if (UI_BULLET_D == null || UI_BULLET_C == null) return;
            float r = red[type - 1];
            float g = green[type - 1];
            float b = blue[type - 1];
            RenderSystem.setShaderColor(r, g, b, 1.0F);
            guiGraphics.blit(UI_BULLET_C, 10, screenHeight - 20, 0, 0, 16, 16, 16, 16);
            RenderSystem.setShaderColor(1F, 1F, 1F, 1.0F);
            guiGraphics.blit(UI_BULLET_D, 10, screenHeight - 20, 0, 0, 16, 16, 16, 16);
        }
    }

    private static void renderSpellCard(GuiGraphics guiGraphics, RenderGuiOverlayEvent.Post event, Minecraft mc) {
        if (mc == null) return;
        var player = mc.player;
        if (player == null) return;
        int bulletIconSize = 16;
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            int sp = cap.getSpellPoint();
            if (!compuctUI) {
                for (int i = 1; i <= 8; i++) {
                    if (i <= sp) {
                        guiGraphics.blit(UI_SPELL_POINT, 15, screenHeight - 120 - 20 * i, 0, 0, bulletIconSize, bulletIconSize, 16, 16);
                    }
                }
            }else {
                Font font = mc.font;
                guiGraphics.blit(UI_SPELL_POINT, 40, screenHeight - 20, 0, 0, 16, 16, 16, 16);
                event.getGuiGraphics().drawString(font, "× " + sp, 58, screenHeight - 16, 0xFFFFFFFF, false);
            }
        });
    }

    private static void renderTemperament(GuiGraphics guiGraphics, Minecraft mc) {
        if (mc == null) return;
        var player = mc.player;
        if (player == null) return;
        PoseStack poseStack = guiGraphics.pose();

        poseStack.pushPose();
        poseStack.scale(0.5F, 0.5F, 1.0F);
        player.getCapability(TemperamentCapability.INSTANCE).ifPresent(capT -> {
            if (!compuctUI) {
                for (int i = 0; i < 7; i++) {
                    guiGraphics.blit(UI_TEMPERAMENT.get(temperamentName[i]), screenWidth * 2 - 32, 200 + 42 * i, 0, 0, 32, 32, 32, 32);
                    int t = capT.getTemperament(i);
                    int eP = capT.getEffectTemperamentPlus(i);
                    int eM = capT.getEffectTemperamentMinus(i);
                    int temperament = t + eP + eM;
                    if (temperament != 0) {
                        ResourceLocation UI_TEMPERAMENT_EFFECT = null;
                        if (temperament <= -2) UI_TEMPERAMENT_EFFECT = UI_TEMPERAMENT_EFFECT_DOWN_MINUS;
                        if (temperament == -1) UI_TEMPERAMENT_EFFECT = UI_TEMPERAMENT_EFFECT_DOWN;
                        if (temperament == 1) UI_TEMPERAMENT_EFFECT = UI_TEMPERAMENT_EFFECT_UP;
                        if (temperament >= 2) UI_TEMPERAMENT_EFFECT = UI_TEMPERAMENT_EFFECT_UP_PLUS;
                        if (UI_TEMPERAMENT_EFFECT != null)
                            guiGraphics.blit(UI_TEMPERAMENT_EFFECT, screenWidth * 2 - 67, 200 + 42 * i, 0, 0, 32, 32, 32, 32);
                    }
                }
            }else {
                int count = 0;
                for (int i = 0; i < 7; i ++) {
                    int t = capT.getTemperament(i);
                    int eP = capT.getEffectTemperamentPlus(i);
                    int eM = capT.getEffectTemperamentMinus(i);
                    int temperament = t + eP + eM;
                    if (temperament != 0) {
                        guiGraphics.blit(UI_TEMPERAMENT.get(temperamentName[i]), screenWidth*2 - 40 - 40*count, (screenHeight - 20)*2, 0, 0, 32, 32, 32, 32);

                        ResourceLocation UI_TEMPERAMENT_EFFECT = null;
                        if (temperament <= -2) UI_TEMPERAMENT_EFFECT = UI_TEMPERAMENT_EFFECT_DOWN_MINUS;
                        if (temperament == -1) UI_TEMPERAMENT_EFFECT = UI_TEMPERAMENT_EFFECT_DOWN;
                        if (temperament == 1) UI_TEMPERAMENT_EFFECT = UI_TEMPERAMENT_EFFECT_UP;
                        if (temperament >= 2) UI_TEMPERAMENT_EFFECT = UI_TEMPERAMENT_EFFECT_UP_PLUS;
                        if (UI_TEMPERAMENT_EFFECT != null) guiGraphics.blit(UI_TEMPERAMENT_EFFECT, screenWidth*2 - 40 - 40*count, (screenHeight - 20)*2 - 40, 0, 0, 32, 32, 32, 32);
                        count ++;
                    }
                }
            }

        });
        poseStack.popPose();
    }

    private static void renderTacticalAbility(GuiGraphics guiGraphics, RenderGuiOverlayEvent.Post event, Minecraft mc) {
        if (mc == null) return;
        var player = mc.player;
        if (player == null) return;
        PoseStack poseStack = guiGraphics.pose();
        poseStack.pushPose();
        poseStack.scale(0.75F, 0.75F, 1.0F);
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            ResourceLocation UI_ABILITY_1 = null;
            ResourceLocation UI_ABILITY_2 = null;
            ResourceLocation UI_ABILITY_3 = null;
            ResourceLocation UI_ABILITY_4 = null;
            int textColor = 0;
            if ("Rumia".equals(soul)) {
                textColor = 0xFFFFFFFF;
                UI_ABILITY_1 = UI_RUMIA_DARKNESS_ROOM_ABILITY;
                UI_ABILITY_2 = UI_RUMIA_COLLECT_DARKNESS_ABILITY;
                UI_ABILITY_3 = UI_RUMIA_DARK_AURA_ABILITY;
                UI_ABILITY_4 = UI_RUMIA_DARK_SIDE_ABILITY;
            }
            if ("Cirno".equals(soul)) {
                textColor = 0x00000000;
                UI_ABILITY_1 = UI_CIRNO_COOLING_ABILITY;
                UI_ABILITY_2 = UI_CIRNO_FREEZE_ABILITY;
                UI_ABILITY_3 = UI_CIRNO_ICE_FIELD_ABILITY;
                UI_ABILITY_4 = UI_CIRNO_PROTECT_FIRE_ABILITY;
            }
            if ("Meirin".equals(soul)) {
                textColor = 0x00000000;
                UI_ABILITY_1 = UI_MEIRIN_POWER_ABILITY;
                UI_ABILITY_2 = UI_MEIRIN_DIG_ABILITY;
                UI_ABILITY_3 = UI_MEIRIN_SPEED_ABILITY;
                UI_ABILITY_4 = UI_MEIRIN_JUMP_ABILITY;
            }
            if ("Patchouli".equals(soul)) {
                textColor = 0x00000000;
                UI_ABILITY_1 = UI_PATCHOULI_FLAME_FIRE_ABILITY;
                UI_ABILITY_2 = UI_PATCHOULI_FLAME_WOOD_ABILITY;
                UI_ABILITY_3 = UI_PATCHOULI_FLAME_WATER_ABILITY;
                UI_ABILITY_4 = UI_PATCHOULI_FLAME_GOLD_ABILITY;
            }
            if ("Sakuya".equals(soul)) {
                textColor = 0xFFFFFFFF;
                UI_ABILITY_1 = UI_SAKUYA_TIME_BARRIER_ABILITY;
                UI_ABILITY_2 = UI_SAKUYA_TIME_HEAL_ABILITY;
                UI_ABILITY_3 = UI_SAKUYA_COMPLETELY_STEALTHY_ABILITY;
                UI_ABILITY_4 = UI_SAKUYA_PERFECT_WORLD_ABILITY;
            }
            if ("Remilia".equals(soul)) {
                textColor = 0xFFFFFFFF;
                UI_ABILITY_1 = UI_REMILIA_BLOOD_HEAL_ABILITY;
                UI_ABILITY_2 = UI_REMILIA_BLOOD_MANA_ABILITY;
                UI_ABILITY_3 = UI_REMILIA_BLOOD_POWER_ABILITY;
                UI_ABILITY_4 = UI_REMILIA_BLOOD_SPEED_ABILITY;
            }
            if ("Flandre".equals(soul)) {
                textColor = 0xFFFFFFFF;
                UI_ABILITY_1 = UI_FLANDRE_BAT_HEAL_ABILITY;
                UI_ABILITY_2 = UI_FLANDRE_BAT_POWER_ABILITY;
                UI_ABILITY_3 = UI_FLANDRE_EXPROTION_BLOCK_ABILITY;
                UI_ABILITY_4 = UI_FLANDRE_GRIP_AND_BREAK_DOWN_ABILITY;
            }
            if (!compuctUI) {
                for (int i = 0; i < 4; i++) {
                    ResourceLocation UI_ABILITY = null;
                    if (i == 0) UI_ABILITY = UI_ABILITY_1;
                    if (i == 1) UI_ABILITY = UI_ABILITY_2;
                    if (i == 2) UI_ABILITY = UI_ABILITY_3;
                    if (i == 3) UI_ABILITY = UI_ABILITY_4;
                    if (UI_ABILITY == null) UI_ABILITY = UI_FRAME_ABILITY;
                    if (UI_ABILITY != null)
                        guiGraphics.blit(UI_ABILITY, (int) (screenWidth / 0.75) - 35, (int) ((screenHeight - 110) / 0.75) + 35 * i, 0, 0, 32, 32, 32, 32);
                    UI_ABILITY = null;
                    final int number = i;
                    player.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(capT -> {
                        int type = capT.getType();
                        ResourceLocation UI_SELECT;
                        if (KeyInputHandler.canShoot() == 3) {
                            UI_SELECT = UI_FRAME_SELECT_ABILITY;
                        } else {
                            UI_SELECT = UI_FRAME_SELECT_OFF_ABILITY;
                        }
                        if (type - 1 == number)
                            guiGraphics.blit(UI_SELECT, (int) (screenWidth / 0.75) - 35, (int) ((screenHeight - 110) / 0.75) + 35 * number, 0, 0, 32, 32, 32, 32);
                    });
                    Font font = mc.font;
                    if (cooldown1 > 0)
                        event.getGuiGraphics().drawString(font, Integer.toString((int) Math.ceil((double) cooldown1 / 20)), (int) (screenWidth / 0.75) - 29, (int) ((screenHeight - 95) / 0.75), textColor, false);
                    if (cooldown2 > 0)
                        event.getGuiGraphics().drawString(font, Integer.toString((int) Math.ceil((double) cooldown2 / 20)), (int) (screenWidth / 0.75) - 29, (int) ((screenHeight - 95) / 0.75) + 35, textColor, false);
                    if (cooldown3 > 0)
                        event.getGuiGraphics().drawString(font, Integer.toString((int) Math.ceil((double) cooldown3 / 20)), (int) (screenWidth / 0.75) - 29, (int) ((screenHeight - 95) / 0.75) + 70, textColor, false);
                    if (cooldown4 > 0)
                        event.getGuiGraphics().drawString(font, Integer.toString((int) Math.ceil((double) cooldown4 / 20)), (int) (screenWidth / 0.75) - 29, (int) ((screenHeight - 95) / 0.75) + 105, textColor, false);
                }
            }else {
                for (int i = 0; i < 4; i++) {
                    ResourceLocation UI_ABILITY = null;
                    if (i == 0) UI_ABILITY = UI_ABILITY_1;
                    if (i == 1) UI_ABILITY = UI_ABILITY_2;
                    if (i == 2) UI_ABILITY = UI_ABILITY_3;
                    if (i == 3) UI_ABILITY = UI_ABILITY_4;
                    if (UI_ABILITY == null) UI_ABILITY = UI_FRAME_ABILITY;
                    if (UI_ABILITY != null)
                        guiGraphics.blit(UI_ABILITY, (int) (45 / 0.75) + 35 * i, (int) ((screenHeight - 60) / 0.75), 0, 0, 32, 32, 32, 32);
                    UI_ABILITY = null;
                    final int number = i;
                    player.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(capT -> {
                        int type = capT.getType();
                        ResourceLocation UI_SELECT;
                        if (KeyInputHandler.canShoot() == 3) {
                            UI_SELECT = UI_FRAME_SELECT_ABILITY;
                        } else {
                            UI_SELECT = UI_FRAME_SELECT_OFF_ABILITY;
                        }
                        if (type - 1 == number)
                            guiGraphics.blit(UI_SELECT, (int) (45 / 0.75) + 35 * number, (int) ((screenHeight - 60) / 0.75), 0, 0, 32, 32, 32, 32);
                    });
                    Font font = mc.font;
                    if (cooldown1 > 0)
                        event.getGuiGraphics().drawString(font, Integer.toString((int) Math.ceil((double) cooldown1 / 20)), (int) (45 / 0.75) + 6, (int) ((screenHeight - 45) / 0.75), textColor, false);
                    if (cooldown2 > 0)
                        event.getGuiGraphics().drawString(font, Integer.toString((int) Math.ceil((double) cooldown2 / 20)), (int) (45 / 0.75) + 6 + 35, (int) ((screenHeight - 45) / 0.75), textColor, false);
                    if (cooldown3 > 0)
                        event.getGuiGraphics().drawString(font, Integer.toString((int) Math.ceil((double) cooldown3 / 20)), (int) (45 / 0.75) + 6 + 35 * 2, (int) ((screenHeight - 45) / 0.75), textColor, false);
                    if (cooldown4 > 0)
                        event.getGuiGraphics().drawString(font, Integer.toString((int) Math.ceil((double) cooldown4 / 20)), (int) (45 / 0.75) + 6 + 35 * 3, (int) ((screenHeight - 45) / 0.75), textColor, false);
                }
            }
        });
        poseStack.popPose();
    }
}
