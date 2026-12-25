package thedarkcolour.exdeorum.recipe.cache;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;

public class SieveRecipeCache<T extends SieveRecipe> {
    private RecipeManager recipeManager;
    private final Supplier<? extends RecipeType<T>> recipeType;
    @Nullable
    private Map<Item, SieveRecipeCache.MeshRecipeCache<T>> meshCaches;

    public SieveRecipeCache(RecipeManager recipeManager, Supplier<? extends RecipeType<T>> recipeType) {
        this.recipeManager = recipeManager;
        this.recipeType = recipeType;
    }

    public List<T> getRecipe(Item mesh, ItemStack input) {
        if (this.meshCaches == null) {
            this.buildRecipes();
        }

        SieveRecipeCache.MeshRecipeCache<T> meshCache = this.meshCaches.get(mesh);
        return meshCache == null ? List.of() : meshCache.getRecipes(input);
    }

    private void buildRecipes() {
        HashMap<Item, List<T>> tempMap = new HashMap<>();

        for (T recipe : this.recipeManager.m_44054_(this.recipeType.get()).values()) {
            tempMap.computeIfAbsent(recipe.mesh, k -> new ArrayList<>()).add(recipe);
        }

        this.meshCaches = new HashMap<>();

        for (Entry<Item, List<T>> mesh : tempMap.entrySet()) {
            this.meshCaches.put(mesh.getKey(), new SieveRecipeCache.MeshRecipeCache<>(mesh.getValue()));
        }

        this.recipeManager = null;
    }

    private static class MeshRecipeCache<T extends SieveRecipe> {
        private final Map<Item, List<T>> simpleRecipes = new HashMap<>();

        private MeshRecipeCache(List<T> recipes) {
            HashMap<Item, Builder<T>> temp = new HashMap<>();

            for (T recipe : recipes) {
                for (ItemStack item : recipe.ingredient.m_43908_()) {
                    temp.computeIfAbsent(item.m_41720_(), k -> ImmutableList.builder()).add(recipe);
                }
            }

            for (Entry<Item, Builder<T>> entry : temp.entrySet()) {
                this.simpleRecipes.put(entry.getKey(), entry.getValue().build());
            }
        }

        public List<T> getRecipes(ItemStack input) {
            List<T> result = this.simpleRecipes.get(input.m_41720_());
            return result == null ? List.of() : result;
        }
    }
}
