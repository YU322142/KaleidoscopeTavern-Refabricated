package com.github.ysbbbbbb.kaleidoscopetavern.client.render.entity;

import com.github.ysbbbbbb.kaleidoscopetavern.client.render.renderstate.ThrownMolotovEntityRenderState;
import com.github.ysbbbbbb.kaleidoscopetavern.entity.ThrownMolotovEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModBlocks;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

@Environment(EnvType.CLIENT)
public class ThrownMolotovRenderer extends EntityRenderer<ThrownMolotovEntity, ThrownMolotovEntityRenderState> {
    private final ItemModelResolver itemModelResolver;

    public ThrownMolotovRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public @NonNull ThrownMolotovEntityRenderState createRenderState() {
        return new ThrownMolotovEntityRenderState();
    }

    @Override
    public void extractRenderState(@NonNull ThrownMolotovEntity entity, @NonNull ThrownMolotovEntityRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        ItemStack stack = new ItemStack(ModBlocks.MOLOTOV);
        this.itemModelResolver.updateForTopItem(state.item, stack, ItemDisplayContext.GROUND, entity.level(), null, entity.getId());
    }

    @Override
    public void submit(@NonNull ThrownMolotovEntityRenderState state, @NonNull PoseStack poseStack,
                       @NonNull SubmitNodeCollector submitNodeCollector, @NonNull CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(state.ageInTicks * 20f));
        poseStack.scale(0.75f, 0.75f, 0.75f);
        state.item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();
    }
}
