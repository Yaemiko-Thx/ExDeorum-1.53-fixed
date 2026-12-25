package thedarkcolour.exdeorum.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class UnfiredCrucibleBlock extends Block {
    public static final VoxelShape SHAPE = Shapes.m_83113_(
        Shapes.m_83144_(),
        Shapes.m_83124_(
            m_49796_(0.0, 0.0, 4.0, 16.0, 3.0, 12.0),
            new VoxelShape[]{m_49796_(4.0, 0.0, 0.0, 12.0, 3.0, 16.0), m_49796_(2.0, 0.0, 2.0, 14.0, 3.0, 14.0), m_49796_(2.0, 4.0, 2.0, 14.0, 16.0, 14.0)}
        ),
        BooleanOp.f_82685_
    );

    public UnfiredCrucibleBlock(Properties properties) {
        super(properties);
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
