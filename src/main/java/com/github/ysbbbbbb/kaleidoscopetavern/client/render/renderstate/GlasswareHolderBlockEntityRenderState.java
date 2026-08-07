package com.github.ysbbbbbb.kaleidoscopetavern.client.render.renderstate;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Collections;
import java.util.List;

@Environment(EnvType.CLIENT)
public class GlasswareHolderBlockEntityRenderState extends BlockEntityRenderState {
    public static class Entry {
        public final BlockState blockState;
        public final int slot;

        public Entry(BlockState blockState, int slot) {
            this.blockState = blockState;
            this.slot = slot;
        }
    }

    public List<Entry> entries = Collections.emptyList();
}
