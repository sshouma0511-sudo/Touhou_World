package com.touhou_world.touhou_world_mod.client.HUD;

import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;
import org.joml.Vector4f;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = "touhou_world", value = Dist.CLIENT)
public class FlandreOverlay {
    private static Matrix4f cachedWorldToClip = new Matrix4f();
    private static boolean hasCachedMatrix = false;

    private static final Map<UUID, Integer> uiTick = new HashMap<>();

    private static final ResourceLocation UI_PIN = new ResourceLocation("touhou_world", "textures/gui/things_eye/things_eye_pin.png");
    private static final ResourceLocation UI_POINT = new ResourceLocation("touhou_world", "textures/gui/things_eye/things_eye_point.png");
    private static final ResourceLocation UI_RING = new ResourceLocation("touhou_world", "textures/gui/things_eye/things_eye_ring.png");
    private static final ResourceLocation UI_RING_OUT = new ResourceLocation("touhou_world", "textures/gui/things_eye/things_eye_ring_out.png");

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;

        Vec3 cameraPos = event.getCamera().getPosition();

        // Forge 1.20.1 は getPoseStack() から ModelView 行列を取得する
        Matrix4f view = new Matrix4f(event.getPoseStack().last().pose());
        view.translate((float) -cameraPos.x, (float) -cameraPos.y, (float) -cameraPos.z);

        // Clip空間へ変換する行列（Projection * View）
        cachedWorldToClip = new Matrix4f(event.getProjectionMatrix()).mul(view);
        hasCachedMatrix = true;
    }
    public static void flandreOnRenderOverlay(RenderGuiOverlayEvent.Post event) {
        if (!hasCachedMatrix) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;
        if (!event.getOverlay().id().getPath().equals("hotbar")) return;

        GuiGraphics graphics = event.getGuiGraphics();
        Window window = mc.getWindow();

        int screenWidth = window.getGuiScaledWidth();
        int screenHeight = window.getGuiScaledHeight();
        float partialTick = event.getPartialTick();
        Vec3 cameraPos = mc.gameRenderer.getMainCamera().getPosition();

        for (Mob mob : mc.level.getEntitiesOfClass(
                Mob.class,
                mc.player.getBoundingBox().inflate(64))) {
            UUID id = mob.getUUID();
            if (!mob.isAlive()) {
                uiReset(id);
                continue;
            }

            double x = Mth.lerp(partialTick, mob.xo, mob.getX());
            double y = Mth.lerp(partialTick, mob.yo, mob.getY());
            double z = Mth.lerp(partialTick, mob.zo, mob.getZ());

            Vec3 mobCenter = new Vec3(x, y + mob.getBbHeight() * 0.5, z);

            // 壁越し表示を防止（必要なら一時的にコメントアウトして位置だけ確認）
            BlockHitResult hit = mc.level.clip(
                    new ClipContext(
                            cameraPos,
                            mobCenter,
                            ClipContext.Block.COLLIDER,
                            ClipContext.Fluid.NONE,
                            mc.player
                    )
            );
            if (hit.getType() == HitResult.Type.BLOCK) {
                uiReset(id);
                continue;
            }

            Vector4f clipPos = new Vector4f(
                    (float) mobCenter.x,
                    (float) mobCenter.y,
                    (float) mobCenter.z,
                    1.0f
            );
            cachedWorldToClip.transform(clipPos);

            // カメラの後ろは除外
            if (clipPos.w <= 0.05f) {
                uiReset(id);
                continue;
            }

            // NDC (-1..1) -> スクリーン座標
            float ndcX = clipPos.x / clipPos.w;
            float ndcY = clipPos.y / clipPos.w;

            double screenX = (ndcX * 0.5 + 0.5) * screenWidth;
            double screenY = (-ndcY * 0.5 + 0.5) * screenHeight;

            if (screenX < 0 || screenX >= screenWidth || screenY < 0 || screenY >= screenHeight) {
                uiReset(id);
                continue;
            }

            // 描画
            uiTick.putIfAbsent(id, 0);
            int ut = uiTick.get(id);

            int drawX = (int) Math.round(screenX);
            int drawY = (int) Math.round(screenY);

            thingsEye(ut, graphics, drawX, drawY);

            uiTick.put(id, Math.min(200, ut + 1));
        }
        for (Player mob : mc.level.getEntitiesOfClass(
                Player.class,
                mc.player.getBoundingBox().inflate(64))) {
            UUID id = mob.getUUID();
            if (!mob.isAlive() || mob == mc.player) {
                uiReset(id);
                continue;
            }

            double x = Mth.lerp(partialTick, mob.xo, mob.getX());
            double y = Mth.lerp(partialTick, mob.yo, mob.getY());
            double z = Mth.lerp(partialTick, mob.zo, mob.getZ());

            Vec3 mobCenter = new Vec3(x, y + mob.getBbHeight() * 0.5, z);

            // 壁越し表示を防止（必要なら一時的にコメントアウトして位置だけ確認）
            BlockHitResult hit = mc.level.clip(
                    new ClipContext(
                            cameraPos,
                            mobCenter,
                            ClipContext.Block.COLLIDER,
                            ClipContext.Fluid.NONE,
                            mc.player
                    )
            );
            if (hit.getType() == HitResult.Type.BLOCK) {
                uiReset(id);
                continue;
            }

            Vector4f clipPos = new Vector4f(
                    (float) mobCenter.x,
                    (float) mobCenter.y,
                    (float) mobCenter.z,
                    1.0f
            );
            cachedWorldToClip.transform(clipPos);

            // カメラの後ろは除外
            if (clipPos.w <= 0.05f) {
                uiReset(id);
                continue;
            }

            // NDC (-1..1) -> スクリーン座標
            float ndcX = clipPos.x / clipPos.w;
            float ndcY = clipPos.y / clipPos.w;

            double screenX = (ndcX * 0.5 + 0.5) * screenWidth;
            double screenY = (-ndcY * 0.5 + 0.5) * screenHeight;

            if (screenX < 0 || screenX >= screenWidth || screenY < 0 || screenY >= screenHeight) {
                uiReset(id);
                continue;
            }

            // 描画
            uiTick.putIfAbsent(id, 0);
            int ut = uiTick.get(id);

            int drawX = (int) Math.round(screenX);
            int drawY = (int) Math.round(screenY);

            thingsEye(ut, graphics, drawX, drawY);

            uiTick.put(id, Math.min(200, ut + 1));
        }
    }

    private static void uiReset(UUID id) {
        if (uiTick.containsKey(id)) {
            uiTick.remove(id);
        }
    }

    private static void thingsEye(int tick, GuiGraphics graphics, int baseX, int baseY) {
        PoseStack pose = graphics.pose();

        float angle = tick >= 40 ? 15 : (float) tick /4*9;
        int pinX = Math.min(tick/4, 10);
        int pinY = 2;
        float pinScale = 0.6F;
        float pointScale = 0.4F;
        float ringScale = 0.5F;
        float ringOutScale = 0.7F;

        if (tick < 200) {
            pose.pushPose();
            pose.translate(baseX, baseY, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(angle));
            pose.scale(pinScale, pinScale, pinScale);
            graphics.blit(UI_PIN, pinX, -8 + pinY, 0, 0, 16, 16, 16, 16);
            pose.popPose();

            pose.pushPose();
            pose.translate(baseX, baseY, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(-angle));
            pose.scale(pinScale, pinScale, pinScale);
            graphics.blit(UI_PIN, pinX, -8 - pinY, 0, 0, 16, 16, 16, 16);
            pose.popPose();

            pose.pushPose();
            pose.translate(baseX, baseY, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(angle + 180));
            pose.scale(pinScale, pinScale, pinScale);
            graphics.blit(UI_PIN, pinX, -8 + pinY, 0, 0, 16, 16, 16, 16);
            pose.popPose();

            pose.pushPose();
            pose.translate(baseX, baseY, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(-angle + 180));
            pose.scale(pinScale, pinScale, pinScale);
            graphics.blit(UI_PIN, pinX, -8 - pinY, 0, 0, 16, 16, 16, 16);
            pose.popPose();
        }

        if (tick >= 40) {
            pose.pushPose();
            pose.translate(baseX, baseY, 0);
            pose.scale(pointScale, pointScale, pointScale);
            graphics.blit(UI_POINT, -8, -8, 0, 0, 16, 16, 16, 16);
            pose.popPose();

            pose.pushPose();
            pose.translate(baseX, baseY, 0);
            pose.scale(ringScale, ringScale, ringScale);
            graphics.blit(UI_RING, -8, -8, 0, 0, 16, 16, 16, 16);
            pose.popPose();
            if (tick < 200) {
                pose.pushPose();
                pose.translate(baseX, baseY, 0);
                pose.scale(ringOutScale, ringOutScale, ringOutScale);
                graphics.blit(UI_RING_OUT, -16, -16, 0, 0, 32, 32, 32, 32);
                pose.popPose();
            }
        }
    }
}
