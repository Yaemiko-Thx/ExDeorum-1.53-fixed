package thedarkcolour.exdeorum.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import thedarkcolour.exdeorum.recipe.hammer.HammerRecipe;

abstract class HammerEmiRecipe extends EmiOneToOneRecipe {
    private final List<EmiStack> outputs;

    HammerEmiRecipe(HammerRecipe recipe) {
        super(recipe);
        this.outputs = EmiUtil.outputs(recipe.result);
    }

    public List<EmiStack> getOutputs() {
        return this.outputs;
    }

    static class CompressedHammer extends HammerEmiRecipe {
        CompressedHammer(HammerRecipe recipe) {
            super(recipe);
        }

        public EmiRecipeCategory getCategory() {
            return ExDeorumEmiPlugin.COMPRESSED_HAMMER;
        }
    }

    static class Hammer extends HammerEmiRecipe {
        Hammer(HammerRecipe recipe) {
            super(recipe);
        }

        public EmiRecipeCategory getCategory() {
            return ExDeorumEmiPlugin.HAMMER;
        }
    }
}
