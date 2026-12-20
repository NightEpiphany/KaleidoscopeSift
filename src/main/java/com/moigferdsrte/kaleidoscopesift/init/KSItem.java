package com.moigferdsrte.kaleidoscopesift.init;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModEffects;
import com.github.ysbbbbbb.kaleidoscopecookery.init.registry.FoodBiteRegistry;
import com.github.ysbbbbbb.kaleidoscopecookery.item.BowlFoodOnlyItem;
import com.github.ysbbbbbb.kaleidoscopecookery.item.FoodWithEffectsItem;
import com.github.ysbbbbbb.kaleidoscopecookery.item.TeacupItem;
import com.github.ysbbbbbb.kaleidoscopetavern.block.dispenser.BottleBlockDispenseBehavior;
import com.github.ysbbbbbb.kaleidoscopetavern.item.CocktailBlockItem;
import com.moigferdsrte.kaleidoscopesift.item.SiftBottleItem;
import com.moigferdsrte.kaleidoscopesift.item.SiftDishItem;
import com.moigferdsrte.kaleidoscopesift.item.TidalChorusItem;
import com.moigferdsrte.kaleidoscopesift.item.WillowCaddyItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;
import static com.moigferdsrte.kaleidoscopesift.init.KSFood.effect;
import static com.moigferdsrte.kaleidoscopesift.init.KSFood.food;

public final class KSItem {
    public static final Item CHARD_LEAF = ingredient("chard_leaf");
    public static final Item CHARD_LEAF_SLICE = ingredient("chard_leaf_slice");
    public static final Item DRIED_WHISPERBLOOM = ingredient("dried_whisperbloom");
    public static final Item WHISPER_FLORET = ingredient("whisper_floret");
    public static final Item SAUCER_PETAL = ingredient("saucer_petal");
    public static final Item SCULK_STAMEN = ingredient("sculk_stamen");
    public static final Item DRIED_BLUBBY_BERRIES = snack("dried_blubby_berries", 3, 0.25F);
    public static final Item RAW_CHARD_ROLL = ingredient("raw_chard_roll");
    public static final Item WHISPER_TEA_BAG = ingredient("whisper_tea_bag");

    public static final Item STEAMED_CHARD_ROLL = snack("steamed_chard_roll", 6, 0.55F, effect(ModEffects.VIGOR, 45));
    public static final Item STEAMED_CHARD_ROLL_PLATE = plate(KSBlock.STEAMED_CHARD_ROLL_PLATE);
    public static final Item CLEARING_SALAD = bowl("clearing_salad", 6, 0.55F, effect(ModEffects.VIGOR, 60));
    public static final Item CHARD_SIFTER_STIR_FRY = bowl("chard_sifter_stir_fry", 9, 0.61F, effect(ModEffects.VIGOR, 90));
    public static final Item CHARD_SIFTER_RICE_BOWL = bowl("chard_sifter_rice_bowl", 14, 0.64F, effect(ModEffects.SATIATED_SHIELD, 180));
    public static final Item WHISPER_DROPS = snack("whisper_drops", 2, 0.20F, effect(KSEffect.TIDE_SENSE, 45));

    public static final Item BERRY_SIFTER_BITES = snack("berry_sifter_bites", 9, 0.65F);
    public static final Item CORAL_SKEWER = snack("coral_skewer", 6, 0.55F, effect(ModEffects.VIGOR, 45));
    public static final Item SWEET_AND_SOUR_SLABBER = bowl("sweet_and_sour_slabber", 9, 0.61F, effect(ModEffects.VIGOR, 90));
    public static final Item BLUBBY_RICE_BOWL = bowl("blubby_rice_bowl", 14, 0.64F, effect(ModEffects.SATIATED_SHIELD, 180));
    public static final Item ECHO_CRISP_SLABBER = bowl("echo_crisp_slabber", 12, 0.70F, effect(KSEffect.HEARTH_ECHO, 180));
    public static final Item RIFT_SNOW_STEAK = dish(KSBlock.RIFT_SNOW_STEAK, KSFood.RIFT_SNOW_STEAK);
    public static final Item CHARD_WRAPPED_SLABBER = dish(KSBlock.CHARD_WRAPPED_SLABBER, KSFood.CHARD_WRAPPED_SLABBER);
    public static final Item SAUCER_BERRY_PANCAKES = dish(KSBlock.SAUCER_BERRY_PANCAKES, KSFood.SAUCER_BERRY_PANCAKES);
    public static final Item CORAL_SHORTCAKE = snack("coral_shortcake", 4, 0.45F);
    public static final Item CORAL_SHORTCAKE_PLATE = plate(KSBlock.CORAL_SHORTCAKE_PLATE);

    public static final Item SNOWCAP_NUZZLE_POT = bowl("snowcap_nuzzle_pot", 9, 0.61F, effect(ModEffects.WARMTH, 120));
    public static final Item NIGHT_WATCH_NOODLES = bowl("night_watch_noodles", 10, 0.60F, effect(ModEffects.VIGOR, 90));
    public static final Item CAMP_CHOWDER = bowl("camp_chowder", 5, 0.50F, effect(ModEffects.WARMTH, 60));
    public static final Item LAMPLIT_NUZZLE_SKEWER = snack("lamplit_nuzzle_skewer", 7, 0.55F, effect(ModEffects.WARMTH, 60));
    public static final Item SAUCER_MILK_PUDDING = bowl("saucer_milk_pudding", 5, 0.45F, effect(KSEffect.TIDE_SENSE, 90));
    public static final Item LANTERN_CUSTARD = bowl("lantern_custard", 6, 0.50F, effect(MobEffects.NIGHT_VISION, 120));
    public static final Item WHISPER_TEA = blockItem(KSBlock.WHISPER_TEA,
            (block, properties) -> new TeacupItem(block, KSBlock.WHISPER_TEA_DATA.getEffects(), properties));

    public static final Item BLUBBY_JUICE_BUCKET = item("blubby_juice_bucket", properties ->
            new BucketItem(KSFluid.BLUBBY_JUICE, properties.stacksTo(1).craftRemainder(Items.BUCKET)));
    public static final Item WHISPER_GREEN = blockItem(KSBlock.WHISPER_GREEN, SiftBottleItem::new);
    public static final Item CORAL_ROSE = blockItem(KSBlock.CORAL_ROSE, SiftBottleItem::new);
    public static final Item WATCHKEEPERS_BLUE = blockItem(KSBlock.WATCHKEEPERS_BLUE, SiftBottleItem::new);
    public static final Item TIDAL_CHORUS = blockItem(KSBlock.TIDAL_CHORUS, TidalChorusItem::new);
    public static final Item RIFT_SUNSET = blockItem(KSBlock.RIFT_SUNSET, CocktailBlockItem::new);

    public static final Item WILLOW_CADDY = item("willow_caddy", properties -> new WillowCaddyItem(properties
            .component(DataComponents.LORE, lore(
                    Component.translatable("tooltip.kaleidoscope_sift.willow_caddy.place").withStyle(ChatFormatting.GRAY),
                    Component.translatable("tooltip.kaleidoscope_sift.willow_caddy.craft").withStyle(ChatFormatting.GRAY)))));
    public static final Item EIGHT_NOTE_FEAST = blockItem(KSBlock.EIGHT_NOTE_FEAST, BlockItem::new, new Item.Properties()
            .stacksTo(1).component(DataComponents.LORE, lore(
                    Component.translatable("tooltip.kaleidoscope_sift.eight_note_feast.maxim").withStyle(ChatFormatting.AQUA),
                    Component.translatable("tooltip.kaleidoscope_sift.eight_note_feast.portions").withStyle(ChatFormatting.GRAY),
                    Component.translatable("tooltip.kaleidoscope_sift.eight_note_feast.inspect").withStyle(ChatFormatting.GRAY))));

    public static final Item SIFT_STOVE = blockItem(KSBlock.SIFT_STOVE, BlockItem::new, new Item.Properties()
            .component(DataComponents.LORE, lore(
                    Component.translatable("tooltip.kaleidoscope_sift.sift_stove.mark").withStyle(ChatFormatting.GRAY))));

    private KSItem() {
    }

    public static void register() {
        DispenserBlock.registerBehavior(WHISPER_GREEN, new BottleBlockDispenseBehavior());
        DispenserBlock.registerBehavior(CORAL_ROSE, new BottleBlockDispenseBehavior());
        DispenserBlock.registerBehavior(WATCHKEEPERS_BLUE, new BottleBlockDispenseBehavior());
    }

    private static Item item(String name, Function<Item.Properties, Item> factory) {
        var key = ResourceKey.create(Registries.ITEM, id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
    }

    private static BlockItem blockItem(Block block, BiFunction<Block, Item.Properties, BlockItem> factory) {
        return blockItem(block, factory, new Item.Properties());
    }

    private static BlockItem blockItem(Block block, BiFunction<Block, Item.Properties, BlockItem> factory,
                                       Item.Properties properties) {
        var key = ResourceKey.create(Registries.ITEM, block.builtInRegistryHolder().key().identifier());
        var item = factory.apply(block, properties.setId(key).useBlockDescriptionPrefix());
        item.registerBlocks(Item.BY_BLOCK, item);
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    private static ItemLore lore(Component... lines) {
        return new ItemLore(List.of(lines));
    }

    private static BlockItem plate(Block block) {
        var key = block.builtInRegistryHolder().key().identifier().toLanguageKey("tooltip", "maxim");
        return blockItem(block, BlockItem::new, new Item.Properties().component(DataComponents.LORE, lore(
                Component.translatable(key).withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC))));
    }

    private static BlockItem dish(Block block, FoodBiteRegistry.FoodData data) {
        return blockItem(block, (dish, properties) ->
                new SiftDishItem(dish, properties, data.itemFood(), data.itemConsumable()));
    }

    private static Item ingredient(String name) {
        return item(name, Item::new);
    }

    private static Item snack(String name, int nutrition, float saturation) {
        return snack(name, nutrition, saturation, Consumables.defaultFood().build());
    }

    private static Item snack(String name, int nutrition, float saturation, Consumable consumable) {
        return item(name, properties -> new FoodWithEffectsItem(properties, food(nutrition, saturation), consumable));
    }

    private static Item bowl(String name, int nutrition, float saturation, Consumable consumable) {
        return item(name, properties -> new BowlFoodOnlyItem(properties.stacksTo(16), food(nutrition, saturation), consumable));
    }
}
