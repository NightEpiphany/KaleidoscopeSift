package com.moigferdsrte.kaleidoscopesift.init;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.GlobalPos;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public final class KSAttachment {
    public static final AttachmentType<GlobalPos> HEARTH = AttachmentRegistry.create(id("hearth"),
            builder -> builder.persistent(GlobalPos.CODEC).copyOnDeath());
    public static final AttachmentType<Long> NEXT_HEARTH_PING = AttachmentRegistry.create(id("next_hearth_ping"));
    public static final AttachmentType<Integer> TIDE_WINDOW = AttachmentRegistry.create(id("tide_window"));

    private KSAttachment() {
    }

    public static void register() {
        // Initialize the attachment types before player data is loaded.
    }
}
