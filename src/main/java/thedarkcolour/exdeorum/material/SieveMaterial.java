package thedarkcolour.exdeorum.material;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.block.SieveBlock;

public class SieveMaterial extends AbstractMaterial {
    protected SieveMaterial(SoundType soundType, float strength, boolean needsCorrectTool, String requiredModId) {
        super(soundType, strength, needsCorrectTool, 0, requiredModId);
    }

    @Override
    protected Block createBlock() {
        return new SieveBlock(this.props().m_60955_());
    }

    @Nullable
    public static SieveMaterial readFromJson(MaterialParser parser) {
        SoundType soundType = parser.getSoundType();
        float strength = parser.getStrength();
        boolean needsCorrectTool = parser.getOptionalBoolean("needs_correct_tool");
        String requiredModId = parser.getRequiredModId();
        return parser.error ? null : new SieveMaterial(soundType, strength, needsCorrectTool, requiredModId);
    }
}
