package thedarkcolour.exdeorum.material;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import thedarkcolour.exdeorum.block.LavaCrucibleBlock;

public class LavaCrucibleMaterial extends AbstractCrucibleMaterial {
    protected LavaCrucibleMaterial(SoundType soundType, float strength, boolean needsCorrectTool, int mapColor, String requiredModId, boolean transparent) {
        super(soundType, strength, needsCorrectTool, mapColor, requiredModId, transparent);
    }

    @Override
    protected Block createBlock() {
        return new LavaCrucibleBlock(this.props().m_60955_());
    }
}
