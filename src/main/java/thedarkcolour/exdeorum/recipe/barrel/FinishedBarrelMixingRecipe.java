package thedarkcolour.exdeorum.recipe.barrel;

import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.material.Fluid;
import thedarkcolour.exdeorum.recipe.EFinishedRecipe;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;

public class FinishedBarrelMixingRecipe extends EFinishedRecipe {
    private final Ingredient ingredient;
    private final Fluid fluid;
    private final int fluidAmount;
    private final Item result;

    public FinishedBarrelMixingRecipe(ResourceLocation id, Ingredient ingredient, Fluid fluid, int fluidAmount, Item result) {
        super(id);
        this.ingredient = ingredient;
        this.fluid = fluid;
        this.fluidAmount = fluidAmount;
        this.result = result;
    }

    public void m_7917_(JsonObject json) {
        json.add("ingredient", this.ingredient.m_43942_());
        json.addProperty("fluid", BuiltInRegistries.f_257020_.m_7981_(this.fluid).toString());
        json.addProperty("fluid_amount", this.fluidAmount);
        json.addProperty("result", BuiltInRegistries.f_257033_.m_7981_(this.result).toString());
    }

    public RecipeSerializer<?> m_6637_() {
        return (RecipeSerializer<?>)ERecipeSerializers.BARREL_MIXING.get();
    }
}
