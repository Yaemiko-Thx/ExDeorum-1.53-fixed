package thedarkcolour.exdeorum.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import java.util.List;
import net.minecraft.world.item.crafting.Recipe;
import thedarkcolour.exdeorum.recipe.barrel.BarrelFluidMixingRecipe;
import thedarkcolour.exdeorum.recipe.barrel.BarrelMixingRecipe;

abstract class BarrelMixingEmiRecipe extends EEmiRecipe {
    private final EmiIngredient base;
    private final EmiIngredient additive;
    private final List<EmiIngredient> inputs;
    private final List<EmiStack> outputs;

    public BarrelMixingEmiRecipe(Recipe<?> recipe, EmiIngredient base, EmiIngredient additive, List<EmiStack> outputs) {
        super(recipe);
        this.base = base;
        this.additive = additive;
        this.inputs = List.of(base, additive);
        this.outputs = outputs;
    }

    public List<EmiIngredient> getInputs() {
        return this.inputs;
    }

    public List<EmiStack> getOutputs() {
        return this.outputs;
    }

    public int getDisplayWidth() {
        return 120;
    }

    public int getDisplayHeight() {
        return 18;
    }

    public void addWidgets(WidgetHolder widgets) {
        widgets.addSlot(this.base, 0, 0);
        widgets.addTexture(EmiTexture.PLUS, 22, 2);
        widgets.addSlot(this.additive, 39, 0);
        widgets.addTexture(EmiTexture.EMPTY_ARROW, 63, 1);
        widgets.addSlot((EmiIngredient)this.outputs.get(0), 93, 0).recipeContext(this);
    }

    static class Fluids extends BarrelMixingEmiRecipe {
        public Fluids(BarrelFluidMixingRecipe recipe) {
            super(recipe, EmiUtil.fluid(recipe.baseFluid, recipe.baseFluidAmount), EmiUtil.fluid(recipe.additiveFluid, 1000), EmiUtil.outputs(recipe.result));
        }

        public EmiRecipeCategory getCategory() {
            return ExDeorumEmiPlugin.BARREL_FLUID_MIXING;
        }
    }

    static class Items extends BarrelMixingEmiRecipe {
        public Items(BarrelMixingRecipe recipe) {
            super(recipe, EmiUtil.fluid(recipe.fluid, recipe.fluidAmount), EmiIngredient.of(recipe.ingredient), EmiUtil.outputs(recipe.result));
        }

        public EmiRecipeCategory getCategory() {
            return ExDeorumEmiPlugin.BARREL_MIXING;
        }
    }
}
