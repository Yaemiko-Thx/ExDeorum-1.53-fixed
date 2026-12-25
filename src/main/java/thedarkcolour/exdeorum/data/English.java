package thedarkcolour.exdeorum.data;

import net.minecraft.tags.TagKey;
import org.apache.commons.lang3.text.WordUtils;
import thedarkcolour.exdeorum.block.CompressedBlockType;
import thedarkcolour.exdeorum.material.DefaultMaterials;
import thedarkcolour.exdeorum.registry.ECompressedBlocks;
import thedarkcolour.exdeorum.registry.EFluids;
import thedarkcolour.exdeorum.tag.EItemTags;
import thedarkcolour.modkit.data.MKEnglishProvider;

class English {
    static void addTranslations(MKEnglishProvider english) {
        english.addTranslationHandler(TagKey.class, tag -> "tag.item." + tag.f_203868_().toString().replaceAll("[:/]", "."));
        english.add(EItemTags.CROOKS, "Crooks");
        english.add(EItemTags.HAMMERS, "Hammers");
        english.add(EItemTags.COMPRESSED_HAMMERS, "Compressed Hammers");
        english.add(EItemTags.SIEVE_MESHES, "Sieve Meshes");
        english.add(EItemTags.PEBBLES, "Pebbles");
        english.add(EItemTags.END_CAKE_MATERIAL, "End Cake Materials");
        english.add(EItemTags.WOODEN_BARRELS, "Wooden Barrels");
        english.add(EItemTags.STONE_BARRELS, "Stone Barrels");
        english.add(EItemTags.BARRELS, "Barrels");

        for (CompressedBlockType variant : ECompressedBlocks.ALL_VARIANTS) {
            english.add(variant.getTag(), WordUtils.capitalize(variant.getId().m_135815_().replace('_', ' ')));
        }

        english.add(EItemTags.COMPRESSED_SANDS, "Compressed Sands");
        english.add(EFluids.WITCH_WATER_TYPE.get(), "Witch Water");
        english.add("itemGroup.exdeorum.main", "Ex Deorum");
        english.add("generator.exdeorum.void_world", "Void World");
        english.add("item.exdeorum.watering_can_fluid_display", ": %s / %s");
        english.add("item.exdeorum.mechanical_sieve.mesh_label", "Mesh: ");
        english.add("item.exdeorum.mechanical_hammer.hammer_label", "Hammer: ");
        english.add("gui.exdeorum.energy_label", "Energy");
        english.add("block.exdeorum.infested_leaves.fully_infested", "Fully Infested");
        english.add("item.exdeorum.random_armor_trim.no_upgrade", "Does not drop Netherite Upgrade");
        english.add("advancements.exdeorum.core.root.title", "Don't Look Down...");
        english.add("advancements.exdeorum.core.root.description", "Spawn into a SkyBlock void world");
        english.add("advancements.exdeorum.core.crook.title", "Give Him The Hook");
        english.add("advancements.exdeorum.core.crook.description", "Craft a Crook to double sapling drops from leaves");
        english.add("advancements.exdeorum.core.barrel.title", "That Goes in the GreenWaste");
        english.add("advancements.exdeorum.core.barrel.description", "Use a barrel to compost organic material into dirt");
        english.add("advancements.exdeorum.core.silk_worm.title", "This Looks Edible");
        english.add("advancements.exdeorum.core.silk_worm.description", "Obtain a silk worm, then infest a tree with it to get string");
        english.add("advancements.exdeorum.core.string_mesh.title", "All the Little Cogs");
        english.add("advancements.exdeorum.core.string_mesh.description", "Craft a string mesh to use in a sieve");
        english.add(
            "info.exdeorum.silk_worm",
            "Silk worms have a 1 in 100 chance to drop from leaves harvested with a Crook. Using a silk worm on a tree's leaves will infest them, gradually spreading through the entire tree. 100% infested leaves can be harvested for string, but do not drop saplings."
        );
        english.add(
            "info.exdeorum.sieve",
            "Sieves are used to sift for items from soft blocks like gravel and dirt. A mesh is required to use the sieve. Meshes can be enchanted with Fortune and Efficiency. Sieves in a 5x5 area can be used simultaneously."
        );
        english.add(
            "info.exdeorum.sieve_mesh",
            "Meshes are used in sieves. Different meshes yield different drops. Meshes can be enchanted with Fortune and Efficiency to increase likelihood of drops and sifting speed, respectively."
        );
        english.add(
            "info.exdeorum.watering_can",
            "Watering cans speed up crop growth, tree growth, and grass spreading, among other things. They can be filled with water from barrels and wooden crucibles. Golden and above watering cans do not need to be refilled once full. Diamond watering cans water in a 3x3 area, and Netherite watering cans are usable by machinery."
        );
        english.add(
            "info.exdeorum.witch_water",
            "Witch water is obtained by putting water in a barrel on top of mycelium. More mycelium speeds up the process. A barrel with witch water will grow mushrooms on nearby mycelium. Witch water and lava can make a netherrack generator, similar to a cobblestone generator."
        );
        english.add("info.exdeorum.mycelium_spores", "Use on dirt to turn it into mycelium. Use on cow to turn it into mooshroom");
        english.add("info.exdeorum.grass_seeds", "Use on dirt to turn it into a grass block.");
        english.add("info.exdeorum.warped_nylium_spores", "Use on netherrack to turn it into a warped nylium block.");
        english.add("info.exdeorum.crimson_nylium_spores", "Use on netherrack to turn it into a crimson nylium block.");
        english.add(
            "info.exdeorum.sculk_core",
            "Use a sculk core on a Sculk Shrieker to enable it to spawn Wardens. Normally, Sculk Shriekers placed by players cannot spawn Wardens, so this item is useful for obtaining Sculk items in a SkyBlock world."
        );
        english.add(
            "info.exdeorum.mechanical_sieve",
            "The Mechanical Sieve is a machine that, when supplied with a mesh and Forge Energy (FE), will sift blocks without a player having to do it themselves. It also supports three different modes of redstone control. Since Ex Deorum does not provide a way to generate FE, you will need another mod to provide power."
        );
        english.add(
            "info.exdeorum.mechanical_hammer",
            "The Mechanical Hammer is a machine that, when supplied with Forge Energy (FE), will hammer blocks without a player having to do it themselves. It can operate without a hammer, but adding any hammer will double the speed, and efficiency enchantments on the hammer will further increase speed. It also supports three different modes of redstone control. Since Ex Deorum does not provide a way to generate FE, you will need another mod to provide power."
        );
        english.add("gui.exdeorum.category.barrel_compost", "Barrel Compost");
        english.add("gui.exdeorum.category.barrel_compost.volume", "Compost: %s");
        english.add("gui.exdeorum.category.barrel_mixing", "Barrel Mixing");
        english.add("gui.exdeorum.category.barrel_fluid_mixing", "Barrel Fluid Mixing");
        english.add("gui.exdeorum.category.barrel_fluid_mixing.contents_are_consumed", "Contents are consumed");
        english.add("gui.exdeorum.category.water_crucible", "Water Crucible");
        english.add("gui.exdeorum.category.lava_crucible", "Lava Crucible");
        english.add("gui.exdeorum.category.crucible_heat_source", "Crucible Heat Sources");
        english.add("gui.exdeorum.category.crucible_heat_source.multiplier", "Melt Rate: %sx");
        english.add("gui.exdeorum.category.hammer", "Hammer");
        english.add("gui.exdeorum.category.compressed_hammer", "Compressed Hammer");
        english.add("gui.exdeorum.category.crook", "Crook");
        english.add("gui.exdeorum.category.crook.requires_state", "Requires properties:");
        english.add("gui.exdeorum.category.sieve", "Sieve");
        english.add("gui.exdeorum.category.compressed_sieve", "Compressed Sieve");
        english.add("gui.exdeorum.category.sieve.chance", "Chance: %s%%");
        english.add("gui.exdeorum.category.sieve.average_output", "Avg. Output: %s");
        english.add("gui.exdeorum.category.sieve.min_output", "Min: %s");
        english.add("gui.exdeorum.category.sieve.max_output", "Max: %s");
        english.add("gui.exdeorum.category.sieve.by_hand_only", "Does not drop from Mechanical Sieve");
        english.add("emi.category.exdeorum.barrel_compost", "Barrel Compost");
        english.add("emi.category.exdeorum.barrel_mixing", "Barrel Mixing");
        english.add("emi.category.exdeorum.barrel_fluid_mixing", "Barrel Fluid Mixing");
        english.add("emi.category.exdeorum.lava_crucible", "Lava Crucible");
        english.add("emi.category.exdeorum.water_crucible", "Water Crucible");
        english.add("emi.category.exdeorum.crucible_heat_sources", "Crucible Heat Source");
        english.add("emi.category.exdeorum.sieve", "Sieve");
        english.add("emi.category.exdeorum.compressed_sieve", "Compressed Sieve");
        english.add("emi.category.exdeorum.hammer", "Hammer");
        english.add("emi.category.exdeorum.compressed_hammer", "Compressed Hammer");
        english.add("emi.category.exdeorum.crook", "Crook");
        english.add("exdeorum.container.mechanical_sieve", "Mechanical Sieve");
        english.add(TranslationKeys.REDSTONE_CONTROL_MODES[0], "Always");
        english.add(TranslationKeys.REDSTONE_CONTROL_MODES[1], "Unpowered");
        english.add(TranslationKeys.REDSTONE_CONTROL_MODES[2], "Powered");
        english.add("gui.exdeorum.redstone_control.label", "Redstone Mode");
        english.add("gui.exdeorum.redstone_control.mode", "Mode: ");
        english.add("exdeorum.container.mechanical_hammer", "Mechanical Hammer");
        english.add("subtitles.exdeorum.barrel.add_compost", "Added barrel compost");
        english.add("subtitles.exdeorum.barrel.compost_finish", "Barrel compost finished");
        english.add("subtitles.exdeorum.barrel.mixing_finish", "Barrel mixing finished");
        english.add("subtitles.exdeorum.barrel.fluid_transform", "Mechanical Hammer");
        english.add("subtitles.exdeorum.silk_worm.drop", "Mechanical Hammer");
        english.add("subtitles.exdeorum.silk_worm.infest", "Mechanical Hammer");
        english.add("subtitles.exdeorum.silk_worm.eat", "Mechanical Hammer");
        english.add("subtitles.exdeorum.grass_seeds.place", "Mechanical Hammer");
        english.add("subtitles.exdeorum.sculk_core.activate", "Mechanical Hammer");
        english.add("subtitles.exdeorum.watering_can.use", "Mechanical Hammer");
        english.add("subtitles.exdeorum.watering_can.stop", "Mechanical Hammer");
        english.add(DefaultMaterials.VEXING_ARCHWOOD_CRUCIBLE.getBlock(), "Vexing Archwood Crucible");
        english.add(DefaultMaterials.CASCADING_ARCHWOOD_CRUCIBLE.getBlock(), "Cascading Archwood Crucible");
        english.add(DefaultMaterials.BLAZING_ARCHWOOD_CRUCIBLE.getBlock(), "Blazing Archwood Crucible");
        english.add(DefaultMaterials.FLOURISHING_ARCHWOOD_CRUCIBLE.getBlock(), "Flourishing Archwood Crucible");
        english.add(DefaultMaterials.VEXING_ARCHWOOD_COMPRESSED_SIEVE.getBlock(), "Vexing Archwood Compressed Sieve");
        english.add(DefaultMaterials.CASCADING_ARCHWOOD_COMPRESSED_SIEVE.getBlock(), "Cascading Archwood Compressed Sieve");
        english.add(DefaultMaterials.BLAZING_ARCHWOOD_COMPRESSED_SIEVE.getBlock(), "Blazing Archwood Compressed Sieve");
        english.add(DefaultMaterials.FLOURISHING_ARCHWOOD_COMPRESSED_SIEVE.getBlock(), "Flourishing Archwood Compressed Sieve");
        english.add("config.jade.plugin_exdeorum.infested_leaves", "Infested Leaves");
        english.add("config.jade.plugin_exdeorum.barrel", "Barrel");
        english.add("config.jade.plugin_exdeorum.sieve", "Sieve");
        english.add("config.jade.plugin_exdeorum.crucible", "Crucible");
    }
}
