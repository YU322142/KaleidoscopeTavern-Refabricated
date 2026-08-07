package com.github.ysbbbbbb.kaleidoscopetavern.client.render.block;

import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.deco.GlasswareHolderBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.client.render.renderstate.GlasswareHolderBlockEntityRenderState;
import com.github.ysbbbbbb.kaleidoscopetavern.util.neo.ItemStackHandler;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

@Environment(EnvType.CLIENT)
public class GlasswareHolderBlockEntityRender implements BlockEntityRenderer<GlasswareHolderBlockEntity, GlasswareHolderBlockEntityRenderState> {
    public GlasswareHolderBlockEntityRender(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public @NonNull GlasswareHolderBlockEntityRenderState createRenderState() {
        return new GlasswareHolderBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(@NonNull GlasswareHolderBlockEntity holder, @NonNull GlasswareHolderBlockEntityRenderState renderState,
                                   float partialTick, @NonNull Vec3 cameraPos, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(holder, renderState, partialTick, cameraPos, crumblingOverlay);
        ItemStackHandler items = holder.getItems();
        List<GlasswareHolderBlockEntityRenderState.Entry> entries = new ArrayList<>();
        for (int i = 0; i < items.getSlots(); i++) {
            ItemStack stack = items.getStackInSlot(i);
            if (!stack.isEmpty() && stack.getItem() instanceof BlockItem blockItem) {
                entries.add(new GlasswareHolderBlockEntityRenderState.Entry(
                        blockItem.getBlock().defaultBlockState(), i));
            }
        }
        renderState.entries = entries;
    }

    @Override
    public void submit(@NonNull GlasswareHolderBlockEntityRenderState renderState, @NonNull PoseStack poseStack,
                       @NonNull SubmitNodeCollector submitNodeCollector, @NonNull CameraRenderState cameraRenderState) {
        for (GlasswareHolderBlockEntityRenderState.Entry entry : renderState.entries) {
            poseStack.pushPose();
            poseStack.translate(-0.25, 0.76, 0.75);
            poseStack.translate(0.5 * (entry.slot % 2), 0, 0.5 * (entry.slot / 2));
            poseStack.mulPose(Axis.XN.rotationDegrees(180));
            submitNodeCollector.submitBlock(poseStack, entry.blockState, renderState.lightCoords,
                    OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
        }
    }
}
