package thedarkcolour.exdeorum.material;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.block.BarrelBlock;
import thedarkcolour.exdeorum.item.WoodenBlockItem;
import thedarkcolour.exdeorum.registry.EItems;

public class BarrelMaterial extends AbstractMaterial {
    public static final Set<Block> TRANSPARENT_BARRELS = new HashSet<>();
    public final boolean fireproof;
    public final boolean transparent;

    protected BarrelMaterial(
        SoundType soundType, float strength, boolean needsCorrectTool, boolean fireproof, int mapColor, String requiredModId, boolean transparent
    ) {
        super(soundType, strength, needsCorrectTool, mapColor, requiredModId);
        this.fireproof = fireproof;
        this.transparent = transparent;
    }

    @Override
    protected Block createBlock() {
        Properties props = this.props().m_60955_();
        if (!this.fireproof) {
            props.m_278183_();
        }

        return new BarrelBlock(props);
    }

    @Override
    protected BlockItem createBlockItem(Block block) {
        return (BlockItem)(!this.fireproof ? new WoodenBlockItem(block, EItems.props()) : super.createBlockItem(block));
    }

    @Nullable
    public static BarrelMaterial readFromJson(MaterialParser parser) {
        SoundType soundType = parser.getSoundType();
        float strength = parser.getStrength();
        int mapColor = parser.getMapColor();
        boolean needsCorrectTool = parser.getOptionalBoolean("needs_correct_tool");
        boolean fireproof = parser.getOptionalBoolean("fireproof");
        String requiredModId = parser.getRequiredModId();
        boolean transparent = parser.getOptionalBoolean("transparent");
        return parser.error ? null : new BarrelMaterial(soundType, strength, needsCorrectTool, fireproof, mapColor, requiredModId, transparent);
    }

    public static void loadTransparentBlocks() {
        for (BarrelMaterial material : DefaultMaterials.BARRELS) {
            if (material.transparent) {
                TRANSPARENT_BARRELS.add(material.getBlock());
            }
        }
    }
}
