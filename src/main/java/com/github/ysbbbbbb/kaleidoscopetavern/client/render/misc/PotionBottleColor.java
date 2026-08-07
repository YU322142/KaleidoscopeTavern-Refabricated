package com.github.ysbbbbbb.kaleidoscopetavern.client.render.misc;

import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.brew.PotionBottleBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class PotionBottleColor implements BlockColor {
    private static final int OPAQUE_MASK = 0xFE000000;

    @Override
    public int getColor(BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int tintIndex) {
        if (level != null && pos != null && level.getBlockEntity(pos) instanceof PotionBottleBlockEntity blockEntity) {
            ItemStack stack = blockEntity.getPotionStack();
            PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
            if (contents != null) {
                return OPAQUE_MASK | (contents.getColor() & 0xFFFFFF);
            }
        }
        return OPAQUE_MASK | 0x385DC6;
    }
}
