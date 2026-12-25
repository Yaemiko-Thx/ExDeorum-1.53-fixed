package thedarkcolour.exdeorum.block;

import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraftforge.registries.RegistryObject;
import thedarkcolour.exdeorum.registry.EBlocks;
import thedarkcolour.exdeorum.registry.EItems;
import thedarkcolour.exdeorum.tag.EItemTags;

public class CompressedBlockType implements ItemLike {
    private final RegistryObject<Block> block;
    private final RegistryObject<BlockItem> item;
    private final TagKey<Item> itemTag;
    private final Supplier<Block> base;
    private boolean hasAtc;
    private boolean hasCompressium;

    public CompressedBlockType(String name, Supplier<Block> base) {
        this.block = EBlocks.BLOCKS.register("compressed_" + name, this::createBlock);
        this.item = EItems.registerItemBlock(this.block);
        this.itemTag = EItemTags.tag("compressed/" + name);
        this.base = base;
    }

    private Block createBlock() {
        return new Block(Properties.m_60926_((BlockBehaviour)this.base.get()));
    }

    public Block getBlock() {
        return (Block)this.block.get();
    }

    public BlockItem getItem() {
        return (BlockItem)this.item.get();
    }

    public Item m_5456_() {
        return (Item)this.item.get();
    }

    public TagKey<Item> getTag() {
        return this.itemTag;
    }

    public CompressedBlockType withAtc() {
        this.hasAtc = true;
        return this;
    }

    public CompressedBlockType withCompressium() {
        this.hasCompressium = true;
        return this;
    }

    public boolean hasAtc() {
        return this.hasAtc;
    }

    public boolean hasCompressium() {
        return this.hasCompressium;
    }

    public ResourceLocation getAtc() {
        return new ResourceLocation("allthecompressed", BuiltInRegistries.f_256975_.m_7981_(this.base.get()).m_135815_() + "_1x");
    }

    public ResourceLocation getCompressium() {
        return new ResourceLocation("compressium", BuiltInRegistries.f_256975_.m_7981_(this.base.get()).m_135815_() + "_1");
    }

    public Block getBase() {
        return this.base.get();
    }

    public ResourceLocation getId() {
        return this.block.getId();
    }
}
