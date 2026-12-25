package thedarkcolour.exdeorum.recipe.hammer;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

public class CompressedHammerRecipe extends HammerRecipe {
    public CompressedHammerRecipe(ResourceLocation id, Ingredient ingredient, Item result, NumberProvider resultAmount, @Nullable CompoundTag resultNbt) {
        super(id, ingredient, result, resultAmount, resultNbt);
    }

    @Override
    public RecipeSerializer<?> m_7707_() {
        return (RecipeSerializer<?>)ERecipeSerializers.COMPRESSED_HAMMER.get();
    }

    @Override
    public RecipeType<?> m_6671_() {
        return (RecipeType<?>)ERecipeTypes.COMPRESSED_HAMMER.get();
    }

    public static class Serializer extends HammerRecipe.AbstractSerializer<CompressedHammerRecipe> {
        protected CompressedHammerRecipe createHammerRecipe(
            ResourceLocation id, Ingredient ingredient, Item result, NumberProvider resultAmount, @Nullable CompoundTag resultNbt
        ) {
            return new CompressedHammerRecipe(id, ingredient, result, resultAmount, resultNbt);
        }
    }
}
