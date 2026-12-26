package com.moigferdsrte.kaleidoscopesift.init;

import com.github.ysbbbbbb.kaleidoscopetavern.fluid.JuiceFluid;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public final class KSFluid {
    private static final Identifier BLUBBY_JUICE_ID = id("blubby_juice");
    public static final FlowingFluid BLUBBY_JUICE = new JuiceFluid(
            Fluid.Properties.of().drag(0.7F)
                    .bucketItem(ResourceKey.create(Registries.ITEM, id("blubby_juice_bucket")))
                    .dripParticle(ParticleTypes.BUBBLE)
                    .soundEvent(SoundEvents.BUCKET_FILL),
            ResourceKey.create(Registries.BLOCK, BLUBBY_JUICE_ID));

    private KSFluid() {
    }

    public static void register() {
        Registry.register(BuiltInRegistries.FLUID, BLUBBY_JUICE_ID, BLUBBY_JUICE);
        // Before 26.4, flowing juice had its own registry entry.
        BuiltInRegistries.FLUID.addAlias(id("flowing_blubby_juice"), BLUBBY_JUICE_ID);
    }
}
