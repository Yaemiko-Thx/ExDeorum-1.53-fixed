package thedarkcolour.exdeorum.compat;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableList.Builder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import org.apache.commons.lang3.mutable.MutableInt;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;
import thedarkcolour.exdeorum.registry.EItems;

public record XeiSieveRecipe(Ingredient ingredient, ItemStack mesh, List<XeiSieveRecipe.Result> results) {
    public static final MutableInt SIEVE_ROWS = new MutableInt(0);
    public static final MutableInt COMPRESSED_SIEVE_ROWS = new MutableInt(0);

    public static ImmutableList<XeiSieveRecipe> getAllRecipesGrouped(RecipeType<? extends SieveRecipe> recipeType, MutableInt maxRows) {
        int maxSieveRows = 1;
        List<SieveRecipe> recipes = new ArrayList<>(Objects.requireNonNull(Minecraft.m_91087_().f_91073_).m_7465_().m_44013_(recipeType));
        Multimap<Ingredient, SieveRecipe> ingredientGrouper = ArrayListMultimap.create();

        for (int i = 0; i < recipes.size(); i++) {
            SieveRecipe recipe = recipes.get(i);
            ingredientGrouper.put(recipe.getIngredient(), recipe);

            for (int j = i + 1; j < recipes.size(); j++) {
                SieveRecipe other = recipes.get(j);
                if (RecipeUtil.areIngredientsEqual(recipe.getIngredient(), other.getIngredient())) {
                    ingredientGrouper.put(recipe.getIngredient(), other);
                    recipes.remove(other);
                    j--;
                }
            }
        }

        Builder<XeiSieveRecipe> jeiRecipes = new Builder();
        Comparator<XeiSieveRecipe.Result> resultSorter = Comparator.comparingDouble(XeiSieveRecipe.Result::expectedCount).reversed();
        Comparator<Item> meshSorter = Comparator.comparingInt(XeiSieveRecipe::meshOrder);

        for (Ingredient ingredient : ingredientGrouper.keySet()) {
            Multimap<Item, SieveRecipe> meshGrouper = ArrayListMultimap.create();

            for (SieveRecipe recipe : ingredientGrouper.get(ingredient)) {
                meshGrouper.put(recipe.mesh, recipe);
            }

            ArrayList<Item> meshes = new ArrayList<>(meshGrouper.keySet());
            meshes.sort(meshSorter);

            for (Item mesh : meshes) {
                Collection<SieveRecipe> meshRecipes = meshGrouper.get(mesh);
                ArrayList<XeiSieveRecipe.Result> results = new ArrayList<>(meshRecipes.size());

                for (SieveRecipe recipe : meshRecipes) {
                    int resultCount = recipe.resultAmount instanceof ConstantValue constant ? Math.round(constant.f_165688_) : 1;
                    ItemStack result = new ItemStack(recipe.result, resultCount);
                    result.m_41751_(recipe.getResultNbt());
                    results.add(new XeiSieveRecipe.Result(result, recipe.resultAmount, recipe.byHandOnly));
                }

                results.sort(resultSorter);
                XeiSieveRecipe jeiRecipe = new XeiSieveRecipe(ingredient, new ItemStack(mesh), results);
                jeiRecipes.add(jeiRecipe);
                int rows = Mth.m_14167_(meshRecipes.size() / 9.0F);
                if (rows > maxSieveRows) {
                    maxSieveRows = rows;
                }
            }
        }

        maxRows.setValue(maxSieveRows);
        return jeiRecipes.build();
    }

    private static int meshOrder(Item mesh) {
        if (mesh == EItems.STRING_MESH.get()) {
            return -5;
        } else if (mesh == EItems.FLINT_MESH.get()) {
            return -4;
        } else if (mesh == EItems.IRON_MESH.get()) {
            return -3;
        } else if (mesh == EItems.GOLDEN_MESH.get()) {
            return -2;
        } else if (mesh == EItems.DIAMOND_MESH.get()) {
            return -1;
        } else {
            return mesh == EItems.NETHERITE_MESH.get() ? 0 : BuiltInRegistries.f_257033_.m_7447_(mesh);
        }
    }

    public static final class Result {
        public final ItemStack item;
        public final NumberProvider provider;
        public final boolean byHandOnly;
        private final double expectedCount;

        Result(ItemStack item, NumberProvider provider, boolean byHandOnly) {
            this.item = item;
            this.provider = provider;
            this.byHandOnly = byHandOnly;
            this.expectedCount = RecipeUtil.getExpectedValue(this.provider);
        }

        public double expectedCount() {
            return this.expectedCount;
        }
    }
}
