package thedarkcolour.exdeorum.blockentity.logic;

import java.util.List;
import net.minecraft.world.item.ItemStack;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;

public class CompressedSieveLogic extends SieveLogic {
    public CompressedSieveLogic(SieveLogic.Owner owner, boolean mechanical) {
        super(owner, mechanical);
    }

    @Override
    protected List<? extends SieveRecipe> getDropsFor(ItemStack contents) {
        return RecipeUtil.getCompressedSieveRecipes(this.mesh.m_41720_(), contents);
    }
}
