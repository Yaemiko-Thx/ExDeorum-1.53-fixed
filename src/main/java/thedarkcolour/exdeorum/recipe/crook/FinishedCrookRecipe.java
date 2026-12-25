package thedarkcolour.exdeorum.recipe.crook;

import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.EFinishedRecipe;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;

public class FinishedCrookRecipe extends EFinishedRecipe {
    private final BlockPredicate predicate;
    private final Item result;
    private final float chance;

    public FinishedCrookRecipe(ResourceLocation id, BlockPredicate predicate, Item result, float chance) {
        super(id);
        this.predicate = predicate;
        this.result = result;
        this.chance = chance;
    }

    public void m_7917_(JsonObject json) {
        json.add("block_predicate", this.predicate.toJson());
        json.addProperty("result", BuiltInRegistries.f_257033_.m_7981_(this.result).toString());
        json.addProperty("chance", this.chance);
    }

    public RecipeSerializer<?> m_6637_() {
        return (RecipeSerializer<?>)ERecipeSerializers.CROOK.get();
    }
}
