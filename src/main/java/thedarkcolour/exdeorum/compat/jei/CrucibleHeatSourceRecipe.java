package thedarkcolour.exdeorum.compat.jei;

import mezz.jei.api.ingredients.IIngredientType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

final class CrucibleHeatSourceRecipe {
    private final int meltRate;
    private final BlockState blockState;
    @Nullable
    private final IIngredientType<Object> ingredientType;
    @Nullable
    private final Object ingredient;

    CrucibleHeatSourceRecipe(int meltRate, BlockState blockState, @Nullable IIngredientType ingredientType, @Nullable Object ingredient) {
        this.meltRate = meltRate;
        this.blockState = blockState;
        this.ingredientType = ingredientType;
        this.ingredient = ingredient;
    }

    public int meltRate() {
        return this.meltRate;
    }

    public BlockState blockState() {
        return this.blockState;
    }

    @Nullable
    public IIngredientType<Object> ingredientType() {
        return this.ingredientType;
    }

    @Nullable
    public Object ingredient() {
        return this.ingredient;
    }
}
