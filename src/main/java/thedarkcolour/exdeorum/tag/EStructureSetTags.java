package thedarkcolour.exdeorum.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.structure.StructureSet;

public class EStructureSetTags {
    public static final TagKey<StructureSet> OVERWORLD_VOID_STRUCTURES = tag("overworld_void_structure_sets");
    public static final TagKey<StructureSet> THE_NETHER_VOID_STRUCTURES = tag("the_nether_void_structure_sets");
    public static final TagKey<StructureSet> THE_END_VOID_STRUCTURES = tag("the_end_void_structure_sets");

    public static TagKey<StructureSet> tag(String name) {
        return TagKey.m_203882_(Registries.f_256998_, new ResourceLocation("exdeorum", name));
    }
}
