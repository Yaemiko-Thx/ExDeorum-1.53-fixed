package thedarkcolour.exdeorum.compat.jei;

import java.util.function.Supplier;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import thedarkcolour.exdeorum.recipe.hammer.HammerRecipe;

class HammerCategory extends OneToOneCategory<HammerRecipe> {
    private final RecipeType<HammerRecipe> recipeType;

    public HammerCategory(IGuiHelper helper, IDrawable arrow, Supplier<? extends Item> icon, Component title, RecipeType<HammerRecipe> recipeType) {
        super(helper, arrow, helper.createDrawableItemStack(new ItemStack((ItemLike)icon.get())), title);
        this.recipeType = recipeType;
    }

    public RecipeType<HammerRecipe> getRecipeType() {
        return this.recipeType;
    }

    protected void addInput(IRecipeSlotBuilder slot, HammerRecipe recipe) {
        slot.addIngredients(recipe.getIngredient());
    }

    protected void addOutput(IRecipeSlotBuilder slot, HammerRecipe recipe) {
        ItemStack result;
        if (recipe.resultAmount instanceof ConstantValue constant) {
            result = new ItemStack(recipe.result, (int)constant.f_165688_);
        } else {
            result = new ItemStack(recipe.result, 1);
        }

        SieveCategory.addTooltips(slot, false, recipe.resultAmount);
        result.m_41751_(recipe.getResultNbt());
        slot.addItemStack(result);
    }
}
