package thedarkcolour.exdeorum.material;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import thedarkcolour.exdeorum.block.WaterCrucibleBlock;
import thedarkcolour.exdeorum.item.WoodenBlockItem;
import thedarkcolour.exdeorum.registry.EItems;

public class WaterCrucibleMaterial extends AbstractCrucibleMaterial {
    protected WaterCrucibleMaterial(SoundType soundType, float strength, boolean needsCorrectTool, int mapColor, String requiredModId, boolean transparent) {
        super(soundType, strength, needsCorrectTool, mapColor, requiredModId, transparent);
    }

    @Override
    protected Block createBlock() {
        return new WaterCrucibleBlock(this.props().m_60955_());
    }

    @Override
    protected BlockItem createBlockItem(Block block) {
        return new WoodenBlockItem(block, EItems.props());
    }
}
