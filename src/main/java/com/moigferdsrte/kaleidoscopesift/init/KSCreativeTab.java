package com.moigferdsrte.kaleidoscopesift.init;

import com.github.ysbbbbbb.kaleidoscopetavern.item.BottleBlockItem;
import com.github.ysbbbbbb.kaleidoscopetavern.item.DrinkBlockItem;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.MOD_ID;
import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public final class KSCreativeTab {

    public static void register() {
        List<Item> menu = BuiltInRegistries.ITEM.stream()
                .filter(item -> MOD_ID.equals(BuiltInRegistries.ITEM.getKey(item).getNamespace()))
                .toList();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id("menu"), FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.kaleidoscope_sift"))
                .icon(() -> new ItemStack(KSItem.DRIED_BLUBBY_BERRIES))
                .displayItems((parameters, output) -> {
                    for (Item item : menu) {
                        output.accept(item instanceof DrinkBlockItem
                                ? BottleBlockItem.getMaxLevelDrink(item) : item.getDefaultInstance());
                    }
                }).build());
    }
}
