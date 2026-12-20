package com.moigferdsrte.kaleidoscopesift.compat.jei;

import com.moigferdsrte.kaleidoscopesift.compat.jei.category.FeastRecipeExtension;
import com.moigferdsrte.kaleidoscopesift.recipe.FeastRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IVanillaCategoryExtensionRegistration;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

@JeiPlugin
public final class ModJeiPlugin implements IModPlugin {
    private static final Identifier UID = id("jei");

    @Override
    public @NonNull Identifier getPluginUid() {
        return UID;
    }

    @Override
    public void registerVanillaCategoryExtensions(@NonNull IVanillaCategoryExtensionRegistration registration) {
        // JEI already indexes synced crafting recipes. Extend the layout without adding a second recipe.
        registration.getCraftingCategory().addExtension(FeastRecipe.class, new FeastRecipeExtension());
    }
}
