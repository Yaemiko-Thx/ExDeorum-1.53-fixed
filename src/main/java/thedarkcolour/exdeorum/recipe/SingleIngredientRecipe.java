package thedarkcolour.exdeorum.recipe;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;

public abstract class SingleIngredientRecipe implements Recipe<Container> {
    private final ResourceLocation id;
    public final Ingredient ingredient;
    public final boolean dependsOnNbt;

    public SingleIngredientRecipe(ResourceLocation id, Ingredient ingredient) {
        this.id = id;
        this.ingredient = ingredient;
        this.dependsOnNbt = !ingredient.isSimple();
    }

    public Ingredient getIngredient() {
        return this.ingredient;
    }

    public boolean m_5818_(Container inventory, Level level) {
        return this.ingredient.test(inventory.m_8020_(0));
    }

    public ItemStack m_5874_(Container pContainer, RegistryAccess pRegistryAccess) {
        return ItemStack.f_41583_;
    }

    public boolean m_8004_(int width, int height) {
        return false;
    }

    public ResourceLocation m_6423_() {
        return this.id;
    }

    public ItemStack m_8043_(RegistryAccess access) {
        return ItemStack.f_41583_;
    }

    @Deprecated
    public NonNullList<Ingredient> m_7527_() {
        return NonNullList.m_122779_();
    }
}
