package com.moigferdsrte.kaleidoscopesift.init;

import com.moigferdsrte.kaleidoscopesift.recipe.FeastRecipe;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public final class KSRecipe {

    public static void register() {
        Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, id("eight_note_feast"), FeastRecipe.SERIALIZER);
        RecipeSynchronization.synchronizeRecipeSerializer(FeastRecipe.SERIALIZER);
    }
}
