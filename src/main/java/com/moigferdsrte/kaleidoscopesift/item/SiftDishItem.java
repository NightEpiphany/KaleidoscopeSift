package com.moigferdsrte.kaleidoscopesift.item;

import com.github.ysbbbbbb.kaleidoscopecookery.api.item.ICustomEatEffect;
import com.github.ysbbbbbb.kaleidoscopecookery.config.ConfigGetter;
import com.github.ysbbbbbb.kaleidoscopecookery.item.quality.QualityFoodComponents;
import com.github.ysbbbbbb.kaleidoscopecookery.item.quality.QualityUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public final class SiftDishItem extends BlockItem implements ICustomEatEffect {
    private final QualityFoodComponents qualityComponents;
    private final String maximKey;

    public SiftDishItem(Block block, Properties properties, FoodProperties food, Consumable consumable) {
        super(block, properties.stacksTo(16).usingConvertsTo(Items.BOWL).food(food, consumable));
        qualityComponents = new QualityFoodComponents(food, consumable);
        maximKey = BuiltInRegistries.BLOCK.getKey(block).toLanguageKey("tooltip", "maxim");
    }

    @Override
    public @NonNull InteractionResult place(@NonNull BlockPlaceContext context) {
        var result = super.place(context);
        if (result instanceof InteractionResult.Success success) {
            // The bowl stays with the placed dish until the player clears the plate.
            if (context.getPlayer() instanceof ServerPlayer player) {
                player.awardStat(Stats.ITEM_USED.get(this));
            }
            return success.withoutItem();
        }
        return result;
    }

    @Override
    public @Nullable FoodProperties modifyFoodProperties(ItemStack stack) {
        return qualityComponents.food(stack);
    }

    @Override
    public @Nullable Consumable modifyConsumables(ItemStack stack) {
        return qualityComponents.consumable(stack);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void appendHoverText(@NonNull ItemStack stack, @NonNull TooltipContext context,
                                @NonNull TooltipDisplay display, @NonNull Consumer<Component> consumer,
                                @NonNull TooltipFlag flag) {
        consumer.accept(Component.translatable(maximKey).withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
        if (QualityUtils.hasQuality(stack)) {
            consumer.accept(QualityUtils.getQuality(stack).getTooltip());
        }
        if (ConfigGetter.Client.getShowFoodEffectTooltips()) {
            var effects = QualityUtils.getStatusEffects(modifyConsumables(stack));
            if (!effects.isEmpty()) {
                consumer.accept(CommonComponents.space());
                PotionContents.addPotionTooltip(effects, consumer, 1.0F, context.tickRate());
            }
        }
    }
}
