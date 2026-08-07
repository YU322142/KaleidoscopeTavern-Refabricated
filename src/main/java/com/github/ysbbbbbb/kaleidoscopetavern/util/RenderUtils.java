package com.github.ysbbbbbb.kaleidoscopetavern.util;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandler;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

@Environment(EnvType.CLIENT)
public class RenderUtils {
    private static final int ALPHA_MASK = 0xFF000000;

    public static void renderFluid(Fluid fluid, PoseStack poseStack, SubmitNodeCollector collector, int light, int size, float y) {
        renderFluid(fluid, null, null, poseStack, collector, light, size, y);
    }

    public static void renderFluid(Fluid fluid, BlockAndTintGetter level, BlockPos pos, PoseStack poseStack, SubmitNodeCollector collector, int light, int size, float y) {
        TextureAtlasSprite sprite = getStillFluidSprite(level, pos, fluid);
        int color = getFluidColor(level, pos, fluid);
        renderSurface(poseStack, collector, sprite, color, light, Mth.clamp(size, 1, 16), y);
    }

    public static void renderWaterFluid(BlockAndTintGetter level, BlockPos pos, Fluid fluid, PoseStack poseStack, SubmitNodeCollector collector, int light, int size, float y) {
        TextureAtlasSprite sprite = getStillFluidSprite(level, pos, fluid);
        renderSurface(poseStack, collector, sprite, -12618012, light, Mth.clamp(size, 1, 16), y);
    }

    public static void renderSurface(PoseStack poseStack, SubmitNodeCollector collector, TextureAtlasSprite sprite,
                                     int color, int light, int size, float y) {
        int tintedColor = ensureAlpha(color);
        collector.submitCustomGeometry(poseStack, RenderTypes.translucentMovingBlock(), (pose, vertexConsumer) -> {
            var matrix = pose.pose();
            int margin = (16 - size) / 2;
            float min = margin / 16f, max = 1 - margin / 16f;
            float spriteSize = size / 16f;

            vertexConsumer.addVertex(matrix, min, y, min)
                    .setColor(tintedColor)
                    .setUv(sprite.getU0(), sprite.getV0())
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(light)
                    .setNormal(0, 1, 0);
            vertexConsumer.addVertex(matrix, min, y, max)
                    .setColor(tintedColor)
                    .setUv(sprite.getU0(), sprite.getV(spriteSize))
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(light)
                    .setNormal(0, 1, 0);
            vertexConsumer.addVertex(matrix, max, y, max)
                    .setColor(tintedColor)
                    .setUv(sprite.getU(spriteSize), sprite.getV(spriteSize))
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(light)
                    .setNormal(0, 1, 0);
            vertexConsumer.addVertex(matrix, max, y, min)
                    .setColor(tintedColor)
                    .setUv(sprite.getU(spriteSize), sprite.getV0())
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(light)
                    .setNormal(0, 1, 0);
        });
    }

    public static float stableRandom(long posSeed, int index, int channel) {
        long h = posSeed ^ ((long) index * 0x9e3779b97f4a7c15L) ^ ((long) channel * 0x6c62272e07bb0142L);
        h = (h ^ (h >>> 30)) * 0xbf58476d1ce4e5b9L;
        h = (h ^ (h >>> 27)) * 0x94d049bb133111ebL;
        h ^= (h >>> 31);
        return (float) (int) h / (float) Integer.MAX_VALUE;
    }

    private static TextureAtlasSprite getStillFluidSprite(BlockAndTintGetter level, BlockPos pos, Fluid fluid) {
        FluidState state = fluid.defaultFluidState();
        FluidRenderHandler handler = FluidRenderHandlerRegistry.INSTANCE.get(fluid);
        if (handler != null) {
            TextureAtlasSprite[] sprites = handler.getFluidSprites(level, pos, state);
            if (sprites.length > 0 && sprites[0] != null) {
                return sprites[0];
            }
        }
        Identifier missing = MissingTextureAtlasSprite.getLocation();
        return Minecraft.getInstance().getModelManager().atlasManager.get(new Material(TextureAtlas.LOCATION_BLOCKS, missing));
    }

    private static int getFluidColor(BlockAndTintGetter level, BlockPos pos, Fluid fluid) {
        if (level == null || pos == null) {
            return 0xFFFFFFFF;
        }
        FluidState state = fluid.defaultFluidState();
        FluidRenderHandler handler = FluidRenderHandlerRegistry.INSTANCE.get(fluid);
        if (handler == null) {
            return 0xFFFFFFFF;
        }
        return handler.getFluidColor(level, pos, state);
    }

    private static int ensureAlpha(int color) {
        return (color & ALPHA_MASK) == 0 ? color | ALPHA_MASK : color;
    }
}
