package thedarkcolour.exdeorum.item;

import java.util.function.Supplier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.Tags.Blocks;

public class NyliumSpreaderItem extends GrassSpreaderItem {
    public NyliumSpreaderItem(Properties properties, Supplier<BlockState> grassState) {
        super(properties, grassState);
    }

    @Override
    public boolean canSpread(BlockState state) {
        return state.m_204336_(Blocks.NETHERRACK) || state.m_204336_(BlockTags.f_13077_);
    }
}
