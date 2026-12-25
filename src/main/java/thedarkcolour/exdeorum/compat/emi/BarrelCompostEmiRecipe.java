package thedarkcolour.exdeorum.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import thedarkcolour.exdeorum.recipe.barrel.BarrelCompostRecipe;

class BarrelCompostEmiRecipe extends EEmiRecipe {
    private final List<EmiIngredient> inputs;
    private final int volume;

    public BarrelCompostEmiRecipe(BarrelCompostRecipe recipe) {
        super(recipe);
        this.inputs = EmiUtil.inputs(recipe);
        this.volume = recipe.getVolume();
    }

    public EmiRecipeCategory getCategory() {
        return ExDeorumEmiPlugin.BARREL_COMPOST;
    }

    public List<EmiIngredient> getInputs() {
        return this.inputs;
    }

    public List<EmiStack> getOutputs() {
        return List.of();
    }

    public int getDisplayWidth() {
        return 120;
    }

    public int getDisplayHeight() {
        return 18;
    }

    public void addWidgets(WidgetHolder widgets) {
        widgets.addSlot(this.inputs.get(0), 0, 0);
        MutableComponent volumeLabel = Component.m_237110_("gui.exdeorum.category.barrel_compost.volume", new Object[]{this.volume});
        widgets.addText(volumeLabel, 24, 5, -8355712, false);
    }
}
