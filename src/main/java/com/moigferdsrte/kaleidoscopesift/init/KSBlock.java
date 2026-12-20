package com.moigferdsrte.kaleidoscopesift.init;

import com.github.ysbbbbbb.kaleidoscopecookery.block.drink.TeacupBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.block.kitchen.StoveBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.init.registry.TeacupRegistry;
import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.DrinkBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.mixology.CocktailBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModBlocks;
import com.moigferdsrte.kaleidoscopesift.block.SiftStoveBlock;
import com.moigferdsrte.kaleidoscopesift.block.feast.EightNoteFeastBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Function;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public final class KSBlock {
    static final TeacupRegistry.TeacupData WHISPER_TEA_DATA = TeacupRegistry.TeacupData.create(4)
            .addEffect(() -> new MobEffectInstance(KSEffect.TIDE_SENSE, 180 * 20));
    public static final TeacupBlock WHISPER_TEA = block("whisper_tea", BlockBehaviour.Properties.of(),
            properties -> new TeacupBlock(properties, WHISPER_TEA_DATA.getMaxCount(), WHISPER_TEA_DATA.getAnimateTick())
                    .setAABB(Block.box(1, 0, 1, 15, 5, 15)));
    public static final LiquidBlock BLUBBY_JUICE = block("blubby_juice", BlockBehaviour.Properties.ofFullCopy(Blocks.WATER),
            properties -> new LiquidBlock(KSFluid.BLUBBY_JUICE, properties));

    public static final DrinkBlock WHISPER_GREEN = bottle("whisper_green", 5, 15);
    public static final DrinkBlock CORAL_ROSE = coralRose();
    public static final DrinkBlock WATCHKEEPERS_BLUE = bottle("watchkeepers_blue", 4, 16);
    public static final CocktailBlock TIDAL_CHORUS = block("tidal_chorus", BlockBehaviour.Properties.of(), CocktailBlock::new);
    public static final CocktailBlock RIFT_SUNSET = block("rift_sunset", BlockBehaviour.Properties.of(), CocktailBlock::new);

    public static final SiftStoveBlock SIFT_STOVE = block("sift_stove",
            BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).sound(SoundType.DEEPSLATE_BRICKS)
                    .requiresCorrectToolForDrops().strength(1.5F, 6.0F).randomTicks()
                    .lightLevel(state -> state.getValue(StoveBlock.LIT) ? 13 : 0), SiftStoveBlock::new);
    public static final EightNoteFeastBlock EIGHT_NOTE_FEAST = block("eight_note_feast",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).sound(SoundType.WOOD)
                    .noOcclusion().strength(0.7F).pushReaction(PushReaction.POPPED), EightNoteFeastBlock::new);

    private KSBlock() {
    }

    public static void register() {
        ModBlocks.DRINK_BE.addValidBlock(WHISPER_GREEN);
        ModBlocks.DRINK_BE.addValidBlock(CORAL_ROSE);
        ModBlocks.DRINK_BE.addValidBlock(WATCHKEEPERS_BLUE);
    }

    private static <T extends Block> T block(String name, BlockBehaviour.Properties properties,
                                             Function<BlockBehaviour.Properties, T> factory) {
        var key = ResourceKey.create(Registries.BLOCK, id(name));
        return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties.setId(key)));
    }

    private static DrinkBlock bottle(String name, VoxelShape... shapes) {
        var key = id(name);
        return Registry.register(BuiltInRegistries.BLOCK, key, new DrinkBlock(key.toString(), shapes.length, shapes));
    }

    private static DrinkBlock bottle(String name, int width, int height) {
        double r = width / 2.0;
        return bottle(name,
                Block.box(8 - r, 0, 8 - r, 8 + r, height, 8 + r),
                Block.box(4 - r, 0, 8 - r, 12 + r, height, 8 + r),
                Shapes.or(Block.box(4 - r, 0, 12 - r, 12 + r, height, 12 + r),
                        Block.box(8 - r, 0, 4 - r, 8 + r, height, 4 + r)),
                Block.box(4 - r, 0, 4 - r, 12 + r, height, 12 + r));
    }

    private static DrinkBlock coralRose() {
        return bottle("coral_rose",
                Block.box(3, 0, 6, 13, 11, 10),
                Shapes.or(Block.box(1, 0, 8, 11, 11, 12),
                        Block.box(5, 0, 3, 15, 11, 7)),
                Shapes.or(Block.box(4, 0, 9, 14, 11, 13),
                        Block.box(6, 0, 3, 16, 11, 7),
                        Block.box(0, 0, 1, 4, 11, 11)),
                Shapes.or(Block.box(1, 0, 0.5, 11, 11, 4.5),
                        Block.box(11.5, 0, 1, 15.5, 11, 11),
                        Block.box(5, 0, 11.5, 15, 11, 15.5),
                        Block.box(0.5, 0, 5, 4.5, 11, 15)));
    }
}
