package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.client.HUD.HUDOverlay;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.network.RequestSetSpellGaugePacket;
import com.touhou_world.touhou_world_mod.network.RequestSetSpellPointPacket;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusPacket;
import com.touhou_world.touhou_world_mod.network.TacticalAbilityPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;


import static com.touhou_world.touhou_world_mod.client.ClientKeybinds.SHOOT_BULLET_KEY;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class Touhou_World_Events {
    public static int shotBullet = 0;
    public static boolean useSpell = false;

    public static boolean lastClick = false;

    @SubscribeEvent
    public static void onRightClick(PlayerInteractEvent.RightClickEmpty event) {
        Player player = event.getEntity();
        Level world = event.getLevel();
        if (!world.isClientSide) return;

        int key = SHOOT_BULLET_KEY.getKey().getValue();
        if (key != GLFW.GLFW_KEY_UNKNOWN) {
            return;
        }

        if (!Touhou_World.getOffhandItem() && !player.getOffhandItem().isEmpty()) return;

        if (world.isClientSide && shotBullet == 0 && KeyInputHandler.canShoot() == 1) {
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
                if (lastClick && (sp >= 1 || sg >= 1) && !"Null".equals(soul)) {
                    useSpell = !useSpell;
                    Minecraft.getInstance().player.displayClientMessage(Component.literal(useSpell ? "on" : "off"), true);
                    //System.out.println("toggle! useSpell = " + useSpell);

                    if (useSpell && sg <= 0) {
                        NetworkHandler.sendToServer(new RequestSetSpellGaugePacket(600));
                        NetworkHandler.sendToServer(new RequestSetSpellPointPacket(sp - 1));
                    }
                }
            });
            lastClick = false;
        }

        if (KeyInputHandler.canShoot() == 3) {
            NetworkHandler.sendToServer(new TacticalAbilityPacket());
        }
        
    }

    @SubscribeEvent
    public static void onClientTick(net.minecraftforge.event.TickEvent.ClientTickEvent event) {
        if (event.phase != net.minecraftforge.event.TickEvent.Phase.END) return;

        if (shotBullet > 0) {
            shotBullet--;
        }

        if (HUDOverlay.beforePTime < 20) {
            HUDOverlay.beforePTime ++;
        }

        // 接続が切れている（タイトル画面・ワールド退出直後など）なら何もしない
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getConnection() == null) {
            return;
        }

        if (useSpell) {
            NetworkHandler.sendToServer(new UseSpellCardPacket());
        }
        lastClick = true;
        var player = mc.player;
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            int sg = cap.getSpellGauge();
            if (useSpell && sg <= 0) {
                useSpell = false;
                Minecraft.getInstance().player.displayClientMessage(Component.literal("off"), true);
            }
        });
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            if (useSpell && (KeyInputHandler.canShoot() != 2 || "Null".equals(soul))) {
                useSpell = false;
                Minecraft.getInstance().player.displayClientMessage(Component.literal("off"), true);
            }
        });

        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int xpCurrent = cap.getStatus(0);
            int xpBorder = cap.getStatus(2);
            int xpIncrease = cap.getStatus(1);
            int statusScore = cap.getStatus(3);
            if (xpCurrent >= xpBorder) {
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(2, xpBorder + xpIncrease));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(1, xpIncrease + 50));
                if (xpCurrent < 257600) NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusScore + 1));
            }
        });
    }
    public static boolean useSpell() {return useSpell;}
}
