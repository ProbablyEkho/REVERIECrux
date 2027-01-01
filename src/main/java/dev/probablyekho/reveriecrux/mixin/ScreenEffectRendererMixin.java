package dev.probablyekho.reveriecrux.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenEffectRenderer.class)
public abstract class ScreenEffectRendererMixin {
    @WrapOperation(method = "getOverlayBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isViewBlocking(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Z"))
    private static boolean leavesOverlay(BlockState state, BlockGetter blockGetter, BlockPos blockPos, Operation<Boolean> original) {
        return original.call(state, blockGetter, blockPos) || state.is(BlockTags.LEAVES);
    }
    @Inject(method = "renderTex", at = @At("HEAD"), cancellable = true)
    private static void scrollingOverlay(TextureAtlasSprite texture, PoseStack poseStack, CallbackInfo ci) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;
        ci.cancel();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, texture.contents().name().withPath(path -> "textures/" + path + ".png"));
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor(0.5F, 0.5F, 0.5F, 1F);
        float yRot = -player.getYRot() / 32F;
        float xRot = player.getXRot() / 32F;
        Matrix4f matrix4f = poseStack.last().pose();
        BufferBuilder bufferbuilder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        bufferbuilder.addVertex(matrix4f, -1F, -1F, -0.5F).setUv(2F + yRot, 2F + xRot);
        bufferbuilder.addVertex(matrix4f, 1F, -1F, -0.5F).setUv(0F + yRot, 2F + xRot);
        bufferbuilder.addVertex(matrix4f, 1F, 1F, -0.5F).setUv(0F + yRot, 0F + xRot);
        bufferbuilder.addVertex(matrix4f, -1F, 1F, -0.5F).setUv(2F + yRot, 0F + xRot);
        BufferUploader.drawWithShader(bufferbuilder.buildOrThrow());
        RenderSystem.setShaderColor(1F, 1F, 1F, 1F);
        RenderSystem.disableBlend();
    }
}
