package thedarkcolour.exdeorum.recipe.barrel;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import thedarkcolour.exdeorum.recipe.EFinishedRecipe;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;

public class FinishedBarrelCompostRecipe extends EFinishedRecipe {
    private final Ingredient ingredient;
    private final int volume;

    public FinishedBarrelCompostRecipe(ResourceLocation id, Ingredient ingredient, int volume) {
        super(id);
        this.ingredient = ingredient;
        this.volume = volume;
    }

    public void m_7917_(JsonObject json) {
        json.add("ingredient", this.ingredient.m_43942_());
        json.addProperty("volume", this.volume);
    }

    public RecipeSerializer<?> m_6637_() {
        return (RecipeSerializer<?>)ERecipeSerializers.BARREL_COMPOST.get();
    }
}
