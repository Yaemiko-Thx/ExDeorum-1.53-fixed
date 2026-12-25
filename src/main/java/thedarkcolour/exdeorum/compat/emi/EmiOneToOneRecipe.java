package thedarkcolour.exdeorum.compat.emi;

import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.widget.WidgetHolder;
import java.util.List;
import thedarkcolour.exdeorum.recipe.SingleIngredientRecipe;

abstract class EmiOneToOneRecipe extends EEmiRecipe {
    private final List<EmiIngredient> inputs;

    EmiOneToOneRecipe(SingleIngredientRecipe recipe) {
        super(recipe);
        this.inputs = EmiUtil.inputs(recipe);
    }

    public List<EmiIngredient> getInputs() {
        return this.inputs;
    }

    public int getDisplayWidth() {
        return 72;
    }

    public int getDisplayHeight() {
        return 18;
    }

    public void addWidgets(WidgetHolder widgets) {
        widgets.addSlot(this.inputs.get(0), 0, 0);
        widgets.addTexture(EmiTexture.EMPTY_ARROW, 24, 1);
        widgets.addSlot((EmiIngredient)this.getOutputs().get(0), 54, 0).recipeContext(this);
    }
}
