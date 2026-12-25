package thedarkcolour.exdeorum.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import thedarkcolour.exdeorum.blockentity.logic.CompressedSieveLogic;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class CompressedSieveBlockEntity extends AbstractSieveBlockEntity {
    private static final float COMPRESSED_SIEVE_INTERVAL = 0.075F;

    public CompressedSieveBlockEntity(BlockPos pos, BlockState state) {
        super((BlockEntityType<?>)EBlockEntities.COMPRESSED_SIEVE.get(), pos, state, 0.075F, owner -> new CompressedSieveLogic(owner, false));
    }

    @Override
    protected boolean canUseSimultaneously() {
        return (Boolean)EConfig.SERVER.simultaneousCompressedSieveUsage.get();
    }
}
