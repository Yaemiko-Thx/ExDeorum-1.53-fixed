package thedarkcolour.exdeorum.recipe.cache;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.recipe.barrel.BarrelFluidMixingRecipe;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

public class BarrelFluidMixingRecipeCache {
    private RecipeManager recipeManager;
    @Nullable
    private Map<Fluid, Map<Fluid, BarrelFluidMixingRecipe>> recipes;

    public BarrelFluidMixingRecipeCache(RecipeManager recipeManager) {
        this.recipeManager = recipeManager;
    }

    @Nullable
    public BarrelFluidMixingRecipe getRecipe(Fluid baseFluid, Fluid additive) {
        if (this.recipes == null) {
            this.buildRecipes();
        }

        Map<Fluid, BarrelFluidMixingRecipe> recipesForBase = this.recipes.get(baseFluid);
        return recipesForBase != null ? recipesForBase.get(additive) : null;
    }

    private void buildRecipes() {
        this.recipes = new HashMap<>();

        for (BarrelFluidMixingRecipe recipe : this.recipeManager.m_44054_((RecipeType)ERecipeTypes.BARREL_FLUID_MIXING.get()).values()) {
            this.recipes.computeIfAbsent(recipe.baseFluid, key -> new HashMap<>()).put(recipe.additiveFluid, recipe);
        }

        this.recipeManager = null;
    }
}
