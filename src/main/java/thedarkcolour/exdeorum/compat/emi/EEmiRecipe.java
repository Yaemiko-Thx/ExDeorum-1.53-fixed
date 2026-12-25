package thedarkcolour.exdeorum.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.Nullable;

abstract class EEmiRecipe implements EmiRecipe {
    protected final ResourceLocation id;

    EEmiRecipe(Recipe<?> recipe) {
        this.id = recipe.m_6423_();
    }

    EEmiRecipe(ResourceLocation id) {
        this.id = id;
    }

    @Nullable
    public ResourceLocation getId() {
        return this.id;
    }
}
