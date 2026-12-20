package com.moigferdsrte.kaleidoscopesift.init;

import com.moigferdsrte.kaleidoscopesift.effect.HearthEcho;
import com.moigferdsrte.kaleidoscopesift.effect.TideSense;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public final class KSEffect {
    public static final Holder<MobEffect> TIDE_SENSE = Registry.registerForHolder(
            BuiltInRegistries.MOB_EFFECT, id("tide_sense"), new TideSense());
    public static final Holder<MobEffect> HEARTH_ECHO = Registry.registerForHolder(
            BuiltInRegistries.MOB_EFFECT, id("hearth_echo"), new HearthEcho());

    private KSEffect() {
    }

    public static void register() {

    }
}
