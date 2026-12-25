package thedarkcolour.exdeorum.compat.kubejs;

import dev.latvian.mods.kubejs.core.RecipeKJS;
import dev.latvian.mods.kubejs.recipe.ItemMatch;
import dev.latvian.mods.kubejs.recipe.RecipeJS;
import dev.latvian.mods.kubejs.recipe.ReplacementMatch;
import dev.latvian.mods.kubejs.recipe.filter.RecipeFilter;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;

public record SieveMeshFilter(ReplacementMatch match) implements RecipeFilter {
    public boolean test(RecipeKJS recipe) {
        return this.match instanceof ItemMatch itemMatch
            && recipe instanceof RecipeJS recipeJs
            && recipeJs.getOriginalRecipe() instanceof SieveRecipe sieveRecipe
            && itemMatch.contains(sieveRecipe.mesh);
    }
}
