package thedarkcolour.exdeorum.material;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraftforge.registries.RegistryObject;
import thedarkcolour.exdeorum.registry.EItems;

public abstract class AbstractMaterial implements ItemLike {
    public final SoundType soundType;
    public final float strength;
    public final boolean needsCorrectTool;
    public final int mapColor;
    public final String requiredModId;
    RegistryObject<Block> block;
    RegistryObject<BlockItem> item;

    protected AbstractMaterial(SoundType soundType, float strength, boolean needsCorrectTool, int mapColor, String requiredModId) {
        this.soundType = soundType;
        this.strength = strength;
        this.needsCorrectTool = needsCorrectTool;
        this.mapColor = mapColor;
        this.requiredModId = requiredModId;
    }

    protected abstract Block createBlock();

    protected BlockItem createBlockItem(Block block) {
        return new BlockItem(block, EItems.props());
    }

    protected Properties props() {
        Properties properties = Properties.m_284310_().m_60978_(this.strength).m_60918_(this.soundType);
        if (this.needsCorrectTool) {
            properties.m_60999_();
        }

        return properties;
    }

    public Item getItem() {
        return (Item)this.item.get();
    }

    public Block getBlock() {
        return (Block)this.block.get();
    }

    public Item m_5456_() {
        return (Item)this.item.get();
    }
}
