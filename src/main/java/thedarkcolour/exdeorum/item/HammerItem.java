package thedarkcolour.exdeorum.item;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Collection;
import java.util.Set;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.TierSortingRegistry;
import net.minecraftforge.common.util.Lazy;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.hammer.HammerRecipe;
import thedarkcolour.exdeorum.registry.EItems;

public class HammerItem extends DiggerItem {
    public static Lazy<Set<Block>> validBlocks = Lazy.of(() -> computeValidBlocks(RecipeUtil.getCachedHammerRecipes()));

    public HammerItem(Tier tier, Properties properties) {
        super(1.0F, -2.8F, tier, null, properties);
    }

    public static Set<Block> computeValidBlocks(Collection<? extends HammerRecipe> hammerRecipes) {
        ObjectOpenHashSet<Block> validBlocks = new ObjectOpenHashSet(hammerRecipes.size());

        for (HammerRecipe recipe : hammerRecipes) {
            for (ItemStack item : recipe.getIngredient().m_43908_()) {
                if (item.m_41720_() instanceof BlockItem blockItem) {
                    validBlocks.add(blockItem.m_40614_());
                }
            }
        }

        return validBlocks;
    }

    public static void refreshValidBlocks() {
        validBlocks = Lazy.of(() -> computeValidBlocks(RecipeUtil.getCachedHammerRecipes()));
    }

    protected Set<Block> getValidBlocks() {
        return (Set<Block>)validBlocks.get();
    }

    public float m_8102_(ItemStack stack, BlockState state) {
        return this.getValidBlocks().contains(state.m_60734_()) ? this.f_40980_ : 1.0F;
    }

    public boolean m_8096_(BlockState state) {
        if (TierSortingRegistry.isTierSorted(this.m_43314_())) {
            return TierSortingRegistry.isCorrectTierForDrops(this.m_43314_(), state) && this.getValidBlocks().contains(state.m_60734_());
        } else {
            int i = this.m_43314_().m_6604_();
            if (i < 3 && state.m_204336_(BlockTags.f_144284_)) {
                return false;
            } else {
                return i < 2 && state.m_204336_(BlockTags.f_144285_)
                    ? false
                    : (i >= 1 || !state.m_204336_(BlockTags.f_144286_)) && this.getValidBlocks().contains(state.m_60734_());
            }
        }
    }

    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        return this.getValidBlocks().contains(state.m_60734_()) && TierSortingRegistry.isCorrectTierForDrops(this.m_43314_(), state);
    }

    public int getBurnTime(ItemStack stack, @Nullable RecipeType<?> recipeType) {
        return this == EItems.WOODEN_HAMMER.get() ? 200 : 0;
    }
}
