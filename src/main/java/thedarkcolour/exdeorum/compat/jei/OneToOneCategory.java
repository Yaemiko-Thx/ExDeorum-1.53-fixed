package thedarkcolour.exdeorum.compat.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

abstract class OneToOneCategory<T> implements IRecipeCategory<T> {
    private final IDrawable background;
    private final IDrawable arrow;
    private final IDrawable icon;
    private final IDrawable slot;
    private final Component title;

    public OneToOneCategory(IGuiHelper helper, IDrawable arrow, IDrawable icon, Component title) {
        this.background = helper.createBlankDrawable(72, 18);
        this.arrow = arrow;
        this.icon = icon;
        this.slot = helper.getSlotDrawable();
        this.title = title;
    }

    protected abstract void addInput(IRecipeSlotBuilder var1, T var2);

    protected abstract void addOutput(IRecipeSlotBuilder var1, T var2);

    public Component getTitle() {
        return this.title;
    }

    public void setRecipe(IRecipeLayoutBuilder builder, T recipe, IFocusGroup focuses) {
        this.addInput(builder.addSlot(RecipeIngredientRole.INPUT, 1, 1), recipe);
        this.addOutput(builder.addSlot(RecipeIngredientRole.OUTPUT, 55, 1), recipe);
    }

    public IDrawable getBackground() {
        return this.background;
    }

    public IDrawable getIcon() {
        return this.icon;
    }

    public void draw(T recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        this.slot.draw(graphics);
        this.arrow.draw(graphics, 25, 1);
        this.slot.draw(graphics, 54, 0);
    }
}
