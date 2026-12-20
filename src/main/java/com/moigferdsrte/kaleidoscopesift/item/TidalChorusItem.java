package com.moigferdsrte.kaleidoscopesift.item;

import com.github.ysbbbbbb.kaleidoscopetavern.item.CocktailBlockItem;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class TidalChorusItem extends CocktailBlockItem {
    private static final float[] CHORD = {0.75F, 0.945F, 1.125F};

    public TidalChorusItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    protected void addDrinkEffect(ItemStack drink, Level level, LivingEntity entity) {
        super.addDrinkEffect(drink, level, entity);
        if (!level.isClientSide()) {
            for (float pitch : CHORD) {
                level.playSound(null, entity.blockPosition(), SoundEvents.NOTE_BLOCK_CHIME.value(), SoundSource.PLAYERS, 0.3F, pitch);
            }
        }
    }
}
