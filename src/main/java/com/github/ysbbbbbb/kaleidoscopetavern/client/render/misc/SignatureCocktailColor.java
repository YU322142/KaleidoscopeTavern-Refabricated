package com.github.ysbbbbbb.kaleidoscopetavern.client.render.misc;

import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.mixology.SignatureCocktailBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public final class SignatureCocktailColor {
    private static final int OPAQUE_MASK = 0xFE000000;

    private SignatureCocktailColor() {
    }

    private static int opaque(int color) {
        return OPAQUE_MASK | (color & 0xFFFFFF);
    }

    public static class Block implements BlockColor {
        @Override
        public int getColor(BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int tintIndex) {
            if (level != null && pos != null && level.getBlockEntity(pos) instanceof SignatureCocktailBlockEntity blockEntity) {
                return opaque(blockEntity.getColor());
            }
            return opaque(0xFFFFFF);
        }
    }
}
