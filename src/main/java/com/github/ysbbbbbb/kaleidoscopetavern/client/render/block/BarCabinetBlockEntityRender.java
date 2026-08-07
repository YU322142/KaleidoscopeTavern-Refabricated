package com.github.ysbbbbbb.kaleidoscopetavern.client.render.block;

import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.BarCabinetBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.brew.BarCabinetBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.client.render.renderstate.BarCabinetBlockEntityRenderState;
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
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class BarCabinetBlockEntityRender implements BlockEntityRenderer<BarCabinetBlockEntity, BarCabinetBlockEntityRenderState> {
    public BarCabinetBlockEntityRender(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public @NonNull BarCabinetBlockEntityRenderState createRenderState() {
        return new BarCabinetBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(@NonNull BarCabinetBlockEntity blockEntity, @NonNull BarCabinetBlockEntityRenderState renderState,
                                   float partialTick, @NonNull Vec3 cameraPos, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, crumblingOverlay);
        renderState.facing = blockEntity.getBlockState().getValue(BarCabinetBlock.FACING);
        renderState.single = blockEntity.isSingle();
        renderState.left = getDisplayedBlockState(blockEntity.getLeftItem());
        renderState.right = renderState.single ? null : getDisplayedBlockState(blockEntity.getRightItem());
    }

    private static BlockState getDisplayedBlockState(ItemStack stack) {
        return stack.getItem() instanceof BlockItem blockItem ? blockItem.getBlock().defaultBlockState() : null;
    }

    @Override
    public void submit(@NonNull BarCabinetBlockEntityRenderState renderState, @NonNull PoseStack poseStack,
                       @NonNull SubmitNodeCollector submitNodeCollector, @NonNull CameraRenderState cameraRenderState) {
        float scale = 0.9F;
        float angle = 180 - renderState.facing.get2DDataValue() * 90F;

        if (renderState.single && renderState.left != null) {
            poseStack.pushPose();
            poseStack.translate(0.5, 0, 0.5);
            poseStack.mulPose(Axis.YP.rotationDegrees(angle));
            poseStack.translate(0, 0.0625, 0);
            poseStack.scale(scale, scale, scale);
            poseStack.translate(-0.5, 0, -0.5);
            submitNodeCollector.submitBlock(poseStack, renderState.left, renderState.lightCoords,
                    OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
            return;
        }

        if (renderState.left != null) {
            poseStack.pushPose();
            poseStack.translate(0.5, 0, 0.5);
            poseStack.mulPose(Axis.YP.rotationDegrees(angle));
            poseStack.translate(renderState.facing.getAxis() == Direction.Axis.Z ? 0.25 : -0.25, 0.0625, 0);
            poseStack.scale(scale, scale, scale);
            poseStack.translate(-0.5, 0, -0.5);
            submitNodeCollector.submitBlock(poseStack, renderState.left, renderState.lightCoords,
                    OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
        }

        if (renderState.right != null) {
            poseStack.pushPose();
            poseStack.translate(0.5, 0, 0.5);
            poseStack.mulPose(Axis.YP.rotationDegrees(angle));
            poseStack.translate(renderState.facing.getAxis() == Direction.Axis.Z ? -0.25 : 0.25, 0.0625, 0);
            poseStack.scale(scale, scale, scale);
            poseStack.translate(-0.5, 0, -0.5);
            submitNodeCollector.submitBlock(poseStack, renderState.right, renderState.lightCoords,
                    OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
        }
    }
}
