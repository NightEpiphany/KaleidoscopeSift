package com.moigferdsrte.kaleidoscopesift.recipe;

import com.moigferdsrte.kaleidoscopesift.init.KSItem;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import org.jspecify.annotations.NonNull;

public class FeastRecipe extends ShapedRecipe {
    public static final RecipeSerializer<ShapedRecipe> SERIALIZER = new RecipeSerializer<>(
            ShapedRecipePattern.MAP_CODEC.xmap(FeastRecipe::new, FeastRecipe::patternOf),
            ShapedRecipePattern.STREAM_CODEC.map(FeastRecipe::new, FeastRecipe::patternOf));

    private final ShapedRecipePattern pattern;

    private FeastRecipe(ShapedRecipePattern pattern) {
        super(new CommonInfo(true), new CraftingBookInfo(CraftingBookCategory.MISC, ""), pattern,
                new ItemStackTemplate(KSItem.EIGHT_NOTE_FEAST));
        this.pattern = pattern;
    }

    private static ShapedRecipePattern patternOf(ShapedRecipe recipe) {
        return ((FeastRecipe) recipe).pattern;
    }

    @Override
    public @NonNull RecipeSerializer<ShapedRecipe> getSerializer() {
        return SERIALIZER;
    }

    @Override
    public @NonNull NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        for (int i = 0; i < input.size(); i++) {
            ItemStack dish = input.getItem(i);
            if (dish.is(KSItem.SWEET_AND_SOUR_SLABBER) || dish.is(KSItem.SNOWCAP_NUZZLE_POT)) {
                remaining.set(i, new ItemStack(Items.BOWL));
            }
        }
        return remaining;
    }
}
