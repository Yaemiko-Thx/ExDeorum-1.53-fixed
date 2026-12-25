package thedarkcolour.exdeorum.recipe.cache;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.recipe.crook.CrookRecipe;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

public class CrookRecipeCache {
    private RecipeManager recipeManager;
    @Nullable
    private Map<BlockState, List<CrookRecipe>> recipes;

    public CrookRecipeCache(RecipeManager recipeManager) {
        this.recipeManager = recipeManager;
    }

    public List<CrookRecipe> getRecipes(BlockState state) {
        if (this.recipes == null) {
            this.buildRecipes();
        }

        return this.recipes.getOrDefault(state, List.of());
    }

    private void buildRecipes() {
        this.recipes = new HashMap<>();
        HashMap<BlockState, HashSet<CrookRecipe>> tempRecipes = new HashMap<>();

        for (CrookRecipe recipe : this.recipeManager.m_44054_((RecipeType)ERecipeTypes.CROOK.get()).values()) {
            recipe.blockPredicate().possibleStates().forEach(state -> tempRecipes.computeIfAbsent(state, key -> new HashSet<>()).add(recipe));
        }

        HashMap<HashSet<CrookRecipe>, List<CrookRecipe>> dedupeMap = new HashMap<>();

        for (Entry<BlockState, HashSet<CrookRecipe>> entry : tempRecipes.entrySet()) {
            this.recipes.put(entry.getKey(), dedupeMap.computeIfAbsent(entry.getValue(), List::copyOf));
        }

        this.recipeManager = null;
    }
}
