package thedarkcolour.exdeorum.block;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.BlockHitResult;
import thedarkcolour.exdeorum.blockentity.EBlockEntity;

public abstract class EBlock extends Block implements EntityBlock {
    private final Supplier<? extends BlockEntityType<?>> blockEntityType;

    public EBlock(Properties properties, Supplier<? extends BlockEntityType<?>> blockEntityType) {
        super(properties);
        this.blockEntityType = blockEntityType;
    }

    public BlockEntity m_142194_(BlockPos pos, BlockState state) {
        return this.blockEntityType.get().m_155264_(pos, state);
    }

    public InteractionResult m_6227_(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return level.m_7702_(pos) instanceof EBlockEntity entity ? entity.use(level, player, hand) : InteractionResult.PASS;
    }

    public static void dropItem(Level level, BlockPos pos, ItemStack stack) {
        Containers.m_18992_(level, pos.m_123341_(), pos.m_123342_(), pos.m_123343_(), stack);
    }
}
