package thedarkcolour.exdeorum.recipe.crucible;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.EFinishedRecipe;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;

public class FinishedCrucibleHeatRecipe extends EFinishedRecipe {
    private final BlockPredicate blockPredicate;
    private final int heatValue;

    public FinishedCrucibleHeatRecipe(ResourceLocation id, BlockPredicate blockPredicate, int heatValue) {
        super(id);
        this.blockPredicate = blockPredicate;
        this.heatValue = heatValue;
    }

    public void m_7917_(JsonObject json) {
        json.add("block_predicate", this.blockPredicate.toJson());
        json.addProperty("heat_value", this.heatValue);
    }

    public RecipeSerializer<?> m_6637_() {
        return (RecipeSerializer<?>)ERecipeSerializers.CRUCIBLE_HEAT_SOURCE.get();
    }
}
