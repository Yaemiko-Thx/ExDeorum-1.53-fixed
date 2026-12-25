package thedarkcolour.exdeorum.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.blockentity.InfestedLeavesBlockEntity;
import thedarkcolour.exdeorum.client.RenderUtil;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.registry.EBlockEntities;
import thedarkcolour.exdeorum.registry.EBlocks;

public class InfestedLeavesBlock extends LeavesBlock implements EntityBlock {
    public static final BooleanProperty FULLY_INFESTED = BooleanProperty.m_61465_("fully_infested");

    public InfestedLeavesBlock(Properties properties) {
        super(properties);
        this.m_49959_((BlockState)this.m_49966_().m_61124_(FULLY_INFESTED, false));
    }

    public static void setBlock(Level level, BlockPos pos, BlockState fromState) {
        level.m_7731_(
            pos,
            (BlockState)((BlockState)((InfestedLeavesBlock)EBlocks.INFESTED_LEAVES.get())
                    .m_49966_()
                    .m_61124_(LeavesBlock.f_54418_, fromState.m_61138_(LeavesBlock.f_54418_) ? (Integer)fromState.m_61143_(LeavesBlock.f_54418_) : 0))
                .m_61124_(LeavesBlock.f_54419_, fromState.m_61138_(LeavesBlock.f_54419_) ? (Boolean)fromState.m_61143_(LeavesBlock.f_54419_) : false),
            2
        );
    }

    protected void m_7926_(Builder<Block, BlockState> builder) {
        super.m_7926_(builder);
        builder.m_61104_(new Property[]{FULLY_INFESTED});
    }

    public BlockState m_5573_(BlockPlaceContext ctx) {
        return ctx.m_43723_() != null ? (BlockState)this.m_49966_().m_61124_(FULLY_INFESTED, true) : super.m_5573_(ctx);
    }

    public void m_6402_(Level level, BlockPos pos, BlockState pState, @Nullable LivingEntity player, ItemStack pStack) {
        if (player != null && !level.f_46443_ && level.m_7702_(pos) instanceof InfestedLeavesBlockEntity leaves) {
            leaves.setProgress(1.0F);
        }
    }

    public BlockEntity m_142194_(BlockPos pos, BlockState state) {
        return new InfestedLeavesBlockEntity(pos, state);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> m_142354_(Level pLevel, BlockState state, BlockEntityType<T> type) {
        return type == EBlockEntities.INFESTED_LEAVES.get() ? new InfestedLeavesBlockEntity.Ticker() : null;
    }

    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter level, BlockPos pos, Player player) {
        return level.m_7702_(pos) instanceof InfestedLeavesBlockEntity leaves
            ? leaves.getMimic().getCloneItemStack(target, level, pos, player)
            : ItemStack.f_41583_;
    }

    public void m_213898_(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (this.m_221385_(state)) {
            level.m_7471_(pos, false);
        }
    }

    public RenderShape m_7514_(BlockState pState) {
        if (FMLEnvironment.dist == Dist.DEDICATED_SERVER) {
            return RenderShape.MODEL;
        } else {
            return (!EConfig.CLIENT_SPEC.isLoaded() || !EConfig.CLIENT.useFastInfestedLeaves.get()) && !RenderUtil.IRIS_ACCESS.areShadersEnabled()
                ? RenderShape.INVISIBLE
                : RenderShape.MODEL;
        }
    }
}
