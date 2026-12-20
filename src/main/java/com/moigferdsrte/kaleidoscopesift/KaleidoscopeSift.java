package com.moigferdsrte.kaleidoscopesift;

import com.moigferdsrte.kaleidoscopesift.block.feast.FeastFinale;
import com.moigferdsrte.kaleidoscopesift.init.*;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public final class KaleidoscopeSift implements ModInitializer {
    public static final String MOD_ID = "kaleidoscope_sift";

    @Override
    public void onInitialize() {
        KSAttachment.register();
        KSEffect.register();
        KSFluid.register();
        KSBlock.register();
        KSItem.register();
        KSRecipe.register();
        KSSound.register();
        KSCreativeTab.register();
        FeastFinale.register();
        KSSoupBase.registerSoupBases();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
