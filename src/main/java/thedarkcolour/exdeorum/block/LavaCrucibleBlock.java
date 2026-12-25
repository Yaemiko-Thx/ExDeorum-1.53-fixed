package thedarkcolour.exdeorum.block;

import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class LavaCrucibleBlock extends AbstractCrucibleBlock {
    public LavaCrucibleBlock(Properties properties) {
        super(properties, EBlockEntities.LAVA_CRUCIBLE);
    }
}
