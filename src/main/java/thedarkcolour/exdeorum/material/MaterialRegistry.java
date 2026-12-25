package thedarkcolour.exdeorum.material;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSet.Builder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityType.BlockEntitySupplier;
import net.minecraftforge.data.loading.DatagenModLoader;
import thedarkcolour.exdeorum.ExDeorum;
import thedarkcolour.exdeorum.client.CompostColors;
import thedarkcolour.exdeorum.registry.EBlocks;
import thedarkcolour.exdeorum.registry.EItems;

public class MaterialRegistry<M extends AbstractMaterial> implements Iterable<M> {
    private final List<M> values = new ArrayList<>();
    private final String configSubfolder;
    private final String suffix;

    public MaterialRegistry(String configSubfolder) {
        this(configSubfolder, configSubfolder);
    }

    public MaterialRegistry(String configSubfolder, String suffix) {
        this.configSubfolder = configSubfolder;
        this.suffix = suffix;
        Preconditions.checkArgument(!suffix.startsWith("_"));
    }

    public void search(Function<MaterialParser, M> materialRegistrar) {
        Path configPath = Paths.get("config/exdeorum/" + this.configSubfolder + "_materials");
        if (!DatagenModLoader.isRunningDataGen() && CompostColors.createConfigFolder(configPath)) {
            File materialsFolder = configPath.toFile();
            String[] children = materialsFolder.list();
            if (children != null) {
                for (String child : children) {
                    if (child.endsWith(".json")) {
                        Path jsonPath = configPath.resolve(child);

                        try {
                            JsonObject json = (JsonObject)JsonParser.parseString(Files.readString(jsonPath));
                            M material = materialRegistrar.apply(new MaterialParser(json, jsonPath, this));
                            if (material != null) {
                                this.register(child.substring(0, child.length() - 5), material);
                            }
                        } catch (IOException var12) {
                            ExDeorum.LOGGER.error("Failed to read JSON custom material at {}", jsonPath);
                        }
                    }
                }
            } else {
                ExDeorum.LOGGER.error("Failed to read JSON custom materials at {}: not a directory", configPath);
            }
        }
    }

    public void register(String name, M material) {
        String id = name + "_" + this.suffix;
        ExDeorum.LOGGER.info("Registered \"{}\" for {} material {}.json", new Object[]{id, this.configSubfolder, name});
        if (material.block != null) {
            throw new IllegalStateException(this.configSubfolder + " material with name " + name + " already registered: duplicate material?");
        } else {
            material.block = EBlocks.BLOCKS.register(id, material::createBlock);
            material.item = EItems.ITEMS.register(id, () -> material.createBlockItem((Block)material.block.get()));
            this.values.add(material);
        }
    }

    public <B extends BlockEntity> BlockEntityType<B> createBlockEntityType(BlockEntitySupplier<? extends B> factory) {
        Builder<Block> validBlocks = ImmutableSet.builder();

        for (M material : this.values) {
            validBlocks.add((Block)material.block.get());
        }

        return new BlockEntityType(factory, validBlocks.build(), null);
    }

    @Override
    public Iterator<M> iterator() {
        return this.values.iterator();
    }

    public Stream<M> stream() {
        return this.values.stream();
    }
}
