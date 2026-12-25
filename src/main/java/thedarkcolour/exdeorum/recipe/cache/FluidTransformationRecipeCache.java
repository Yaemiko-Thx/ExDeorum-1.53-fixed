package thedarkcolour.exdeorum.recipe.cache;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.recipe.barrel.FluidTransformationRecipe;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

public class FluidTransformationRecipeCache {
    private RecipeManager recipeManager;
    @Nullable
    private Map<BlockState, Map<Fluid, FluidTransformationRecipe>> recipes;

    public FluidTransformationRecipeCache(RecipeManager manager) {
        this.recipeManager = manager;
    }

    @Nullable
    public FluidTransformationRecipe getRecipe(Fluid baseFluid, BlockState catalystState) {
        if (this.recipes == null) {
            this.buildRecipes();
        }

        Map<Fluid, FluidTransformationRecipe> recipesForBase = this.recipes.get(catalystState);
        return recipesForBase != null ? recipesForBase.get(baseFluid) : null;
    }

    private void buildRecipes() {
        this.recipes = new HashMap<>();

        for (FluidTransformationRecipe recipe : this.recipeManager.m_44054_((RecipeType)ERecipeTypes.BARREL_FLUID_TRANSFORMATION.get()).values()) {
            recipe.catalyst.possibleStates().forEach(state -> this.recipes.computeIfAbsent(state, key -> new HashMap<>()).put(recipe.baseFluid, recipe));
        }

        HashMap<Map<Fluid, FluidTransformationRecipe>, Map<Fluid, FluidTransformationRecipe>> dedupe = new HashMap<>();

        for (Entry<BlockState, Map<Fluid, FluidTransformationRecipe>> entry : this.recipes.entrySet()) {
            entry.setValue(dedupe.computeIfAbsent(entry.getValue(), Map::copyOf));
        }

        this.recipes = Map.copyOf(this.recipes);
        this.recipeManager = null;
    }
}
