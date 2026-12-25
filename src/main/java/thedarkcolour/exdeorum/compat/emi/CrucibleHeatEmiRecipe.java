package thedarkcolour.exdeorum.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import dev.emi.emi.api.widget.TextWidget.Alignment;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import thedarkcolour.exdeorum.compat.XeiUtil;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.crucible.CrucibleHeatRecipe;

class CrucibleHeatEmiRecipe extends EEmiRecipe {
    private final List<EmiIngredient> inputs;
    private final List<BlockState> states;
    private final BlockPredicate predicate;
    private final int heatValue;

    public CrucibleHeatEmiRecipe(CrucibleHeatRecipe recipe) {
        super(recipe);
        this.inputs = EmiUtil.inputs(recipe.blockPredicate());
        this.states = XeiUtil.getStates(recipe.blockPredicate());
        this.predicate = recipe.blockPredicate();
        this.heatValue = recipe.heatValue();
    }

    public EmiRecipeCategory getCategory() {
        return ExDeorumEmiPlugin.CRUCIBLE_HEAT_SOURCES;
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
        return 48;
    }

    public void addWidgets(WidgetHolder widgets) {
        widgets.addText(Component.m_237110_("gui.exdeorum.category.crucible_heat_source.multiplier", new Object[]{this.heatValue}), 60, 5, -8355712, false)
            .horizontalAlign(Alignment.CENTER);
        widgets.add(new BlockEmiWidget(this.states, XeiUtil.getExtraDetails(this.predicate), 60, 24, 20.0F));
    }
}
