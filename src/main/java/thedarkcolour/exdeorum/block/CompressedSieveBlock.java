package thedarkcolour.exdeorum.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class CompressedSieveBlock extends SieveBlock {
    public static final VoxelShape SHAPE = Shapes.m_83124_(
        m_49796_(0.0, 8.0, 0.0, 16.0, 14.0, 16.0),
        new VoxelShape[]{
            m_49796_(1.0, 0.0, 1.0, 3.0, 8.0, 3.0),
            m_49796_(13.0, 0.0, 1.0, 15.0, 8.0, 3.0),
            m_49796_(1.0, 0.0, 13.0, 3.0, 8.0, 15.0),
            m_49796_(13.0, 0.0, 13.0, 15.0, 8.0, 15.0)
        }
    );

    public CompressedSieveBlock(Properties properties) {
        super(properties, EBlockEntities.COMPRESSED_SIEVE);
    }

    @Override
    public VoxelShape m_5940_(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }
}
