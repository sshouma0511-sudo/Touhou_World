package com.touhou_world.touhou_world_mod.gacha;

import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Random;

public class Gacha_TheEmbodimentOfScarletDevil {
    private static final Random RAND = new Random();

    //1 1 ~ 35 (35)
    private static final ItemStack copper_ingot = new ItemStack(Items.COPPER_INGOT);
    private static final ItemStack iron_ingot = new ItemStack(Items.IRON_INGOT);
    private static final ItemStack gold_ingot = new ItemStack(Items.GOLD_INGOT);
    private static final ItemStack lapis_lazuli = new ItemStack(Items.LAPIS_LAZULI);
    private static final ItemStack redstone = new ItemStack(Items.REDSTONE);
    private static final ItemStack fairy_dust = new ItemStack(Touhou_World_Items.FAIRYDUST.get());
    private static final ItemStack soul_fragment = new ItemStack(Touhou_World_Items.SOULFRAGMENT.get());
    //2 36 ~ 65 (30)
    private static final ItemStack diamond = new ItemStack(Items.DIAMOND);
    private static final ItemStack netherite_ingot = new ItemStack(Items.NETHERITE_INGOT);
    private static final ItemStack yatsuhashi = new ItemStack(Touhou_World_Items.YATSUHASHI.get());
    //3 66 ~ 80 (15)
    private static final ItemStack badge_fragment = new ItemStack(Touhou_World_Items.BADGE_FRAGMENT.get());
    private static final ItemStack yatsuhashi_fairy = new ItemStack(Touhou_World_Items.YATSUHASHI_FAIRY.get());
    private static final ItemStack yakitori_fairy = new ItemStack(Touhou_World_Items.YAKITORI_FAIRY.get());
    //4 81 ~ 90 (10)
    private static final ItemStack badge_reimu = new ItemStack(Touhou_World_Items.REIMU_BADGE.get());
    private static final ItemStack badge_rumia = new ItemStack(Touhou_World_Items.RUMIA_BADGE.get());
    private static final ItemStack badge_cirno = new ItemStack(Touhou_World_Items.CIRNO_BADGE.get());
    //5 91 ~ 97 (7)
    private static final ItemStack magatama_speed = new ItemStack(Touhou_World_Items.SPEED_MAGATAMA.get());
    private static final ItemStack magatama_heal = new ItemStack(Touhou_World_Items.HERL_MAGATAMA.get());
    private static final ItemStack magatama_recovery_magical = new ItemStack(Touhou_World_Items.RECOVERY_MAGICAL_MAGATAMA.get());
    //6 98 ~ 100 (3)
    private static final ItemStack maroon = new ItemStack(Touhou_World_Items.MAROON.get());
    private static final ItemStack spear_the_gungnir = new ItemStack(Touhou_World_Items.SPEAR_THE_GUNGNIR.get());
    private static final ItemStack levatein = new ItemStack(Touhou_World_Items.LEVATEIN.get());

    public static void ActiveGacha(ServerPlayer player, String pickUp) {
        ItemStack itemStack = null;
        int slot = player.getInventory().selected;
        int num = RAND.nextInt(100) + 1; // 1 ~ 100

        if (num >= 1 && num <= 35) {
            int ram = RAND.nextInt(7) + 1;
            if (ram == 1) itemStack = copper_ingot;
            if (ram == 2) itemStack = iron_ingot;
            if (ram == 3) itemStack = gold_ingot;
            if (ram == 4) itemStack = lapis_lazuli;
            if (ram == 5) itemStack = redstone;
            if (ram == 6) itemStack = fairy_dust;
            if (ram == 7) itemStack = soul_fragment;
            int stack = RAND.nextInt(16) + 25;
            itemStack.setCount(stack);
        }
        if (num >= 36 && num <= 65) {
            int ram = RAND.nextInt(3) + 1;
            if (ram == 1) itemStack = diamond;
            if (ram == 2) itemStack = netherite_ingot;
            if (ram == 3) itemStack = yatsuhashi;
            int stack = RAND.nextInt(8) + 8;
            itemStack.setCount(stack);
        }
        if (num >= 66 && num <= 80) {
            int ram = RAND.nextInt(3) + 1;
            if (ram == 1) itemStack = badge_fragment;
            if (ram == 2) itemStack = yatsuhashi_fairy;
            if (ram == 3) itemStack = yakitori_fairy;
            int stack = RAND.nextInt(2) + 1;
            itemStack.setCount(stack);
        }
        if (num >= 81 && num <= 90) {
            int ram = RAND.nextInt(3) + 1;
            if (ram == 1) itemStack = badge_reimu;
            if (ram == 2) itemStack = badge_rumia;
            if (ram == 3) itemStack = badge_cirno;
        }
        if (num >= 91 && num <= 97) {
            int ram = RAND.nextInt(3) + 1;
            if (ram == 1) itemStack = magatama_speed;
            if (ram == 2) itemStack = magatama_heal;
            if (ram == 3) itemStack = magatama_recovery_magical;
        }
        if (num >= 98 && num <= 100) {
            int ram = RAND.nextInt(3) + 1;
            if (ram == 1) itemStack = maroon;
            if (ram == 2) itemStack = spear_the_gungnir;
            if (ram == 3) itemStack = levatein;
            player.getAdvancements().award(
                    player.server.getAdvancements().getAdvancement(
                            new ResourceLocation("touhou_world", "sss")
                    ),
                    "triggered"
            );
        }
        if (itemStack == null) return;
        player.getInventory().items.set(slot, itemStack.copy());
    }
}
