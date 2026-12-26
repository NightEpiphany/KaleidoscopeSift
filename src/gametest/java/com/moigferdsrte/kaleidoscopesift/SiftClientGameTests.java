package com.moigferdsrte.kaleidoscopesift;

import com.github.ysbbbbbb.kaleidoscopetavern.crafting.recipe.PressingTubRecipe;
import com.github.ysbbbbbb.kaleidoscopetavern.datamap.resources.DrinkEffectDataReloadListener;
import com.moigferdsrte.kaleidoscopesift.init.KSFluid;
import com.moigferdsrte.kaleidoscopesift.init.KSItem;
import com.moigferdsrte.kaleidoscopesift.recipe.FeastRecipe;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;

import static com.moigferdsrte.kaleidoscopesift.KaleidoscopeSift.id;

public class SiftClientGameTests implements FabricClientGameTest {
    @Override
    public void runTest(ClientGameTestContext context) {
        context.runOnClient(client -> {
            var models = client.getModelManager().getFluidStateModelSet();
            var source = models.get(KSFluid.BLUBBY_JUICE.getSource());
            var flow = models.get(KSFluid.BLUBBY_JUICE.getFlowing(4));
            if (!id("block/blubby_juice_still").equals(source.stillMaterial().sprite().contents().name())
                    || !id("block/blubby_juice_flow").equals(flow.flowingMaterial().sprite().contents().name())) {
                throw new AssertionError("Blubby juice did not load its still and flowing textures");
            }
        });

        try (var world = context.worldBuilder().create()) {
            var connection = world.getConnection();
            connection.waitForClientboundPackets();
            context.runOnClient(client -> {
                var recipes = connection.getClientLevel().recipeAccess().getSynchronizedRecipes();
                var feast = recipes.get(ResourceKey.create(Registries.RECIPE, id("eight_note_feast")));
                if (feast == null || !(feast.value() instanceof FeastRecipe)) {
                    throw new AssertionError("Missing Eight-Note Feast recipe on the client");
                }
                var juice = recipes.get(ResourceKey.create(Registries.RECIPE, id("pressing_tub/blubby_juice_bucket")));
                if (juice == null || !(juice.value() instanceof PressingTubRecipe pressing)
                        || !pressing.getResult().is(KSItem.BLUBBY_JUICE_BUCKET)) {
                    throw new AssertionError("Missing Blubby juice bucket in the pressing tub");
                }
                if (DrinkEffectDataReloadListener.getClientEffect(KSItem.CORAL_ROSE) == null) {
                    throw new AssertionError("Missing Coral Rosé effects on the client");
                }
            });
        }
    }
}
