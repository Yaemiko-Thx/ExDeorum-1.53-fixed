package thedarkcolour.exdeorum.recipe;

import com.google.gson.JsonObject;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public abstract class EFinishedRecipe implements FinishedRecipe {
    private final ResourceLocation id;

    public EFinishedRecipe(ResourceLocation id) {
        this.id = id;
    }

    public ResourceLocation m_6445_() {
        return this.id;
    }

    @Nullable
    public JsonObject m_5860_() {
        return null;
    }

    @Nullable
    public ResourceLocation m_6448_() {
        return null;
    }
}
