package thedarkcolour.exdeorum.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import thedarkcolour.exdeorum.recipe.crucible.CrucibleRecipe;

abstract class CrucibleEmiRecipe extends EmiOneToOneRecipe {
    private final List<EmiStack> outputs;

    CrucibleEmiRecipe(CrucibleRecipe recipe) {
        super(recipe);
        this.outputs = EmiUtil.outputs(recipe.getResult());
    }

    public List<EmiStack> getOutputs() {
        return this.outputs;
    }

    static class Lava extends CrucibleEmiRecipe {
        Lava(CrucibleRecipe recipe) {
            super(recipe);
        }

        public EmiRecipeCategory getCategory() {
            return ExDeorumEmiPlugin.LAVA_CRUCIBLE;
        }
    }

    static class Water extends CrucibleEmiRecipe {
        Water(CrucibleRecipe recipe) {
            super(recipe);
        }

        public EmiRecipeCategory getCategory() {
            return ExDeorumEmiPlugin.WATER_CRUCIBLE;
        }
    }
}
