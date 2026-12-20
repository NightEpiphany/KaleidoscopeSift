package com.moigferdsrte.kaleidoscopesift;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.level.ServerPlayer;

public final class SiftProgress {

    public static void grant(ServerPlayer player, String path) {
        AdvancementHolder advancement = player.level().getServer().getAdvancements().get(KaleidoscopeSift.id(path));
        if (advancement != null) {
            player.getAdvancements().award(advancement, "trigger");
        }
    }
}
