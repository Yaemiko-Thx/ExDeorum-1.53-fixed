package thedarkcolour.exdeorum.block;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.blockentity.BarrelBlockEntity;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class BarrelBlock extends ETankBlock {
    public static final float BARREL_FLUID_BOTTOM = 0.0625F;
    public static final float BARREL_FLUID_TOP = 0.875F;
    public static final VoxelShape SHAPE = Shapes.m_83113_(
        m_49796_(1.0, 0.0, 1.0, 15.0, 16.0, 15.0), m_49796_(2.0, 1.0, 2.0, 14.0, 16.0, 14.0), BooleanOp.f_82685_
    );

    public BarrelBlock(Properties properties) {
        super(properties, EBlockEntities.BARREL);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> m_142354_(Level level, BlockState pState, BlockEntityType<T> type) {
        return type == EBlockEntities.BARREL.get() ? new BarrelBlockEntity.Ticker() : null;
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    public void m_6810_(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!level.f_46443_ && !state.m_60713_(newState.m_60734_()) && level.m_7702_(pos) instanceof BarrelBlockEntity barrel) {
            ItemStack item = barrel.getItem();
            if (!item.m_41619_()) {
                EBlock.dropItem(level, pos, item);
            }
        }

        super.m_6810_(state, level, pos, newState, isMoving);
    }

    public void m_6861_(BlockState pState, Level level, BlockPos pos, Block pBlock, BlockPos fromPos, boolean pIsMoving) {
        if (fromPos.m_123342_() - pos.m_123342_() == 1) {
            if (level.m_7702_(pos) instanceof BarrelBlockEntity barrel) {
                barrel.tryInWorldFluidMixing();
            }
        } else if (fromPos.m_123342_() - pos.m_123342_() == -1 && level.m_7702_(pos) instanceof BarrelBlockEntity barrel) {
            barrel.updateFluidTransform();
        }
    }

    @Override
    protected boolean isEntityInFluid(Level level, BlockPos pos, Entity entity, float fillRatio) {
        float fluidTop = Mth.m_14179_(fillRatio, 0.0625F, 0.875F);
        return entity.m_20191_()
            .m_82314_(
                pos.m_123341_() + 0.125,
                pos.m_123342_() + 0.0625F,
                pos.m_123343_() + 0.125,
                pos.m_123341_() + 0.875,
                pos.m_123342_() + fluidTop,
                pos.m_123343_() + 0.875
            );
    }
}
