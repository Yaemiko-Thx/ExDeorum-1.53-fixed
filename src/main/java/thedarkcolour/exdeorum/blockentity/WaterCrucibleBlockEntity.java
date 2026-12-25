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

public class WaterCrucibleBlockEntity extends AbstractCrucibleBlockEntity {
    public WaterCrucibleBlockEntity(BlockPos pos, BlockState state) {
        super((BlockEntityType<?>)EBlockEntities.WATER_CRUCIBLE.get(), pos, state);
    }

    @Nullable
    @Override
    protected CrucibleRecipe getRecipe(ItemStack item) {
        return RecipeUtil.getWaterCrucibleRecipe(item);
    }

    @Override
    public Block getDefaultMeltBlock() {
        return Blocks.f_50050_;
    }

    @Override
    public int getMeltingRate() {
        return 4;
    }
}
