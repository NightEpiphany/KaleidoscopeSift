package com.moigferdsrte.kaleidoscopesift.init;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public final class KSSound {
    private static final SoundEvent[] BITES = new SoundEvent[8];
    public static final Holder<SoundEvent> GLASS = sound("glass");
    public static final Holder<SoundEvent> ECHO = sound("echo");

    private KSSound() {
    }

    public static SoundEvent bite(int index) {
        return BITES[index];
    }

    public static void register() {
        for (int i = 0; i < BITES.length; i++) {
            BITES[i] = sound("bite_" + (i + 1)).value();
        }
    }

    private static Holder<SoundEvent> sound(String name) {
        var key = id("block.eight_note_feast." + name);
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, key, SoundEvent.createVariableRangeEvent(key));
    }
}
