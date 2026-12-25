package thedarkcolour.exdeorum.block;

import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class WaterCrucibleBlock extends AbstractCrucibleBlock {
    public WaterCrucibleBlock(Properties properties) {
        super(properties, EBlockEntities.WATER_CRUCIBLE);
    }
}
