package thedarkcolour.exdeorum.block;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import thedarkcolour.exdeorum.blockentity.AbstractSieveBlockEntity;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class SieveBlock extends EBlock {
    public static final VoxelShape SHAPE = Shapes.m_83124_(
        m_49796_(0.0, 11.0, 0.0, 16.0, 16.0, 16.0),
        new VoxelShape[]{
            m_49796_(1.0, 0.0, 1.0, 2.0, 11.0, 2.0),
            m_49796_(14.0, 0.0, 1.0, 15.0, 11.0, 2.0),
            m_49796_(1.0, 0.0, 14.0, 2.0, 11.0, 15.0),
            m_49796_(14.0, 0.0, 14.0, 15.0, 11.0, 15.0)
        }
    );

    public SieveBlock(Properties properties) {
        super(properties, EBlockEntities.SIEVE);
    }

    protected SieveBlock(Properties properties, Supplier<? extends BlockEntityType<?>> blockEntityType) {
        super(properties, blockEntityType);
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    public void m_6810_(BlockState state, Level level, BlockPos pos, BlockState newState, boolean pIsMoving) {
        if (!level.f_46443_ && !state.m_60713_(newState.m_60734_()) && level.m_7702_(pos) instanceof AbstractSieveBlockEntity sieve) {
            ItemStack mesh = sieve.getLogic().getMesh();
            if (!mesh.m_41619_()) {
                dropItem(level, pos, mesh);
            }
        }

        super.m_6810_(state, level, pos, newState, pIsMoving);
    }
}
