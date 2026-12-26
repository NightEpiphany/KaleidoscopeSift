package com.moigferdsrte.kaleidoscopesift;

import com.github.ysbbbbbb.kaleidoscopetavern.init.tag.TagMod;
import com.moigferdsrte.kaleidoscopesift.init.KSBlock;
import com.moigferdsrte.kaleidoscopesift.init.KSFluid;
import com.moigferdsrte.kaleidoscopesift.init.KSItem;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;

import java.util.List;

public class TavernGameTests {
    @GameTest
    public void blubbyJuiceFlowsAndRefillsBucket(GameTestHelper helper) {
        var oldId = KaleidoscopeSift.id("flowing_blubby_juice");
        helper.assertTrue(BuiltInRegistries.FLUID.getValue(oldId) == KSFluid.BLUBBY_JUICE, "Lost legacy fluid ID");
        var pos = new BlockPos(3, 3, 3);
        var level = helper.getLevel();
        var bucket = (BucketItem) KSItem.BLUBBY_JUICE_BUCKET;
        helper.assertTrue(bucket.emptyContents(null, level, helper.absolutePos(pos), null), "Could not pour juice");
        var source = helper.getBlockState(pos);
        helper.assertTrue(source.getFluidState().isSourceOfType(TagMod.JUICE), "Missing juice source or tag");
        helper.succeedWhen(() -> {
            var flow = helper.getBlockState(pos.below()).getFluidState();
            helper.assertTrue(flow.is(KSFluid.BLUBBY_JUICE) && !flow.isSource(), "Expected flowing juice");
            var filled = KSBlock.BLUBBY_JUICE.pickupBlock(null, level, helper.absolutePos(pos), source);
            helper.assertTrue(filled.is(KSItem.BLUBBY_JUICE_BUCKET), "Wrong bucket after pickup");
        });
    }

    @GameTest
    public void dispenserPlacesAndStacksWineBottles(GameTestHelper helper) {
        int x = 1;
        for (var bottle : List.of(KSBlock.WHISPER_GREEN, KSBlock.CORAL_ROSE, KSBlock.WATCHKEEPERS_BLUE)) {
            var pos = new BlockPos(x++, 2, 2);
            helper.setBlock(pos.south().below(), Blocks.STONE);
            helper.setBlock(pos, Blocks.DISPENSER.defaultBlockState().setValue(DispenserBlock.FACING, Direction.SOUTH));
            var dispenser = helper.getBlockEntity(pos, DispenserBlockEntity.class);
            dispenser.setItem(0, new ItemStack(bottle, 2));
            helper.tickBlock(pos);
            helper.assertBlockPresent(bottle, pos.south());
            helper.assertContainerContainsSingle(pos, bottle.asItem());
            helper.tickBlock(pos);
            helper.assertBlockProperty(pos.south(), bottle.getCountProperty(), 2);
            helper.assertContainerEmpty(pos);
        }
        helper.succeed();
    }
}
