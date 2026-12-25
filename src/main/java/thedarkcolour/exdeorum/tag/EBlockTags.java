package thedarkcolour.exdeorum.tag;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class EBlockTags {
    public static final TagKey<Block> WATERING_CAN_TICKABLE = tag("watering_can_tickable");

    public static TagKey<Block> tag(String name) {
        return BlockTags.create(new ResourceLocation("exdeorum", name));
    }
}
