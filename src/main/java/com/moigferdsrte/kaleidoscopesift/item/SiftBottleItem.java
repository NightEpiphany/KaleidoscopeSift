package com.moigferdsrte.kaleidoscopesift.item;

import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.DrinkBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModDispenseBehaviors;
import com.github.ysbbbbbb.kaleidoscopetavern.item.DrinkBlockItem;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import org.jspecify.annotations.NonNull;

public class SiftBottleItem extends DrinkBlockItem {
    public SiftBottleItem(Block block, Properties properties) {
        super(block, properties.dispensed(ModDispenseBehaviors.BOTTLE));
    }

    @Override
    public @NonNull InteractionResult placeForDispenser(BlockPlaceContext context, DispenserBlockEntity dispenser) {
        var level = context.getLevel();
        var pos = context.getClickedPos();
        var state = level.getBlockState(pos);
        if (!state.is(getBlock())) {
            return place(context);
        }

        var stack = context.getItemInHand();
        if (((DrinkBlock) getBlock()).tryIncreaseCount(level, pos, state, stack)) {
            stack.shrink(1);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }
}
