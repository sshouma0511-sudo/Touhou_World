package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.client.gui.BulletColorScreen;
import com.touhou_world.touhou_world_mod.client.gui.PlayerStatusScreen;
import com.touhou_world.touhou_world_mod.client.gui.SpellCardScreen;
import com.touhou_world.touhou_world_mod.client.gui.TouhouWorldScreen;
import com.touhou_world.touhou_world_mod.entity.friendly.RumiaFriendly;
import com.touhou_world.touhou_world_mod.gacha.RequestGachaPacket;
import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import com.touhou_world.touhou_world_mod.network.*;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

import java.util.Random;

import static com.touhou_world.touhou_world_mod.client.ClientKeybinds.*;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class KeyInputHandler {
    private static int canShoot = 1; // 初期状態は撃てる
    private static int bulletType = 1;

    private static final Component TEXT_SHOOT_BULLET = Component.translatable("text.touhou_world.shoot_bullet");
    private static final Component TEXT_USE_SPELL_CARD = Component.translatable("text.touhou_world.use_spell_card");
    private static final Component TEXT_USE_TACTICAL_ABILITY = Component.translatable("text.touhou_world.use_tactical_ability");
    private static final Component TEXT_OFF = Component.translatable("text.touhou_world.off");

    // 毎tickでキー入力を確認
    @Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    public static class ForgeEvents {
        private static final Random RAND = new Random();
        private static int rightCrick = 0;
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (Minecraft.getInstance().player == null) return;
            if (rightCrick > 0) {
                rightCrick --;
            }

            while (SHOOT_BULLET_KEY.consumeClick()) {
                Player player = Minecraft.getInstance().player;
                Level world = Minecraft.getInstance().level;
                int key = SHOOT_BULLET_KEY.getKey().getValue();
                if (key == GLFW.GLFW_MOUSE_BUTTON_RIGHT && !player.getMainHandItem().isEmpty()) {
                    return;
                }

                if (!Touhou_World.getOffhandItem() && !player.getOffhandItem().isEmpty()) return;

                if (Touhou_World_Events.shotBullet == 0 && KeyInputHandler.canShoot() == 1) {
                    // クライアントで右クリックを検知 → サーバーに通知
                    int select = Touhou_World.getSelectBulletType();
                    int color1 = Integer.parseInt(Touhou_World.getBulletColor1().substring(1), 16);
                    int color2 = Integer.parseInt(Touhou_World.getBulletColor2().substring(1), 16);
                    int color3 = Integer.parseInt(Touhou_World.getBulletColor3().substring(1), 16);
                    int color4 = Integer.parseInt(Touhou_World.getBulletColor4().substring(1), 16);
                    String power1 = Touhou_World.getBulletPower1();
                    String power2 = Touhou_World.getBulletPower2();
                    String power3 = Touhou_World.getBulletPower3();
                    String power4 = Touhou_World.getBulletPower4();
                    player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                        String soul = cap.getSoul();
                        String tem = Touhou_World.shotBulletTem(soul);
                        NetworkHandler.sendToServer(new ShootBulletPacket(select, color1, color2, color3, color4, power1, power2, power3, power4, tem));
                        Touhou_World_Events.shotBullet = 15;
                    });
                }

                if (KeyInputHandler.canShoot() == 2) {
                    player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                        int sg = cap.getSpellGauge();
                        int sp = cap.getSpellPoint();
                        String soul = cap.getSoul();
                        if (Touhou_World_Events.lastClick && (sp >= 1 || sg >= 1) && !"Null".equals(soul)) {
                            Touhou_World_Events.useSpell = !Touhou_World_Events.useSpell;
                            Minecraft.getInstance().player.displayClientMessage(Component.literal(Touhou_World_Events.useSpell ? "on" : "off"), true);
                            //System.out.println("toggle! useSpell = " + useSpell);

                            if (Touhou_World_Events.useSpell && sg <= 0) {
                                NetworkHandler.sendToServer(new RequestSetSpellGaugePacket(600));
                                NetworkHandler.sendToServer(new RequestSetSpellPointPacket(sp - 1));
                            }
                        }
                    });
                    Touhou_World_Events.lastClick = false;
                }

                if (KeyInputHandler.canShoot() == 3) {
                    NetworkHandler.sendToServer(new TacticalAbilityPacket());
                }
            }

            while (TACTICAL_ABILITY_TOGGLE_KEY.consumeClick()) {
                Minecraft.getInstance().player.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
                    int type = cap.getType();
                    if (type < 4) {
                        NetworkHandler.sendToServer(new SyncTacticalAbilityTypePacket(type + 1));
                    } else {
                        NetworkHandler.sendToServer(new SyncTacticalAbilityTypePacket(1));
                    }
                });
            }

            while (USE_TACTICAL_ABILITY_KEY.consumeClick()) {
                NetworkHandler.sendToServer(new TacticalAbilityPacket());
            }

            // Nキーが押された瞬間
            while (SHOOT_TOGGLE_KEY.consumeClick()) {
                if (canShoot < 4) {
                    canShoot += 1;
                }else {
                    canShoot = 1;
                }
                if (canShoot == 1) Minecraft.getInstance().player.displayClientMessage(TEXT_SHOOT_BULLET, true);
                if (canShoot == 2) Minecraft.getInstance().player.displayClientMessage(TEXT_USE_SPELL_CARD, true);
                if (canShoot == 3) Minecraft.getInstance().player.displayClientMessage(TEXT_USE_TACTICAL_ABILITY, true);
                if (canShoot == 4) Minecraft.getInstance().player.displayClientMessage(TEXT_OFF, true);
            }
            // Bキーが押された瞬間
            while (BILLET_TOGGLE_KEY.consumeClick()) {
                if (canShoot == 1) {
                    int sle = Touhou_World.getSelectBulletType();
                    if (sle < 4) {
                        Touhou_World.setSelectBulletType(sle + 1);
                    } else {
                        Touhou_World.setSelectBulletType(1);
                    }
                }
                if (canShoot == 2) {
                    Minecraft.getInstance().player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                        String soul = cap.getSoul();
                        int slot = cap.getSpellSlot();
                        changeSpellCard(soul, slot);
                    });
                }
                if (canShoot == 3) {
                    Minecraft.getInstance().player.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
                        int type = cap.getType();
                        if (type < 4) {
                            NetworkHandler.sendToServer(new SyncTacticalAbilityTypePacket(type + 1));
                        } else {
                            NetworkHandler.sendToServer(new SyncTacticalAbilityTypePacket(1));
                        }
                    });
                }
            }
            //U
            if (OPEN_COLOR_GUI_KEY.consumeClick()) {
                Minecraft.getInstance().setScreen(new BulletColorScreen());
            }
            //H
            if (OPEN_STATUS_GUI_KEY.consumeClick()) {
                Minecraft.getInstance().setScreen(new PlayerStatusScreen());
            }
            if (OPEN_SPELL_CARD_GUI_KEY.consumeClick()) {
                Player player = Minecraft.getInstance().player;
                Minecraft.getInstance().setScreen(new SpellCardScreen());
                player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                    String soul = cap.getSoul();
                    String spellName = SpellcardData.getSpellCardName(soul, cap.getSpellSlot());
                    SpellCardScreen.PageName = "Top";
                    if (!"".equals(spellName)) SpellCardScreen.PageName = spellName;
                });

            }
            if (OPEN_TOUHOU_WORLD_SETTING_KEY.consumeClick()) {
                Minecraft.getInstance().setScreen(new TouhouWorldScreen());
            }
        }
        @SubscribeEvent
        public static void onEntityRightClick(PlayerInteractEvent.EntityInteract event) {
            Player player = event.getEntity();
            Level level = event.getLevel();
            ItemStack mainHand = player.getMainHandItem();
            ItemStack ticket_of_gacha = new ItemStack(Touhou_World_Items.TICKETOFGACHA.get());

            if (rightCrick > 0) return;

            Entity target = event.getTarget();

            // クライアント側
            if (level.isClientSide) {
                if (target instanceof RumiaFriendly rumiaFriendly) {
                    if (ItemStack.isSameItemSameTags(mainHand, ticket_of_gacha)) {
                        NetworkHandler.sendToServer(new RequestGachaPacket());
                        return;
                    }
                    int num = RAND.nextInt(5);
                    player.sendSystemMessage(Component.translatable("saying.touhou_world.rumia." + (num + 1)));
                    rightCrick = 20;
                }
            }
        }
    }

    public static int canShoot() {return canShoot;}
    public static void setBulletType(int type) {bulletType = type;}
    public static int bulletType() {return bulletType;}


    private static void changeSpellCard(String soul, int slot) {
        if ("Reimu".equals(soul)) {
            if (slot < 0) {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(slot + 1));
            } else {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
            }
        }
        if ("Rumia".equals(soul)) {
            if (slot < 2) {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(slot + 1));
            } else {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
            }
        }
        if ("Cirno".equals(soul)) {
            if (slot < 1) {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(slot + 1));
            } else {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
            }
        }
        if ("Meirin".equals(soul)) {
            if (slot < 2) {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(slot + 1));
            } else {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
            }
        }
        if ("Patchouli".equals(soul)) {
            if (slot < 3) {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(slot + 1));
            } else {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
            }
        }
        if ("Remilia".equals(soul)) {
            if (slot < 4) {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(slot + 1));
            } else {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
            }
        }
        if ("Flandre".equals(soul)) {
            if (slot < 9) {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(slot + 1));
            } else {
                NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
            }
        }
    }


}
