package thedarkcolour.exdeorum.tag;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraftforge.registries.RegistryObject;

public class EBiomeTags {
    public static final Map<TagKey<Biome>, RegistryObject<ConfiguredFeature<?, ?>>> TREE_TAGS = new HashMap<>();

    private static void addTreeTag(String tagName, ResourceLocation id) {
        TagKey<Biome> tag = tag(tagName);
        if (TREE_TAGS.put(tag, RegistryObject.createOptional(id, Registries.f_256911_, "exdeorum")) != null) {
            throw new IllegalStateException("Already added a tree tag under " + tag);
        }
    }

    private static TagKey<Biome> tag(String name) {
        return TagKey.m_203882_(Registries.f_256952_, new ResourceLocation("exdeorum", name));
    }

    static {
        addTreeTag("oak_tree_biomes", TreeFeatures.f_195142_.m_135782_());
        addTreeTag("spruce_tree_biomes", TreeFeatures.f_195127_.m_135782_());
        addTreeTag("birch_tree_biomes", TreeFeatures.f_195107_.m_135782_());
        addTreeTag("jungle_tree_biomes", TreeFeatures.f_195131_.m_135782_());
        addTreeTag("acacia_tree_biomes", TreeFeatures.f_195126_.m_135782_());
        addTreeTag("cherry_tree_biomes", TreeFeatures.f_271485_.m_135782_());
        addTreeTag("dark_oak_tree_biomes", TreeFeatures.f_195124_.m_135782_());
        addTreeTag("mangrove_tree_biomes", TreeFeatures.f_236762_.m_135782_());
        addTreeTag("flowering_oak_tree_biomes", new ResourceLocation("biomesoplenty", "flowering_oak_tree_bees"));
        addTreeTag("mahogany_tree_biomes", new ResourceLocation("biomesoplenty", "mahogany_tree"));
        addTreeTag("jacaranda_tree_biomes", new ResourceLocation("biomesoplenty", "jacaranda_tree_bees"));
        addTreeTag("palm_tree_biomes", new ResourceLocation("biomesoplenty", "palm_tree"));
        addTreeTag("willow_tree_biomes", new ResourceLocation("biomesoplenty", "willow_tree"));
        addTreeTag("dead_tree_biomes", new ResourceLocation("biomesoplenty", "dead_tree_wasteland"));
        addTreeTag("magic_tree_biomes", new ResourceLocation("biomesoplenty", "magic_tree"));
        addTreeTag("umbran_tree_biomes", new ResourceLocation("biomesoplenty", "umbran_tree"));
    }
}
