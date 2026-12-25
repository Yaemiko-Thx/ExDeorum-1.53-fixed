package thedarkcolour.exdeorum.block;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunk.EntityCreationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.blockentity.AbstractCrucibleBlockEntity;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public abstract class AbstractCrucibleBlock extends ETankBlock {
    public static final float CRUCIBLE_FLUID_BOTTOM = 0.25F;
    public static final float CRUCIBLE_FLUID_TOP = 0.875F;

    public AbstractCrucibleBlock(Properties properties, Supplier<? extends BlockEntityType<?>> blockEntityType) {
        super(properties, blockEntityType);
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return UnfiredCrucibleBlock.SHAPE;
    }

    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        BlockEntity blockEntity = null;
        if (level instanceof LevelChunk chunk) {
            blockEntity = chunk.m_5685_(pos, EntityCreationType.CHECK);
        } else if (level instanceof Level world) {
            LevelChunk chunk = world.m_7726_().m_7131_(pos.m_123341_() >> 4, pos.m_123343_() >> 4);
            if (chunk != null) {
                blockEntity = chunk.m_5685_(pos, EntityCreationType.CHECK);
            }
        }

        return blockEntity instanceof AbstractCrucibleBlockEntity crucible
            ? Mth.m_14045_(crucible.getTank().getFluid().getFluid().getFluidType().getLightLevel(), 0, 15)
            : 0;
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> m_142354_(Level level, BlockState pState, BlockEntityType<T> type) {
        return type != EBlockEntities.WATER_CRUCIBLE.get() && type != EBlockEntities.LAVA_CRUCIBLE.get() ? null : new AbstractCrucibleBlockEntity.Ticker();
    }

    @Override
    protected boolean isEntityInFluid(Level level, BlockPos pos, Entity entity, float fillRatio) {
        float fluidTop = Mth.m_14179_(fillRatio, 0.25F, 0.875F);
        return entity.m_20186_() < pos.m_123342_() + fluidTop && entity.m_20191_().f_82292_ > pos.m_123342_() + 0.25F;
    }
}
