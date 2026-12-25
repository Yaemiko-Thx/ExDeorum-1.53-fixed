package thedarkcolour.exdeorum.compat.kubejs;

import dev.latvian.mods.kubejs.bindings.event.ServerEvents;
import dev.latvian.mods.kubejs.recipe.RecipesEventJS;
import dev.latvian.mods.kubejs.recipe.ReplacementMatch;
import dev.latvian.mods.kubejs.recipe.filter.RecipeFilter;
import dev.latvian.mods.kubejs.recipe.filter.RecipeFilterParseEvent;
import dev.latvian.mods.kubejs.script.ScriptType;
import dev.latvian.mods.rhino.util.HideFromJS;
import java.util.function.Consumer;
import net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.RegistryObject;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.crucible.FinishedCrucibleHeatRecipe;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

class ExDeorumKubeJsBindings {
    public void setCrucibleHeatValue(Block block, int value) {
        this.setCrucibleHeatValueForBlock(block, value);
    }

    public void setCrucibleHeatValueForState(String stateString, int value) {
        onRecipesEvent(event -> {
            BlockState state = RecipeUtil.parseBlockState(stateString);
            Builder properties = Builder.m_67693_();

            for (Property prop : state.m_61147_()) {
                bypassTypeChecking(properties, prop, state);
            }

            event.custom(new FinishedCrucibleHeatRecipe(null, BlockPredicate.blockState(state.m_60734_(), properties.m_67706_()), value).m_125966_());
        });
    }

    @HideFromJS
    private static <T extends Comparable<T>> void bypassTypeChecking(Builder properties, Property<T> prop, BlockState state) {
        properties.m_67700_(prop, prop.m_6940_(state.m_61143_(prop)));
    }

    public void setCrucibleHeatValueForBlock(Block block, int value) {
        onRecipesEvent(event -> event.custom(new FinishedCrucibleHeatRecipe(null, BlockPredicate.singleBlock(block), value).m_125966_()));
    }

    public void removeDefaultSieveRecipes(RecipesEventJS recipesEvent) {
        removeDefaultRecipes(recipesEvent, ERecipeTypes.SIEVE);
    }

    public void removeDefaultHeatSources() {
        onRecipesEvent(event -> removeDefaultRecipes(event, ERecipeTypes.CRUCIBLE_HEAT_SOURCE));
    }

    @HideFromJS
    private static void removeDefaultRecipes(RecipesEventJS event, RegistryObject<? extends RecipeType<?>> recipeType) {
        event.remove(r -> r.kjs$getType().equals(recipeType.getId()) && r.kjs$getOrCreateId().m_135827_().equals("exdeorum"));
    }

    @HideFromJS
    private static void onRecipesEvent(Consumer<RecipesEventJS> action) {
        ServerEvents.RECIPES.listenJava(ScriptType.SERVER, null, jsEvent -> {
            action.accept((RecipesEventJS)jsEvent);
            return null;
        });
    }

    static {
        RecipeFilter.PARSE.register((RecipeFilterParseEvent)(ctx, filters, map) -> {
            Object sieveMesh = map.get("sieve_mesh");
            if (sieveMesh != null) {
                filters.add(new SieveMeshFilter(ReplacementMatch.of(sieveMesh)));
            }
        });
    }
}
