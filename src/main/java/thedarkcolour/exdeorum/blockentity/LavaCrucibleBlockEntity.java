package thedarkcolour.exdeorum.blockentity;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.crucible.CrucibleRecipe;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class LavaCrucibleBlockEntity extends AbstractCrucibleBlockEntity {
    public LavaCrucibleBlockEntity(BlockPos pos, BlockState state) {
        super((BlockEntityType<?>)EBlockEntities.LAVA_CRUCIBLE.get(), pos, state);
    }

    @Override
    public int getMeltingRate() {
        return this.f_58857_ == null ? 0 : RecipeUtil.getHeatValue(this.f_58857_.m_8055_(this.m_58899_().m_7495_()));
    }

    @Nullable
    @Override
    protected CrucibleRecipe getRecipe(ItemStack item) {
        return RecipeUtil.getLavaCrucibleRecipe(item);
    }

    @Override
    public Block getDefaultMeltBlock() {
        return Blocks.f_50652_;
    }
}
