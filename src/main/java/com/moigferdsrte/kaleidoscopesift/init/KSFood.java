package com.moigferdsrte.kaleidoscopesift.init;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModEffects;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModFoods;
import com.github.ysbbbbbb.kaleidoscopecookery.init.registry.FoodBiteRegistry.FoodData;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.block.Block;

public final class KSFood {
    private static final Consumable RIFT_SNOW_STEAK_EFFECTS = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.TUNDRA_STRIDER, 45 * 20), 1.0F))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 100 * 20), 1.0F))
            .build();
    static final FoodData RIFT_SNOW_STEAK = FoodData.create(3,
            ModFoods.FROST_LAMB_CHOP_BLOCK, ModFoods.FROST_LAMB_CHOP_ITEM,
            RIFT_SNOW_STEAK_EFFECTS, RIFT_SNOW_STEAK_EFFECTS)
            .setAABB(Block.box(1, 0, 1, 15, 6, 15));
    static final FoodData CHARD_WRAPPED_SLABBER = FoodData.createOneByTwo(3,
            ModFoods.COLD_ROASTED_MEAT_BLOCK, ModFoods.COLD_ROASTED_MEAT_ITEM,
            effect(ModEffects.VIGOR, 45), effect(ModEffects.VIGOR, 135))
            .setAABB(Block.box(0, 0, 0, 16, 6, 16));
    static final FoodData SAUCER_BERRY_PANCAKES = FoodData.create(3,
            food(3, 0.55F), food(12, 0.55F),
            effect(KSEffect.TIDE_SENSE, 30), effect(KSEffect.TIDE_SENSE, 90))
            .setAABB(Block.box(1, 0, 1, 15, 10, 15));

    private KSFood() {
    }

    static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).alwaysEdible().build();
    }

    static Consumable effect(Holder<MobEffect> effect, int seconds) {
        var instance = new MobEffectInstance(effect, seconds * 20);
        return Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(instance, 1.0F)).build();
    }
}
