package thedarkcolour.exdeorum.data;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.data.loading.DatagenModLoader;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCompatData {
    private static final Map<String, DeferredRegister<Item>> itemRegistries = new HashMap<>();
    private static final Map<String, DeferredRegister<Block>> blockRegistries = new HashMap<>();
    public static final RegistryObject<Item> GRAINS_OF_INFINITY = item("enderio", "grains_of_infinity");
    public static final RegistryObject<Item> YELLORIUM_DUST = item("biggerreactors", "yellorium_dust");
    public static final RegistryObject<Block> FIR_PLANKS = block("biomesoplenty", "fir_planks");
    public static final RegistryObject<Block> REDWOOD_PLANKS = block("biomesoplenty", "redwood_planks");
    public static final RegistryObject<Block> MAHOGANY_PLANKS = block("biomesoplenty", "mahogany_planks");
    public static final RegistryObject<Block> JACARANDA_PLANKS = block("biomesoplenty", "jacaranda_planks");
    public static final RegistryObject<Block> PALM_PLANKS = block("biomesoplenty", "palm_planks");
    public static final RegistryObject<Block> WILLOW_PLANKS = block("biomesoplenty", "willow_planks");
    public static final RegistryObject<Block> DEAD_PLANKS = block("biomesoplenty", "dead_planks");
    public static final RegistryObject<Block> MAGIC_PLANKS = block("biomesoplenty", "magic_planks");
    public static final RegistryObject<Block> UMBRAN_PLANKS = block("biomesoplenty", "umbran_planks");
    public static final RegistryObject<Block> HELLBARK_PLANKS = block("biomesoplenty", "hellbark_planks");
    public static final RegistryObject<Block> FIR_LOG = block("biomesoplenty", "fir_log");
    public static final RegistryObject<Block> REDWOOD_LOG = block("biomesoplenty", "redwood_log");
    public static final RegistryObject<Block> MAHOGANY_LOG = block("biomesoplenty", "mahogany_log");
    public static final RegistryObject<Block> JACARANDA_LOG = block("biomesoplenty", "jacaranda_log");
    public static final RegistryObject<Block> PALM_LOG = block("biomesoplenty", "palm_log");
    public static final RegistryObject<Block> WILLOW_LOG = block("biomesoplenty", "willow_log");
    public static final RegistryObject<Block> DEAD_LOG = block("biomesoplenty", "dead_log");
    public static final RegistryObject<Block> MAGIC_LOG = block("biomesoplenty", "magic_log");
    public static final RegistryObject<Block> UMBRAN_LOG = block("biomesoplenty", "umbran_log");
    public static final RegistryObject<Block> HELLBARK_LOG = block("biomesoplenty", "hellbark_log");
    public static final RegistryObject<Item> FIR_PLANKS_ITEM = item("biomesoplenty", "fir_planks");
    public static final RegistryObject<Item> REDWOOD_PLANKS_ITEM = item("biomesoplenty", "redwood_planks");
    public static final RegistryObject<Item> MAHOGANY_PLANKS_ITEM = item("biomesoplenty", "mahogany_planks");
    public static final RegistryObject<Item> JACARANDA_PLANKS_ITEM = item("biomesoplenty", "jacaranda_planks");
    public static final RegistryObject<Item> PALM_PLANKS_ITEM = item("biomesoplenty", "palm_planks");
    public static final RegistryObject<Item> WILLOW_PLANKS_ITEM = item("biomesoplenty", "willow_planks");
    public static final RegistryObject<Item> DEAD_PLANKS_ITEM = item("biomesoplenty", "dead_planks");
    public static final RegistryObject<Item> MAGIC_PLANKS_ITEM = item("biomesoplenty", "magic_planks");
    public static final RegistryObject<Item> UMBRAN_PLANKS_ITEM = item("biomesoplenty", "umbran_planks");
    public static final RegistryObject<Item> HELLBARK_PLANKS_ITEM = item("biomesoplenty", "hellbark_planks");
    public static final RegistryObject<Item> FIR_SLAB = item("biomesoplenty", "fir_slab");
    public static final RegistryObject<Item> REDWOOD_SLAB = item("biomesoplenty", "redwood_slab");
    public static final RegistryObject<Item> MAHOGANY_SLAB = item("biomesoplenty", "mahogany_slab");
    public static final RegistryObject<Item> JACARANDA_SLAB = item("biomesoplenty", "jacaranda_slab");
    public static final RegistryObject<Item> PALM_SLAB = item("biomesoplenty", "palm_slab");
    public static final RegistryObject<Item> WILLOW_SLAB = item("biomesoplenty", "willow_slab");
    public static final RegistryObject<Item> DEAD_SLAB = item("biomesoplenty", "dead_slab");
    public static final RegistryObject<Item> MAGIC_SLAB = item("biomesoplenty", "magic_slab");
    public static final RegistryObject<Item> UMBRAN_SLAB = item("biomesoplenty", "umbran_slab");
    public static final RegistryObject<Item> HELLBARK_SLAB = item("biomesoplenty", "hellbark_slab");
    public static final RegistryObject<Item> FIR_LOG_ITEM = item("biomesoplenty", "fir_log");
    public static final RegistryObject<Item> REDWOOD_LOG_ITEM = item("biomesoplenty", "redwood_log");
    public static final RegistryObject<Item> MAHOGANY_LOG_ITEM = item("biomesoplenty", "mahogany_log");
    public static final RegistryObject<Item> JACARANDA_LOG_ITEM = item("biomesoplenty", "jacaranda_log");
    public static final RegistryObject<Item> PALM_LOG_ITEM = item("biomesoplenty", "palm_log");
    public static final RegistryObject<Item> WILLOW_LOG_ITEM = item("biomesoplenty", "willow_log");
    public static final RegistryObject<Item> DEAD_LOG_ITEM = item("biomesoplenty", "dead_log");
    public static final RegistryObject<Item> MAGIC_LOG_ITEM = item("biomesoplenty", "magic_log");
    public static final RegistryObject<Item> UMBRAN_LOG_ITEM = item("biomesoplenty", "umbran_log");
    public static final RegistryObject<Item> HELLBARK_LOG_ITEM = item("biomesoplenty", "hellbark_log");
    public static final RegistryObject<Item> ORIGIN_SAPLING = item("biomesoplenty", "origin_sapling");
    public static final RegistryObject<Item> FLOWERING_OAK_SAPLING = item("biomesoplenty", "flowering_oak_sapling");
    public static final RegistryObject<Item> SNOWBLOSSOM_SAPLING = item("biomesoplenty", "snowblossom_sapling");
    public static final RegistryObject<Item> RAINBOW_BIRCH_SAPLING = item("biomesoplenty", "rainbow_birch_sapling");
    public static final RegistryObject<Item> YELLOW_AUTUMN_SAPLING = item("biomesoplenty", "yellow_autumn_sapling");
    public static final RegistryObject<Item> ORANGE_AUTUMN_SAPLING = item("biomesoplenty", "orange_autumn_sapling");
    public static final RegistryObject<Item> MAPLE_SAPLING = item("biomesoplenty", "maple_sapling");
    public static final RegistryObject<Item> FIR_SAPLING = item("biomesoplenty", "fir_sapling");
    public static final RegistryObject<Item> REDWOOD_SAPLING = item("biomesoplenty", "redwood_sapling");
    public static final RegistryObject<Item> MAHOGANY_SAPLING = item("biomesoplenty", "mahogany_sapling");
    public static final RegistryObject<Item> JACARANDA_SAPLING = item("biomesoplenty", "jacaranda_sapling");
    public static final RegistryObject<Item> PALM_SAPLING = item("biomesoplenty", "palm_sapling");
    public static final RegistryObject<Item> WILLOW_SAPLING = item("biomesoplenty", "willow_sapling");
    public static final RegistryObject<Item> DEAD_SAPLING = item("biomesoplenty", "dead_sapling");
    public static final RegistryObject<Item> MAGIC_SAPLING = item("biomesoplenty", "magic_sapling");
    public static final RegistryObject<Item> UMBRAN_SAPLING = item("biomesoplenty", "umbran_sapling");
    public static final RegistryObject<Item> HELLBARK_SAPLING = item("biomesoplenty", "hellbark_sapling");
    public static final RegistryObject<Item> CERTUS_QUARTZ_CRYSTAL = item("ae2", "certus_quartz_crystal");
    public static final RegistryObject<Item> CHARGED_CERTUS_QUARTZ_CRYSTAL = item("ae2", "charged_certus_quartz_crystal");
    public static final RegistryObject<Item> CERTUS_QUARTZ_DUST = item("ae2", "certus_quartz_dust");
    public static final RegistryObject<Item> SKY_STONE_DUST = item("ae2", "sky_dust");
    public static final RegistryObject<Block> CASCADING_ARCHWOOD_LOG = block("ars_nouveau", "blue_archwood_log");
    public static final RegistryObject<Block> BLAZING_ARCHWOOD_LOG = block("ars_nouveau", "red_archwood_log");
    public static final RegistryObject<Block> VEXING_ARCHWOOD_LOG = block("ars_nouveau", "purple_archwood_log");
    public static final RegistryObject<Block> FLOURISHING_ARCHWOOD_LOG = block("ars_nouveau", "green_archwood_log");
    public static final RegistryObject<Block> ARCHWOOD_PLANKS = block("ars_nouveau", "archwood_planks");
    public static final RegistryObject<Item> BLUE_ARCHWOOD_SAPLING = item("ars_nouveau", "blue_archwood_sapling");
    public static final RegistryObject<Item> RED_ARCHWOOD_SAPLING = item("ars_nouveau", "red_archwood_sapling");
    public static final RegistryObject<Item> PURPLE_ARCHWOOD_SAPLING = item("ars_nouveau", "purple_archwood_sapling");
    public static final RegistryObject<Item> GREEN_ARCHWOOD_SAPLING = item("ars_nouveau", "green_archwood_sapling");
    public static final RegistryObject<Item> SOURCEBERRY = item("ars_nouveau", "sourceberry_bush");
    public static final RegistryObject<Item> CASCADING_ARCHWOOD_LOG_ITEM = item("ars_nouveau", "blue_archwood_log");
    public static final RegistryObject<Item> BLAZING_ARCHWOOD_LOG_ITEM = item("ars_nouveau", "red_archwood_log");
    public static final RegistryObject<Item> VEXING_ARCHWOOD_LOG_ITEM = item("ars_nouveau", "purple_archwood_log");
    public static final RegistryObject<Item> FLOURISHING_ARCHWOOD_LOG_ITEM = item("ars_nouveau", "green_archwood_log");
    public static final RegistryObject<Item> ARCHWOOD_SLAB = item("ars_nouveau", "archwood_slab");
    public static final RegistryObject<Item> ARCHWOOD_PLANKS_ITEM = item("ars_nouveau", "archwood_planks");
    public static final RegistryObject<Block> SKYROOT_PLANKS = block("aether", "skyroot_planks");
    public static final RegistryObject<Block> SKYROOT_LOG = block("aether", "skyroot_log");
    public static final RegistryObject<Block> GOLDEN_OAK_LOG = block("aether", "golden_oak_log");
    public static final RegistryObject<Item> SKYROOT_SLAB = item("aether", "skyroot_slab");
    public static final RegistryObject<Item> SKYROOT_PLANKS_ITEM = item("aether", "skyroot_planks");
    public static final RegistryObject<Item> GOLDEN_OAK_LOG_ITEM = item("aether", "golden_oak_log");
    public static final RegistryObject<Item> SKYROOT_LOG_ITEM = item("aether", "skyroot_log");
    public static final RegistryObject<Block> BLUEBRIGHT_PLANKS = block("blue_skies", "bluebright_planks");
    public static final RegistryObject<Block> STARLIT_PLANKS = block("blue_skies", "starlit_planks");
    public static final RegistryObject<Block> FROSTBRIGHT_PLANKS = block("blue_skies", "frostbright_planks");
    public static final RegistryObject<Block> COMET_PLANKS = block("blue_skies", "comet_planks");
    public static final RegistryObject<Block> LUNAR_PLANKS = block("blue_skies", "lunar_planks");
    public static final RegistryObject<Block> DUSK_PLANKS = block("blue_skies", "dusk_planks");
    public static final RegistryObject<Block> MAPLE_PLANKS = block("blue_skies", "maple_planks");
    public static final RegistryObject<Block> CRYSTALLIZED_PLANKS = block("blue_skies", "crystallized_planks");
    public static final RegistryObject<Block> BLUEBRIGHT_LOG = block("blue_skies", "bluebright_log");
    public static final RegistryObject<Block> STARLIT_LOG = block("blue_skies", "starlit_log");
    public static final RegistryObject<Block> FROSTBRIGHT_LOG = block("blue_skies", "frostbright_log");
    public static final RegistryObject<Block> COMET_LOG = block("blue_skies", "comet_log");
    public static final RegistryObject<Block> LUNAR_LOG = block("blue_skies", "lunar_log");
    public static final RegistryObject<Block> DUSK_LOG = block("blue_skies", "dusk_log");
    public static final RegistryObject<Block> MAPLE_LOG = block("blue_skies", "maple_log");
    public static final RegistryObject<Block> CRYSTALLIZED_LOG = block("blue_skies", "crystallized_log");
    public static final RegistryObject<Item> BLUEBRIGHT_PLANKS_ITEM = item("blue_skies", "bluebright_planks");
    public static final RegistryObject<Item> STARLIT_PLANKS_ITEM = item("blue_skies", "starlit_planks");
    public static final RegistryObject<Item> FROSTBRIGHT_PLANKS_ITEM = item("blue_skies", "frostbright_planks");
    public static final RegistryObject<Item> COMET_PLANKS_ITEM = item("blue_skies", "comet_planks");
    public static final RegistryObject<Item> LUNAR_PLANKS_ITEM = item("blue_skies", "lunar_planks");
    public static final RegistryObject<Item> DUSK_PLANKS_ITEM = item("blue_skies", "dusk_planks");
    public static final RegistryObject<Item> MAPLE_PLANKS_ITEM = item("blue_skies", "maple_planks");
    public static final RegistryObject<Item> CRYSTALLIZED_PLANKS_ITEM = item("blue_skies", "crystallized_planks");
    public static final RegistryObject<Item> BLUEBRIGHT_SLAB = item("blue_skies", "bluebright_slab");
    public static final RegistryObject<Item> STARLIT_SLAB = item("blue_skies", "starlit_slab");
    public static final RegistryObject<Item> FROSTBRIGHT_SLAB = item("blue_skies", "frostbright_slab");
    public static final RegistryObject<Item> COMET_SLAB = item("blue_skies", "comet_slab");
    public static final RegistryObject<Item> LUNAR_SLAB = item("blue_skies", "lunar_slab");
    public static final RegistryObject<Item> DUSK_SLAB = item("blue_skies", "dusk_slab");
    public static final RegistryObject<Item> MAPLE_SLAB = item("blue_skies", "maple_slab");
    public static final RegistryObject<Item> CRYSTALLIZED_SLAB = item("blue_skies", "crystallized_slab");
    public static final RegistryObject<Item> BLUEBRIGHT_LOG_ITEM = item("blue_skies", "bluebright_log");
    public static final RegistryObject<Item> STARLIT_LOG_ITEM = item("blue_skies", "starlit_log");
    public static final RegistryObject<Item> FROSTBRIGHT_LOG_ITEM = item("blue_skies", "frostbright_log");
    public static final RegistryObject<Item> COMET_LOG_ITEM = item("blue_skies", "comet_log");
    public static final RegistryObject<Item> LUNAR_LOG_ITEM = item("blue_skies", "lunar_log");
    public static final RegistryObject<Item> DUSK_LOG_ITEM = item("blue_skies", "dusk_log");
    public static final RegistryObject<Item> MAPLE_LOG_ITEM = item("blue_skies", "maple_log");
    public static final RegistryObject<Item> CRYSTALLIZED_LOG_ITEM = item("blue_skies", "crystallized_log");
    public static final ResourceLocation[] PAMS_CROPS;

    private static RegistryObject<Item> item(String modid, String name) {
        if (DatagenModLoader.isRunningDataGen()) {
            DeferredRegister<Item> registry = itemRegistries.computeIfAbsent(modid, key -> DeferredRegister.create(Registries.f_256913_, key));
            return registry.register(name, () -> new Item(new Properties()));
        } else {
            return null;
        }
    }

    private static RegistryObject<Block> block(String modid, String name) {
        if (DatagenModLoader.isRunningDataGen()) {
            DeferredRegister<Block> registry = blockRegistries.computeIfAbsent(modid, key -> DeferredRegister.create(Registries.f_256747_, key));
            return registry.register(name, () -> new Block(net.minecraft.world.level.block.state.BlockBehaviour.Properties.m_284310_()));
        } else {
            return null;
        }
    }

    public static void registerModData() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        for (DeferredRegister<Item> registry : itemRegistries.values()) {
            registry.register(modBus);
        }

        for (DeferredRegister<Block> registry : blockRegistries.values()) {
            registry.register(modBus);
        }
    }

    static {
        String[] names = new String[]{
            "pamagavecrop",
            "pamamaranthcrop",
            "pamarrowrootcrop",
            "pamartichokecrop",
            "pamasparaguscrop",
            "pambarleycrop",
            "pambeancrop",
            "pambellpeppercrop",
            "pamblackberrycrop",
            "pamblueberrycrop",
            "pambroccolicrop",
            "pambrusselsproutcrop",
            "pamcabbagecrop",
            "pamcactusfruitcrop",
            "pamcandleberrycrop",
            "pamcantaloupecrop",
            "pamcassavacrop",
            "pamcauliflowercrop",
            "pamcelerycrop",
            "pamchickpeacrop",
            "pamchilipeppercrop",
            "pamcoffeebeancrop",
            "pamcorncrop",
            "pamcottoncrop",
            "pamcranberrycrop",
            "pamcucumbercrop",
            "pameggplantcrop",
            "pamelderberrycrop",
            "pamflaxcrop",
            "pamgarliccrop",
            "pamgingercrop",
            "pamgrapecrop",
            "pamgreengrapecrop",
            "pamhuckleberrycrop",
            "pamjicamacrop",
            "pamjuniperberrycrop",
            "pamjutecrop",
            "pamkalecrop",
            "pamkenafcrop",
            "pamkiwicrop",
            "pamkohlrabicrop",
            "pamleekcrop",
            "pamlentilcrop",
            "pamlettucecrop",
            "pammilletcrop",
            "pammulberrycrop",
            "pammustardseedscrop",
            "pamoatscrop",
            "pamokracrop",
            "pamonioncrop",
            "pamparsnipcrop",
            "pampeanutcrop",
            "pampeascrop",
            "pampineapplecrop",
            "pamquinoacrop",
            "pamradishcrop",
            "pamraspberrycrop",
            "pamrhubarbcrop",
            "pamricecrop",
            "pamrutabagacrop",
            "pamryecrop",
            "pamscallioncrop",
            "pamsesameseedscrop",
            "pamsisalcrop",
            "pamsoybeancrop",
            "pamspiceleafcrop",
            "pamspinachcrop",
            "pamstrawberrycrop",
            "pamsweetpotatocrop",
            "pamtarocrop",
            "pamtealeafcrop",
            "pamtomatillocrop",
            "pamtomatocrop",
            "pamturnipcrop",
            "pamwaterchestnutcrop",
            "pamwhitemushroomcrop",
            "pamwintersquashcrop",
            "pamzucchinicrop"
        };
        PAMS_CROPS = new ResourceLocation[names.length];
        int i = 0;

        for (int namesLength = names.length; i < namesLength; i++) {
            PAMS_CROPS[i] = new ResourceLocation("pamhc2crops", names[i]);
        }
    }
}
