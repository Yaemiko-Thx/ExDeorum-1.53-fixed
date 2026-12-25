package thedarkcolour.exdeorum.recipe.sieve;

import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.storage.loot.LootDataType;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import thedarkcolour.exdeorum.recipe.EFinishedRecipe;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;

public class FinishedSieveRecipe extends EFinishedRecipe {
    private final Ingredient ingredient;
    private final Item mesh;
    private final Item result;
    private final NumberProvider resultAmount;

    public FinishedSieveRecipe(ResourceLocation id, Item mesh, Ingredient ingredient, Item result, NumberProvider resultAmount) {
        super(id);
        this.mesh = mesh;
        this.ingredient = ingredient;
        this.result = result;
        this.resultAmount = resultAmount;
    }

    public void m_7917_(JsonObject object) {
        object.add("ingredient", this.ingredient.m_43942_());
        object.addProperty("mesh", BuiltInRegistries.f_257033_.m_7981_(this.mesh).toString());
        object.addProperty("result", BuiltInRegistries.f_257033_.m_7981_(this.result).toString());
        object.add("result_amount", LootDataType.f_278407_.m_278857_().toJsonTree(this.resultAmount));
    }

    public RecipeSerializer<?> m_6637_() {
        return (RecipeSerializer<?>)ERecipeSerializers.SIEVE.get();
    }
}
