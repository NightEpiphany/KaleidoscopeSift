package com.moigferdsrte.kaleidoscopesift.compat.jei.category;

import com.moigferdsrte.kaleidoscopesift.recipe.FeastRecipe;
import mezz.jei.api.recipe.category.extensions.vanilla.crafting.ICraftingCategoryExtension;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import org.jspecify.annotations.NonNull;

import java.util.List;

public final class FeastRecipeExtension implements ICraftingCategoryExtension<FeastRecipe> {
    @Override
    public int getWidth(@NonNull RecipeHolder<FeastRecipe> recipe) {
        return recipe.value().getWidth();
    }

    @Override
    public int getHeight(@NonNull RecipeHolder<FeastRecipe> recipe) {
        return recipe.value().getHeight();
    }

    @Override
    public @NonNull List<SlotDisplay> getIngredients(@NonNull RecipeHolder<FeastRecipe> recipe) {
        return recipe.value().getIngredients().stream().map(Ingredient::optionalIngredientToDisplay).toList();
    }
}
