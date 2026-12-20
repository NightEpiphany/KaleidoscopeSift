package com.moigferdsrte.kaleidoscopesift;

import com.moigferdsrte.kaleidoscopesift.init.KSFluid;
import com.moigferdsrte.kaleidoscopesift.init.KSItem;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.network.chat.Component;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

@Environment(EnvType.CLIENT)
public final class KaleidoscopeSiftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FluidRenderingRegistry.register(KSFluid.BLUBBY_JUICE, KSFluid.FLOWING_BLUBBY_JUICE,
                new FluidModel.Unbaked(new Material(id("block/blubby_juice_still")),
                        new Material(id("block/blubby_juice_flow")), null, null));

        ItemTooltipCallback.EVENT.register((stack, context, flag, tooltip) -> {
            if (stack.is(KSItem.CORAL_ROSE)) {
                tooltip.add(Component.translatable("tooltip.kaleidoscope_sift.coral_rose.maxim").withStyle(ChatFormatting.GRAY));
            } else if (stack.is(KSItem.WATCHKEEPERS_BLUE)) {
                tooltip.add(Component.translatable("tooltip.kaleidoscope_sift.watchkeepers_blue.maxim").withStyle(ChatFormatting.GRAY));
            } else if (stack.is(KSItem.BLUBBY_JUICE_BUCKET)) {
                tooltip.add(Component.translatable("tooltip.kaleidoscope_sift.blubby_juice_bucket").withStyle(ChatFormatting.GRAY));
            }
        });
    }
}
