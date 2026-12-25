package thedarkcolour.exdeorum.material;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

public class DefaultMaterials {
    public static final MaterialRegistry<BarrelMaterial> BARRELS = new MaterialRegistry<>("barrel");
    public static final MaterialRegistry<SieveMaterial> SIEVES = new MaterialRegistry<>("sieve");
    public static final MaterialRegistry<CompressedSieveMaterial> COMPRESSED_SIEVES = new MaterialRegistry<>("compressed_sieve");
    public static final MaterialRegistry<LavaCrucibleMaterial> LAVA_CRUCIBLES = new MaterialRegistry<>("lava_crucible", "crucible");
    public static final MaterialRegistry<WaterCrucibleMaterial> WATER_CRUCIBLES = new MaterialRegistry<>("water_crucible", "crucible");
    public static final BarrelMaterial OAK_BARREL = addDefaultWoodBarrel("oak", SoundType.f_56736_, false, MapColor.f_283825_, "exdeorum");
    public static final BarrelMaterial SPRUCE_BARREL = addDefaultWoodBarrel("spruce", SoundType.f_56736_, false, MapColor.f_283819_, "exdeorum");
    public static final BarrelMaterial BIRCH_BARREL = addDefaultWoodBarrel("birch", SoundType.f_56736_, false, MapColor.f_283761_, "exdeorum");
    public static final BarrelMaterial JUNGLE_BARREL = addDefaultWoodBarrel("jungle", SoundType.f_56736_, false, MapColor.f_283762_, "exdeorum");
    public static final BarrelMaterial ACACIA_BARREL = addDefaultWoodBarrel("acacia", SoundType.f_56736_, false, MapColor.f_283750_, "exdeorum");
    public static final BarrelMaterial DARK_OAK_BARREL = addDefaultWoodBarrel("dark_oak", SoundType.f_56736_, false, MapColor.f_283748_, "exdeorum");
    public static final BarrelMaterial MANGROVE_BARREL = addDefaultWoodBarrel("mangrove", SoundType.f_56736_, false, MapColor.f_283913_, "exdeorum");
    public static final BarrelMaterial CHERRY_BARREL = addDefaultWoodBarrel("cherry", SoundType.f_271497_, false, MapColor.f_283919_, "exdeorum");
    public static final BarrelMaterial BAMBOO_BARREL = addDefaultWoodBarrel("bamboo", SoundType.f_243772_, false, MapColor.f_283832_, "exdeorum");
    public static final BarrelMaterial CRIMSON_BARREL = addDefaultWoodBarrel("crimson", SoundType.f_244244_, true, MapColor.f_283804_, "exdeorum");
    public static final BarrelMaterial WARPED_BARREL = addDefaultWoodBarrel("warped", SoundType.f_244244_, true, MapColor.f_283749_, "exdeorum");
    public static final BarrelMaterial STONE_BARREL = addDefaultBarrel("stone", SoundType.f_56742_, 4.0F, true, true, MapColor.f_283947_, "exdeorum", false);
    public static final BarrelMaterial FIR_BARREL = addDefaultWoodBarrel("fir", SoundType.f_56736_, false, MapColor.f_283919_, "biomesoplenty");
    public static final BarrelMaterial REDWOOD_BARREL = addDefaultWoodBarrel("redwood", SoundType.f_56736_, false, MapColor.f_283895_, "biomesoplenty");
    public static final BarrelMaterial MAHOGANY_BARREL = addDefaultWoodBarrel("mahogany", SoundType.f_56736_, false, MapColor.f_283870_, "biomesoplenty");
    public static final BarrelMaterial JACARANDA_BARREL = addDefaultWoodBarrel("jacaranda", SoundType.f_56736_, false, MapColor.f_283942_, "biomesoplenty");
    public static final BarrelMaterial PALM_BARREL = addDefaultWoodBarrel("palm", SoundType.f_56736_, false, MapColor.f_283843_, "biomesoplenty");
    public static final BarrelMaterial WILLOW_BARREL = addDefaultWoodBarrel("willow", SoundType.f_56736_, false, MapColor.f_283778_, "biomesoplenty");
    public static final BarrelMaterial DEAD_BARREL = addDefaultWoodBarrel("dead", SoundType.f_56736_, false, MapColor.f_283947_, "biomesoplenty");
    public static final BarrelMaterial MAGIC_BARREL = addDefaultWoodBarrel("magic", SoundType.f_56736_, false, MapColor.f_283743_, "biomesoplenty");
    public static final BarrelMaterial UMBRAN_BARREL = addDefaultWoodBarrel("umbran", SoundType.f_56736_, false, MapColor.f_283908_, "biomesoplenty");
    public static final BarrelMaterial HELLBARK_BARREL = addDefaultWoodBarrel("hellbark", SoundType.f_56736_, true, MapColor.f_283861_, "biomesoplenty");
    public static final BarrelMaterial ARCHWOOD_BARREL = addDefaultWoodBarrel("archwood", SoundType.f_56736_, false, MapColor.f_283818_, "ars_nouveau");
    public static final BarrelMaterial SKYROOT_BARREL = addDefaultWoodBarrel("skyroot", SoundType.f_56736_, false, MapColor.f_283825_, "aether");
    public static final BarrelMaterial BLUEBRIGHT_BARREL = addDefaultWoodBarrel("bluebright", SoundType.f_56736_, false, MapColor.f_283825_, "blue_skies");
    public static final BarrelMaterial STARLIT_BARREL = addDefaultWoodBarrel("starlit", SoundType.f_56736_, false, MapColor.f_283825_, "blue_skies");
    public static final BarrelMaterial FROSTBRIGHT_BARREL = addDefaultWoodBarrel("frostbright", SoundType.f_56736_, false, MapColor.f_283825_, "blue_skies");
    public static final BarrelMaterial COMET_BARREL = addDefaultWoodBarrel("comet", SoundType.f_56736_, false, MapColor.f_283825_, "blue_skies");
    public static final BarrelMaterial LUNAR_BARREL = addDefaultWoodBarrel("lunar", SoundType.f_56736_, false, MapColor.f_283825_, "blue_skies");
    public static final BarrelMaterial DUSK_BARREL = addDefaultWoodBarrel("dusk", SoundType.f_56736_, false, MapColor.f_283825_, "blue_skies");
    public static final BarrelMaterial MAPLE_BARREL = addDefaultWoodBarrel("maple", SoundType.f_56736_, false, MapColor.f_283825_, "blue_skies");
    public static final BarrelMaterial CRYSTALLIZED_BARREL = addDefaultBarrel(
        "crystallized", SoundType.f_56744_, 4.0F, true, true, MapColor.f_283919_, "blue_skies", true
    );
    public static final SieveMaterial OAK_SIEVE = addDefaultSieve("oak", SoundType.f_56736_, "exdeorum");
    public static final SieveMaterial SPRUCE_SIEVE = addDefaultSieve("spruce", SoundType.f_56736_, "exdeorum");
    public static final SieveMaterial BIRCH_SIEVE = addDefaultSieve("birch", SoundType.f_56736_, "exdeorum");
    public static final SieveMaterial JUNGLE_SIEVE = addDefaultSieve("jungle", SoundType.f_56736_, "exdeorum");
    public static final SieveMaterial ACACIA_SIEVE = addDefaultSieve("acacia", SoundType.f_56736_, "exdeorum");
    public static final SieveMaterial DARK_OAK_SIEVE = addDefaultSieve("dark_oak", SoundType.f_56736_, "exdeorum");
    public static final SieveMaterial MANGROVE_SIEVE = addDefaultSieve("mangrove", SoundType.f_56736_, "exdeorum");
    public static final SieveMaterial CHERRY_SIEVE = addDefaultSieve("cherry", SoundType.f_271497_, "exdeorum");
    public static final SieveMaterial BAMBOO_SIEVE = addDefaultSieve("bamboo", SoundType.f_243772_, "exdeorum");
    public static final SieveMaterial CRIMSON_SIEVE = addDefaultSieve("crimson", SoundType.f_244244_, "exdeorum");
    public static final SieveMaterial WARPED_SIEVE = addDefaultSieve("warped", SoundType.f_244244_, "exdeorum");
    public static final SieveMaterial FIR_SIEVE = addDefaultSieve("fir", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial REDWOOD_SIEVE = addDefaultSieve("redwood", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial MAHOGANY_SIEVE = addDefaultSieve("mahogany", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial JACARANDA_SIEVE = addDefaultSieve("jacaranda", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial PALM_SIEVE = addDefaultSieve("palm", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial WILLOW_SIEVE = addDefaultSieve("willow", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial DEAD_SIEVE = addDefaultSieve("dead", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial MAGIC_SIEVE = addDefaultSieve("magic", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial UMBRAN_SIEVE = addDefaultSieve("umbran", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial HELLBARK_SIEVE = addDefaultSieve("hellbark", SoundType.f_56736_, "biomesoplenty");
    public static final SieveMaterial ARCHWOOD_SIEVE = addDefaultSieve("archwood", SoundType.f_56736_, "ars_nouveau");
    public static final SieveMaterial SKYROOT_SIEVE = addDefaultSieve("skyroot", SoundType.f_56736_, "aether");
    public static final SieveMaterial BLUEBRIGHT_SIEVE = addDefaultSieve("bluebright", SoundType.f_56736_, "blue_skies");
    public static final SieveMaterial STARLIT_SIEVE = addDefaultSieve("starlit", SoundType.f_56736_, "blue_skies");
    public static final SieveMaterial FROSTBRIGHT_SIEVE = addDefaultSieve("frostbright", SoundType.f_56736_, "blue_skies");
    public static final SieveMaterial COMET_SIEVE = addDefaultSieve("comet", SoundType.f_56736_, "blue_skies");
    public static final SieveMaterial LUNAR_SIEVE = addDefaultSieve("lunar", SoundType.f_56736_, "blue_skies");
    public static final SieveMaterial DUSK_SIEVE = addDefaultSieve("dusk", SoundType.f_56736_, "blue_skies");
    public static final SieveMaterial MAPLE_SIEVE = addDefaultSieve("maple", SoundType.f_56736_, "blue_skies");
    public static final SieveMaterial CRYSTALLIZED_SIEVE = addDefaultSieve("crystallized", SoundType.f_56744_, true, "blue_skies");
    public static final CompressedSieveMaterial OAK_COMPRESSED_SIEVE = addDefaultCompressedSieve("oak", SoundType.f_56736_, "exdeorum");
    public static final CompressedSieveMaterial SPRUCE_COMPRESSED_SIEVE = addDefaultCompressedSieve("spruce", SoundType.f_56736_, "exdeorum");
    public static final CompressedSieveMaterial BIRCH_COMPRESSED_SIEVE = addDefaultCompressedSieve("birch", SoundType.f_56736_, "exdeorum");
    public static final CompressedSieveMaterial JUNGLE_COMPRESSED_SIEVE = addDefaultCompressedSieve("jungle", SoundType.f_56736_, "exdeorum");
    public static final CompressedSieveMaterial ACACIA_COMPRESSED_SIEVE = addDefaultCompressedSieve("acacia", SoundType.f_56736_, "exdeorum");
    public static final CompressedSieveMaterial DARK_OAK_COMPRESSED_SIEVE = addDefaultCompressedSieve("dark_oak", SoundType.f_56736_, "exdeorum");
    public static final CompressedSieveMaterial MANGROVE_COMPRESSED_SIEVE = addDefaultCompressedSieve("mangrove", SoundType.f_56736_, "exdeorum");
    public static final CompressedSieveMaterial CHERRY_COMPRESSED_SIEVE = addDefaultCompressedSieve("cherry", SoundType.f_271497_, "exdeorum");
    public static final CompressedSieveMaterial BAMBOO_COMPRESSED_SIEVE = addDefaultCompressedSieve("bamboo", SoundType.f_243772_, "exdeorum");
    public static final CompressedSieveMaterial WARPED_COMPRESSED_SIEVE = addDefaultCompressedSieve("warped", SoundType.f_244244_, "exdeorum");
    public static final CompressedSieveMaterial CRIMSON_COMPRESSED_SIEVE = addDefaultCompressedSieve("crimson", SoundType.f_244244_, "exdeorum");
    public static final CompressedSieveMaterial FIR_COMPRESSED_SIEVE = addDefaultCompressedSieve("fir", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial REDWOOD_COMPRESSED_SIEVE = addDefaultCompressedSieve("redwood", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial MAHOGANY_COMPRESSED_SIEVE = addDefaultCompressedSieve("mahogany", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial JACARANDA_COMPRESSED_SIEVE = addDefaultCompressedSieve("jacaranda", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial PALM_COMPRESSED_SIEVE = addDefaultCompressedSieve("palm", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial WILLOW_COMPRESSED_SIEVE = addDefaultCompressedSieve("willow", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial DEAD_COMPRESSED_SIEVE = addDefaultCompressedSieve("dead", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial MAGIC_COMPRESSED_SIEVE = addDefaultCompressedSieve("magic", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial UMBRAN_COMPRESSED_SIEVE = addDefaultCompressedSieve("umbran", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial HELLBARK_COMPRESSED_SIEVE = addDefaultCompressedSieve("hellbark", SoundType.f_56736_, "biomesoplenty");
    public static final CompressedSieveMaterial CASCADING_ARCHWOOD_COMPRESSED_SIEVE = addDefaultCompressedSieve(
        "blue_archwood", SoundType.f_56736_, "ars_nouveau"
    );
    public static final CompressedSieveMaterial BLAZING_ARCHWOOD_COMPRESSED_SIEVE = addDefaultCompressedSieve("red_archwood", SoundType.f_56736_, "ars_nouveau");
    public static final CompressedSieveMaterial VEXING_ARCHWOOD_COMPRESSED_SIEVE = addDefaultCompressedSieve(
        "purple_archwood", SoundType.f_56736_, "ars_nouveau"
    );
    public static final CompressedSieveMaterial FLOURISHING_ARCHWOOD_COMPRESSED_SIEVE = addDefaultCompressedSieve(
        "green_archwood", SoundType.f_56736_, "ars_nouveau"
    );
    public static final CompressedSieveMaterial SKYROOT_COMPRESSED_SIEVE = addDefaultCompressedSieve("skyroot", SoundType.f_56736_, "aether");
    public static final CompressedSieveMaterial GOLDEN_OAK_COMPRESSED_SIEVE = addDefaultCompressedSieve("golden_oak", SoundType.f_56736_, "aether");
    public static final CompressedSieveMaterial BLUEBRIGHT_COMPRESSED_SIEVE = addDefaultCompressedSieve("bluebright", SoundType.f_56736_, "blue_skies");
    public static final CompressedSieveMaterial STARLIT_COMPRESSED_SIEVE = addDefaultCompressedSieve("starlit", SoundType.f_56736_, "blue_skies");
    public static final CompressedSieveMaterial FROSTBRIGHT_COMPRESSED_SIEVE = addDefaultCompressedSieve("frostbright", SoundType.f_56736_, "blue_skies");
    public static final CompressedSieveMaterial COMET_COMPRESSED_SIEVE = addDefaultCompressedSieve("comet", SoundType.f_56736_, "blue_skies");
    public static final CompressedSieveMaterial LUNAR_COMPRESSED_SIEVE = addDefaultCompressedSieve("lunar", SoundType.f_56736_, "blue_skies");
    public static final CompressedSieveMaterial DUSK_COMPRESSED_SIEVE = addDefaultCompressedSieve("dusk", SoundType.f_56736_, "blue_skies");
    public static final CompressedSieveMaterial MAPLE_COMPRESSED_SIEVE = addDefaultCompressedSieve("maple", SoundType.f_56736_, "blue_skies");
    public static final CompressedSieveMaterial CRYSTALLIZED_COMPRESSED_SIEVE = addDefaultCompressedSieve(
        "crystallized", SoundType.f_56736_, true, "blue_skies"
    );
    public static final LavaCrucibleMaterial PORCELAIN_CRUCIBLE = addDefaultLavaCrucible(
        "porcelain", SoundType.f_56742_, 2.0F, false, MapColor.f_283919_, "exdeorum", false
    );
    public static final LavaCrucibleMaterial WARPED_CRUCIBLE = addDefaultLavaCrucible(
        "warped", SoundType.f_56763_, 1.5F, false, MapColor.f_283804_, "exdeorum", false
    );
    public static final LavaCrucibleMaterial CRIMSON_CRUCIBLE = addDefaultLavaCrucible(
        "crimson", SoundType.f_56763_, 1.5F, false, MapColor.f_283749_, "exdeorum", false
    );
    public static final LavaCrucibleMaterial HELLBARK_CRUCIBLE = addDefaultLavaCrucible(
        "hellbark", SoundType.f_56736_, 1.5F, false, MapColor.f_283779_, "biomesoplenty", false
    );
    public static final LavaCrucibleMaterial CRYSTALLIZED_CRUCIBLE = addDefaultLavaCrucible(
        "crystallized", SoundType.f_56744_, 2.0F, true, MapColor.f_283919_, "blue_skies", true
    );
    public static final WaterCrucibleMaterial OAK_CRUCIBLE = addDefaultWaterCrucible("oak", SoundType.f_56736_, MapColor.f_283825_, "exdeorum");
    public static final WaterCrucibleMaterial SPRUCE_CRUCIBLE = addDefaultWaterCrucible("spruce", SoundType.f_56736_, MapColor.f_283819_, "exdeorum");
    public static final WaterCrucibleMaterial BIRCH_CRUCIBLE = addDefaultWaterCrucible("birch", SoundType.f_56736_, MapColor.f_283761_, "exdeorum");
    public static final WaterCrucibleMaterial JUNGLE_CRUCIBLE = addDefaultWaterCrucible("jungle", SoundType.f_56736_, MapColor.f_283762_, "exdeorum");
    public static final WaterCrucibleMaterial ACACIA_CRUCIBLE = addDefaultWaterCrucible("acacia", SoundType.f_56736_, MapColor.f_283750_, "exdeorum");
    public static final WaterCrucibleMaterial DARK_OAK_CRUCIBLE = addDefaultWaterCrucible("dark_oak", SoundType.f_56736_, MapColor.f_283748_, "exdeorum");
    public static final WaterCrucibleMaterial MANGROVE_CRUCIBLE = addDefaultWaterCrucible("mangrove", SoundType.f_56736_, MapColor.f_283913_, "exdeorum");
    public static final WaterCrucibleMaterial CHERRY_CRUCIBLE = addDefaultWaterCrucible("cherry", SoundType.f_271497_, MapColor.f_283919_, "exdeorum");
    public static final WaterCrucibleMaterial BAMBOO_CRUCIBLE = addDefaultWaterCrucible("bamboo", SoundType.f_243772_, MapColor.f_283832_, "exdeorum");
    public static final WaterCrucibleMaterial FIR_CRUCIBLE = addDefaultWaterCrucible("fir", SoundType.f_56736_, MapColor.f_283919_, "biomesoplenty");
    public static final WaterCrucibleMaterial REDWOOD_CRUCIBLE = addDefaultWaterCrucible("redwood", SoundType.f_56736_, MapColor.f_283895_, "biomesoplenty");
    public static final WaterCrucibleMaterial MAHOGANY_CRUCIBLE = addDefaultWaterCrucible("mahogany", SoundType.f_56736_, MapColor.f_283870_, "biomesoplenty");
    public static final WaterCrucibleMaterial JACARANDA_CRUCIBLE = addDefaultWaterCrucible("jacaranda", SoundType.f_56736_, MapColor.f_283942_, "biomesoplenty");
    public static final WaterCrucibleMaterial PALM_CRUCIBLE = addDefaultWaterCrucible("palm", SoundType.f_56736_, MapColor.f_283843_, "biomesoplenty");
    public static final WaterCrucibleMaterial WILLOW_CRUCIBLE = addDefaultWaterCrucible("willow", SoundType.f_56736_, MapColor.f_283778_, "biomesoplenty");
    public static final WaterCrucibleMaterial DEAD_CRUCIBLE = addDefaultWaterCrucible("dead", SoundType.f_56736_, MapColor.f_283947_, "biomesoplenty");
    public static final WaterCrucibleMaterial MAGIC_CRUCIBLE = addDefaultWaterCrucible("magic", SoundType.f_56736_, MapColor.f_283743_, "biomesoplenty");
    public static final WaterCrucibleMaterial UMBRAN_CRUCIBLE = addDefaultWaterCrucible("umbran", SoundType.f_56736_, MapColor.f_283908_, "biomesoplenty");
    public static final WaterCrucibleMaterial CASCADING_ARCHWOOD_CRUCIBLE = addDefaultWaterCrucible(
        "blue_archwood", SoundType.f_56736_, MapColor.f_283869_, "ars_nouveau"
    );
    public static final WaterCrucibleMaterial BLAZING_ARCHWOOD_CRUCIBLE = addDefaultWaterCrucible(
        "red_archwood", SoundType.f_56736_, MapColor.f_283913_, "ars_nouveau"
    );
    public static final WaterCrucibleMaterial VEXING_ARCHWOOD_CRUCIBLE = addDefaultWaterCrucible(
        "purple_archwood", SoundType.f_56736_, MapColor.f_283892_, "ars_nouveau"
    );
    public static final WaterCrucibleMaterial FLOURISHING_ARCHWOOD_CRUCIBLE = addDefaultWaterCrucible(
        "green_archwood", SoundType.f_56736_, MapColor.f_283784_, "ars_nouveau"
    );
    public static final WaterCrucibleMaterial SKYROOT_CRUCIBLE = addDefaultWaterCrucible("skyroot", SoundType.f_56736_, MapColor.f_283825_, "aether");
    public static final WaterCrucibleMaterial GOLDEN_OAK_CRUCIBLE = addDefaultWaterCrucible("golden_oak", SoundType.f_56736_, MapColor.f_283825_, "aether");
    public static final WaterCrucibleMaterial BLUEBRIGHT_CRUCIBLE = addDefaultWaterCrucible("bluebright", SoundType.f_56736_, MapColor.f_283825_, "blue_skies");
    public static final WaterCrucibleMaterial STARLIT_CRUCIBLE = addDefaultWaterCrucible("starlit", SoundType.f_56736_, MapColor.f_283825_, "blue_skies");
    public static final WaterCrucibleMaterial FROSTBRIGHT_CRUCIBLE = addDefaultWaterCrucible(
        "frostbright", SoundType.f_56736_, MapColor.f_283825_, "blue_skies"
    );
    public static final WaterCrucibleMaterial COMET_CRUCIBLE = addDefaultWaterCrucible("comet", SoundType.f_56736_, MapColor.f_283825_, "blue_skies");
    public static final WaterCrucibleMaterial LUNAR_CRUCIBLE = addDefaultWaterCrucible("lunar", SoundType.f_56736_, MapColor.f_283825_, "blue_skies");
    public static final WaterCrucibleMaterial DUSK_CRUCIBLE = addDefaultWaterCrucible("dusk", SoundType.f_56736_, MapColor.f_283825_, "blue_skies");
    public static final WaterCrucibleMaterial MAPLE_CRUCIBLE = addDefaultWaterCrucible("maple", SoundType.f_56736_, MapColor.f_283825_, "blue_skies");

    private static BarrelMaterial addDefaultWoodBarrel(String name, SoundType soundType, boolean fireproof, MapColor color, String requiredModId) {
        return addDefaultBarrel(name, soundType, 2.0F, false, fireproof, color, requiredModId, false);
    }

    private static BarrelMaterial addDefaultBarrel(
        String name,
        SoundType soundType,
        float strength,
        boolean needsCorrectTool,
        boolean fireproof,
        MapColor color,
        String requiredModId,
        boolean transparent
    ) {
        BarrelMaterial material = new BarrelMaterial(soundType, strength, needsCorrectTool, fireproof, color.f_283805_, requiredModId, transparent);
        BARRELS.register(name, material);
        return material;
    }

    private static SieveMaterial addDefaultSieve(String name, SoundType soundType, String requiredModId) {
        return addDefaultSieve(name, soundType, false, requiredModId);
    }

    private static SieveMaterial addDefaultSieve(String name, SoundType soundType, boolean needsCorrectTool, String requiredModID) {
        SieveMaterial material = new SieveMaterial(soundType, 2.0F, needsCorrectTool, requiredModID);
        SIEVES.register(name, material);
        return material;
    }

    private static CompressedSieveMaterial addDefaultCompressedSieve(String name, SoundType soundType, String requiredModID) {
        return addDefaultCompressedSieve(name, soundType, false, requiredModID);
    }

    private static CompressedSieveMaterial addDefaultCompressedSieve(String name, SoundType soundType, boolean needsCorrectTool, String requiredModId) {
        CompressedSieveMaterial material = new CompressedSieveMaterial(soundType, 2.0F, needsCorrectTool, requiredModId);
        COMPRESSED_SIEVES.register(name, material);
        return material;
    }

    private static LavaCrucibleMaterial addDefaultLavaCrucible(
        String name, SoundType soundType, float strength, boolean needsCorrectTool, MapColor color, String requiredModId, boolean transparent
    ) {
        LavaCrucibleMaterial material = new LavaCrucibleMaterial(soundType, strength, needsCorrectTool, color.f_283805_, requiredModId, transparent);
        LAVA_CRUCIBLES.register(name, material);
        return material;
    }

    private static WaterCrucibleMaterial addDefaultWaterCrucible(String name, SoundType soundType, MapColor color, String requiredModId) {
        WaterCrucibleMaterial material = new WaterCrucibleMaterial(soundType, 1.5F, false, color.f_283805_, requiredModId, false);
        WATER_CRUCIBLES.register(name, material);
        return material;
    }

    public static void registerMaterials() {
        BARRELS.search(BarrelMaterial::readFromJson);
        SIEVES.search(SieveMaterial::readFromJson);
        COMPRESSED_SIEVES.search(CompressedSieveMaterial::readFromJson);
        LAVA_CRUCIBLES.search(parser -> AbstractCrucibleMaterial.readFromJson(parser, LavaCrucibleMaterial::new));
        WATER_CRUCIBLES.search(parser -> AbstractCrucibleMaterial.readFromJson(parser, WaterCrucibleMaterial::new));
    }
}
