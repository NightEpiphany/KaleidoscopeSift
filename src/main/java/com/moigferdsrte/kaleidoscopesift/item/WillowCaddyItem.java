package com.moigferdsrte.kaleidoscopesift.item;

import com.moigferdsrte.kaleidoscopesift.init.KSBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import java.util.Map;

public final class WillowCaddyItem extends BlockItem {
    public WillowCaddyItem(Properties properties) {
        super(KSBlock.EIGHT_NOTE_FEAST, properties);
    }

    @Override
    public void registerBlocks(@NonNull Map<Block, Item> map, @NonNull Item item) {
        // Fabric calls this for every BlockItem. Only the full feast owns the block-to-item mapping.
    }
}
