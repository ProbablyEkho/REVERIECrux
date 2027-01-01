package dev.probablyekho.reveriecrux.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import dev.probablyekho.reveriecrux.REVERIECrux;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    @Shadow @Nullable private ClientLevel level;
    @Unique
    private static final ResourceLocation REVERIE_SUN_LOCATION = ResourceLocation.fromNamespaceAndPath(REVERIECrux.MODID, "textures/environment/sun.png");
    @Unique
    private static final ResourceLocation REVERIE_SUN_OVERLAY_LOCATION = ResourceLocation.fromNamespaceAndPath(REVERIECrux.MODID, "textures/environment/sun_overlay.png");
    @Inject(method = "renderSky", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V", ordinal = 1))
    private void reverieSun(Matrix4f frustumMatrix, Matrix4f projectionMatrix, float partialTick, Camera camera, boolean isFoggy, Runnable skyFogSetup, CallbackInfo ci) {
        if (this.level == null) return;
        long time = this.level.getDayTime() % 24000L;
        if (time < 0) time += 24000L;
        int sunEepy = getSunEepy(time);
        int sunEmote = getSunEmote(time);
        float uvHorizontalMin = sunEepy * (1.0F / 7.0F);
        float uvHorizontalMax = (sunEepy + 1) * (1.0F / 7.0F);
        float uvVerticalMin = sunEmote * (1.0F / 3.0F);
        float uverticalMax = (sunEmote + 1) * (1.0F / 3.0F);
        float sizeBonus = 0F;
        if (time <= 6000L) {
            sizeBonus = (float) time / 6000F;
        } else if (time <= 12000L) {
            sizeBonus = (float) (12000L - time) / 6000F;
        }
        float size = 30F + sizeBonus * 20F;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, REVERIE_SUN_LOCATION);
        BufferBuilder bufferBuilder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        bufferBuilder.addVertex(frustumMatrix, -size, 100F, -size).setUv(uvHorizontalMin, uvVerticalMin);
        bufferBuilder.addVertex(frustumMatrix, size, 100F, -size).setUv(uvHorizontalMax, uvVerticalMin);
        bufferBuilder.addVertex(frustumMatrix, size, 100F, size).setUv(uvHorizontalMax, uverticalMax);
        bufferBuilder.addVertex(frustumMatrix, -size, 100F, size).setUv(uvHorizontalMin, uverticalMax);
        BufferUploader.drawWithShader(bufferBuilder.buildOrThrow());
        float angle = (this.level.getGameTime() + partialTick) * 0.0375F;
        float offsetX = Mth.cos(angle) * 1.5F;
        float offsetZ = Mth.sin(angle) * 1.5F;
        RenderSystem.setShaderTexture(0, REVERIE_SUN_OVERLAY_LOCATION);
        bufferBuilder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        bufferBuilder.addVertex(frustumMatrix, -size + offsetX, 99.9F, -size + offsetZ).setUv(uvHorizontalMin, uvVerticalMin);
        bufferBuilder.addVertex(frustumMatrix, size + offsetX, 99.9F, -size + offsetZ).setUv(uvHorizontalMax, uvVerticalMin);
        bufferBuilder.addVertex(frustumMatrix, size + offsetX, 99.9F, size + offsetZ).setUv(uvHorizontalMax, uverticalMax);
        bufferBuilder.addVertex(frustumMatrix, -size + offsetX, 99.9F, size + offsetZ).setUv(uvHorizontalMin, uverticalMax);
        BufferUploader.drawWithShader(bufferBuilder.buildOrThrow());
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }
    @Unique
    private static int getSunEepy(long time) {
        if (time < 5) {
            return 5;
        } else if (time < 500) {
            return 4;
        } else if (time < 505) {
            return 3;
        } else if (time < 2200) {
            return 2;
        } else if (time < 2205) {
            return 1;
        } else if (time < 9795) {
            return 0;
        } else if (time < 9800) {
            return 1;
        } else if (time < 11495) {
            return 2;
        } else if (time < 11500) {
            return 3;
        } else if (time < 11995) {
            return 4;
        } else if (time < 12000) {
            return 5;
        } else {
            return 6;
        }
    }
    @Unique
    private static int getSunEmote(long time) {
        if (time >= 6000L && time < 6600L) {
            return 2;
        } else if ((time >= 5700L && time < 6000L) || (time >= 6600L && time < 6900L)) {
            return 1;
        }
        if (time >= 18000L && time < 18600L) {
            return 2;
        } else if ((time >= 17700L && time < 18000L) || (time >= 18600L && time < 18900L)) {
            return 1;
        } else {
            return 0;
        }
    }
}
