package thedarkcolour.exdeorum.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import thedarkcolour.exdeorum.blockentity.logic.SieveLogic;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class SieveBlockEntity extends AbstractSieveBlockEntity {
    public static final float SIEVE_INTERVAL = 0.1F;

    public SieveBlockEntity(BlockPos pos, BlockState state) {
        super((BlockEntityType<?>)EBlockEntities.SIEVE.get(), pos, state, 0.1F, owner -> new SieveLogic(owner, false));
    }

    @Override
    protected boolean canUseSimultaneously() {
        return (Boolean)EConfig.SERVER.simultaneousSieveUsage.get();
    }
}
