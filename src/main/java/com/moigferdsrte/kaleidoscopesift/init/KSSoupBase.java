package com.moigferdsrte.kaleidoscopesift.init;

import com.github.ysbbbbbb.kaleidoscopecookery.crafting.soupbase.SoupBaseManager;
import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import net.minecraft.resources.Identifier;

public final class KSSoupBase {
    public static final Identifier BLUBBY_JUICE_BUCKET = Identifier.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "blubby_juice_bucket");

    public static void registerSoupBases() {
        SoupBaseManager.registerFluidSoupBase(BLUBBY_JUICE_BUCKET, KSItem.BLUBBY_JUICE_BUCKET, 0xe65f7b);
    }
}
