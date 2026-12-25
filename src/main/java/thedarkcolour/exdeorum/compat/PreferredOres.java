package thedarkcolour.exdeorum.compat;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.ForgeConfigSpec.ConfigValue;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;
import thedarkcolour.exdeorum.ExDeorum;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.tag.EItemTags;

public class PreferredOres {
    private static final Map<TagKey<Item>, Item> PREFERRED_ORE_ITEMS = new Object2ObjectOpenHashMap(15, 0.75F);

    private static void putPreferredOre(TagKey<Item> tag, ConfigValue<String> config, Item defaultOre) {
        Item item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation((String)config.get()));
        if (item == Items.f_41852_) {
            item = defaultOre;
            ExDeorum.LOGGER
                .debug("No preferred ore was set for tag {}. Using default choice {}", tag.f_203868_(), defaultOre.m_204114_().m_205785_().m_135782_());
        }

        PREFERRED_ORE_ITEMS.put(tag, item);
    }

    public static Item getPreferredOre(TagKey<Item> tag) {
        Item preferred = PREFERRED_ORE_ITEMS.get(tag);
        if (preferred != null && preferred != Items.f_41852_) {
            return preferred;
        } else {
            ArrayList<Holder<Item>> collection = Lists.newArrayList(BuiltInRegistries.f_257033_.m_206058_(tag));
            if (collection.isEmpty()) {
                return Items.f_41852_;
            } else {
                collection.sort(Comparator.comparing(holder -> BuiltInRegistries.f_257033_.m_7981_((Item)holder.get())));
                return (Item)collection.get(0).get();
            }
        }
    }

    public static Item getDefaultAluminumOre() {
        Item item = defaultItem("aluminum_ore", "alltheores", "immersiveengineering", "nature_arise");
        if (item == Items.f_41852_ && ModList.get().isLoaded("modern_industrialization")) {
            item = defaultItem("bauxite_ore", "modern_industrialization");
        }

        return item;
    }

    public static Item getDefaultCobaltOre() {
        return defaultItem("cobalt_ore", "tconstruct", "nuclearcraft");
    }

    public static Item getDefaultSilverOre() {
        return defaultItem("silver_ore", "alltheores", "thermal", "occultism", "railcraft", "factorium", "nuclearcraft", "immersiveengineering");
    }

    public static Item getDefaultLeadOre() {
        return defaultItem(
            "lead_ore", "alltheores", "gtceu", "modern_industrialization", "mekanism", "railcraft", "factorium", "nuclearcraft", "immersiveengineering"
        );
    }

    public static Item getDefaultPlatinumOre() {
        return defaultItem("platinum_ore", "alltheores", "gtceu", "modern_industrialization", "factorium", "nuclearcraft");
    }

    public static Item getDefaultNickelOre() {
        Item item = defaultItem("nickel_ore", "alltheores", "gtceu", "modern_industrialization", "thermal", "railcraft", "factorium", "immersiveengineering");
        if (item == Items.f_41852_ && ModList.get().isLoaded("immersiveengineering")) {
            item = defaultItem("ore_nickel", "immersiveengineering");
        }

        return item;
    }

    public static Item getDefaultUraniumOre() {
        Item item = defaultItem("uranium_ore", "alltheores", "modern_industrialization", "mekanism", "biggerreactors", "nuclearcraft", "immersiveengineering");
        if (item == Items.f_41852_ && ModList.get().isLoaded("bigreactors")) {
            item = defaultItem("yellorite_ore", "bigreactors");
        }

        return item;
    }

    public static Item getDefaultOsmiumOre() {
        return defaultItem("osmium_ore", "alltheores", "mekanism");
    }

    public static Item getDefaultTinOre() {
        return defaultItem(
            "tin_ore", "alltheores", "gtceu", "modern_industrialization", "thermal", "mekanism", "forestry", "railcraft", "factorium", "nuclearcraft"
        );
    }

    public static Item getDefaultZincOre() {
        return defaultItem("zinc_ore", "alltheores", "gtceu", "create", "railcraft", "factorium", "nuclearcraft");
    }

    public static Item getDefaultIridiumOre() {
        return defaultItem("iridium_ore", "alltheores", "modern_industrialization");
    }

    public static Item getDefaultThoriumOre() {
        return defaultItem("thorium_ore", "nuclearcraft");
    }

    public static Item getDefaultMagnesiumOre() {
        return defaultItem("magnesium_ore", "nuclearcraft");
    }

    public static Item getDefaultLithiumOre() {
        return defaultItem("lithium_ore", "nuclearcraft");
    }

    public static Item getDefaultBoronOre() {
        return defaultItem("boron_ore", "nuclearcraft");
    }

    private static Item defaultItem(String path, String... modIds) {
        String modId = getFirstAvailableModId(modIds);
        if (modId != null) {
            if (modId.equals("factorium")) {
                return (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(modId, "mat_" + path));
            } else {
                return modId.equals("immersiveengineering")
                    ? (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(modId, "ore_" + path.substring(0, path.length() - 4)))
                    : (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(modId, path));
            }
        } else {
            return Items.f_41852_;
        }
    }

    @Nullable
    private static String getFirstAvailableModId(String... modids) {
        for (String modid : modids) {
            if (ModList.get().isLoaded(modid)) {
                return modid;
            }
        }

        ExDeorum.LOGGER.debug("None of the specified mods were found: {}", Arrays.toString((Object[])modids));
        return null;
    }

    static {
        putPreferredOre(EItemTags.ORES_ALUMINUM, EConfig.COMMON.preferredAluminumOre, getDefaultAluminumOre());
        putPreferredOre(EItemTags.ORES_COBALT, EConfig.COMMON.preferredCobaltOre, getDefaultCobaltOre());
        putPreferredOre(EItemTags.ORES_SILVER, EConfig.COMMON.preferredSilverOre, getDefaultSilverOre());
        putPreferredOre(EItemTags.ORES_LEAD, EConfig.COMMON.preferredLeadOre, getDefaultLeadOre());
        putPreferredOre(EItemTags.ORES_PLATINUM, EConfig.COMMON.preferredPlatinumOre, getDefaultPlatinumOre());
        putPreferredOre(EItemTags.ORES_NICKEL, EConfig.COMMON.preferredNickelOre, getDefaultNickelOre());
        putPreferredOre(EItemTags.ORES_URANIUM, EConfig.COMMON.preferredUraniumOre, getDefaultUraniumOre());
        putPreferredOre(EItemTags.ORES_OSMIUM, EConfig.COMMON.preferredOsmiumOre, getDefaultOsmiumOre());
        putPreferredOre(EItemTags.ORES_TIN, EConfig.COMMON.preferredTinOre, getDefaultTinOre());
        putPreferredOre(EItemTags.ORES_ZINC, EConfig.COMMON.preferredZincOre, getDefaultZincOre());
        putPreferredOre(EItemTags.ORES_IRIDIUM, EConfig.COMMON.preferredIridiumOre, getDefaultIridiumOre());
        putPreferredOre(EItemTags.ORES_THORIUM, EConfig.COMMON.preferredThoriumOre, getDefaultThoriumOre());
        putPreferredOre(EItemTags.ORES_MAGNESIUM, EConfig.COMMON.preferredMagnesiumOre, getDefaultMagnesiumOre());
        putPreferredOre(EItemTags.ORES_LITHIUM, EConfig.COMMON.preferredLithiumOre, getDefaultLithiumOre());
        putPreferredOre(EItemTags.ORES_BORON, EConfig.COMMON.preferredBoronOre, getDefaultBoronOre());
    }
}
