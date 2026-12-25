package thedarkcolour.exdeorum.recipe;

import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import org.jetbrains.annotations.Nullable;

public abstract class ProbabilityRecipe extends SingleIngredientRecipe {
    public final Item result;
    public final NumberProvider resultAmount;
    @Nullable
    protected final CompoundTag resultNbt;

    public ProbabilityRecipe(ResourceLocation id, Ingredient ingredient, Item result, NumberProvider resultAmount, @Nullable CompoundTag resultNbt) {
        super(id, ingredient);
        this.result = result;
        this.resultAmount = resultAmount;
        this.resultNbt = resultNbt;
    }

    @Nullable
    public CompoundTag getResultNbt() {
        return this.resultNbt == null ? null : this.resultNbt.m_6426_();
    }

    @Nullable
    public CompoundTag getRawResultNbt() {
        return this.resultNbt;
    }

    @Override
    public ItemStack m_8043_(RegistryAccess access) {
        ItemStack result = new ItemStack(this.result, 1);
        result.m_41751_(this.getResultNbt());
        return result;
    }
}
