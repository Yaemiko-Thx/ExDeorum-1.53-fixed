package thedarkcolour.exdeorum.recipe.hammer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;

public class FinishedCompressedHammerRecipe extends FinishedHammerRecipe {
    public FinishedCompressedHammerRecipe(ResourceLocation id, Ingredient ingredient, Item result, NumberProvider resultAmount) {
        super(id, ingredient, result, resultAmount);
    }

    @Override
    public RecipeSerializer<?> m_6637_() {
        return (RecipeSerializer<?>)ERecipeSerializers.COMPRESSED_HAMMER.get();
    }
}
