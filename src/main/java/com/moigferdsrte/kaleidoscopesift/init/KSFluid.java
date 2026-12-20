package com.moigferdsrte.kaleidoscopesift.init;

import com.github.ysbbbbbb.kaleidoscopetavern.fluid.JuiceFluid;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public final class KSFluid {
    // The block and bucket are registered after both fluid variants.
    public static final FlowingFluid BLUBBY_JUICE = new JuiceFluid.Still(
            () -> KSFluid.FLOWING_BLUBBY_JUICE, () -> KSFluid.BLUBBY_JUICE,
            () -> KSItem.BLUBBY_JUICE_BUCKET, () -> KSBlock.BLUBBY_JUICE);
    public static final FlowingFluid FLOWING_BLUBBY_JUICE = new JuiceFluid.Flowing(
            () -> KSFluid.FLOWING_BLUBBY_JUICE, () -> KSFluid.BLUBBY_JUICE,
            () -> KSItem.BLUBBY_JUICE_BUCKET, () -> KSBlock.BLUBBY_JUICE);

    private KSFluid() {
    }

    public static void register() {
        Registry.register(BuiltInRegistries.FLUID, id("blubby_juice"), BLUBBY_JUICE);
        Registry.register(BuiltInRegistries.FLUID, id("flowing_blubby_juice"), FLOWING_BLUBBY_JUICE);
    }
}
