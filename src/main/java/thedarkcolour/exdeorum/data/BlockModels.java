package thedarkcolour.exdeorum.data;

import java.util.Objects;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.loaders.CompositeModelBuilder;
import net.minecraftforge.registries.ForgeRegistries;
import thedarkcolour.exdeorum.block.CompressedBlockType;
import thedarkcolour.exdeorum.material.DefaultMaterials;
import thedarkcolour.exdeorum.registry.EBlocks;
import thedarkcolour.exdeorum.registry.ECompressedBlocks;
import thedarkcolour.modkit.data.MKBlockModelProvider;

class BlockModels {
    public static void addBlockModels(MKBlockModelProvider models) {
        models.simpleBlock((Block)EBlocks.DUST.get());
        models.simpleBlock((Block)EBlocks.CRUSHED_NETHERRACK.get());
        models.simpleBlock((Block)EBlocks.CRUSHED_END_STONE.get());
        models.simpleBlock((Block)EBlocks.CRUSHED_DEEPSLATE.get());
        models.simpleBlock((Block)EBlocks.CRUSHED_BLACKSTONE.get());

        for (CompressedBlockType variant : ECompressedBlocks.ALL_VARIANTS) {
            compressedBlock(models, variant.getBlock(), variant.getBase());
        }

        barrel(models, DefaultMaterials.OAK_BARREL.getBlock(), Blocks.f_50705_);
        barrel(models, DefaultMaterials.SPRUCE_BARREL.getBlock(), Blocks.f_50741_);
        barrel(models, DefaultMaterials.BIRCH_BARREL.getBlock(), Blocks.f_50742_);
        barrel(models, DefaultMaterials.JUNGLE_BARREL.getBlock(), Blocks.f_50743_);
        barrel(models, DefaultMaterials.ACACIA_BARREL.getBlock(), Blocks.f_50744_);
        barrel(models, DefaultMaterials.DARK_OAK_BARREL.getBlock(), Blocks.f_50745_);
        barrel(models, DefaultMaterials.MANGROVE_BARREL.getBlock(), Blocks.f_220865_);
        barrel(models, DefaultMaterials.CHERRY_BARREL.getBlock(), Blocks.f_271304_);
        barrel(models, DefaultMaterials.BAMBOO_BARREL.getBlock(), Blocks.f_244477_);
        barrel(models, DefaultMaterials.CRIMSON_BARREL.getBlock(), Blocks.f_50655_);
        barrel(models, DefaultMaterials.WARPED_BARREL.getBlock(), Blocks.f_50656_);
        barrel(models, DefaultMaterials.STONE_BARREL.getBlock(), Blocks.f_50069_);
        sieve(models, DefaultMaterials.OAK_SIEVE.getBlock(), Blocks.f_50705_);
        sieve(models, DefaultMaterials.SPRUCE_SIEVE.getBlock(), Blocks.f_50741_);
        sieve(models, DefaultMaterials.BIRCH_SIEVE.getBlock(), Blocks.f_50742_);
        sieve(models, DefaultMaterials.JUNGLE_SIEVE.getBlock(), Blocks.f_50743_);
        sieve(models, DefaultMaterials.ACACIA_SIEVE.getBlock(), Blocks.f_50744_);
        sieve(models, DefaultMaterials.DARK_OAK_SIEVE.getBlock(), Blocks.f_50745_);
        sieve(models, DefaultMaterials.MANGROVE_SIEVE.getBlock(), Blocks.f_220865_);
        sieve(models, DefaultMaterials.CHERRY_SIEVE.getBlock(), Blocks.f_271304_);
        sieve(models, DefaultMaterials.BAMBOO_SIEVE.getBlock(), Blocks.f_244477_);
        sieve(models, DefaultMaterials.CRIMSON_SIEVE.getBlock(), Blocks.f_50655_);
        sieve(models, DefaultMaterials.WARPED_SIEVE.getBlock(), Blocks.f_50656_);
        compressedSieve(models, DefaultMaterials.OAK_COMPRESSED_SIEVE.getBlock(), Blocks.f_49999_);
        compressedSieve(models, DefaultMaterials.SPRUCE_COMPRESSED_SIEVE.getBlock(), Blocks.f_50000_);
        compressedSieve(models, DefaultMaterials.BIRCH_COMPRESSED_SIEVE.getBlock(), Blocks.f_50001_);
        compressedSieve(models, DefaultMaterials.JUNGLE_COMPRESSED_SIEVE.getBlock(), Blocks.f_50002_);
        compressedSieve(models, DefaultMaterials.ACACIA_COMPRESSED_SIEVE.getBlock(), Blocks.f_50003_);
        compressedSieve(models, DefaultMaterials.DARK_OAK_COMPRESSED_SIEVE.getBlock(), Blocks.f_50004_);
        compressedSieve(models, DefaultMaterials.MANGROVE_COMPRESSED_SIEVE.getBlock(), Blocks.f_220832_);
        compressedSieve(models, DefaultMaterials.CHERRY_COMPRESSED_SIEVE.getBlock(), Blocks.f_271170_);
        compressedSieve(models, DefaultMaterials.BAMBOO_COMPRESSED_SIEVE.getBlock(), Blocks.f_256831_);
        compressedSieve(models, DefaultMaterials.WARPED_COMPRESSED_SIEVE.getBlock(), Blocks.f_50686_);
        compressedSieve(models, DefaultMaterials.CRIMSON_COMPRESSED_SIEVE.getBlock(), Blocks.f_50695_);
        crucible(models, (Block)EBlocks.UNFIRED_PORCELAIN_CRUCIBLE.get());
        crucible(models, DefaultMaterials.PORCELAIN_CRUCIBLE.getBlock());
        crucible(models, DefaultMaterials.CRIMSON_CRUCIBLE.getBlock(), Blocks.f_50695_);
        crucible(models, DefaultMaterials.WARPED_CRUCIBLE.getBlock(), Blocks.f_50686_);
        crucible(models, DefaultMaterials.OAK_CRUCIBLE.getBlock(), Blocks.f_49999_);
        crucible(models, DefaultMaterials.SPRUCE_CRUCIBLE.getBlock(), Blocks.f_50000_);
        crucible(models, DefaultMaterials.BIRCH_CRUCIBLE.getBlock(), Blocks.f_50001_);
        crucible(models, DefaultMaterials.JUNGLE_CRUCIBLE.getBlock(), Blocks.f_50002_);
        crucible(models, DefaultMaterials.ACACIA_CRUCIBLE.getBlock(), Blocks.f_50003_);
        crucible(models, DefaultMaterials.DARK_OAK_CRUCIBLE.getBlock(), Blocks.f_50004_);
        crucible(models, DefaultMaterials.MANGROVE_CRUCIBLE.getBlock(), Blocks.f_220832_);
        crucible(models, DefaultMaterials.CHERRY_CRUCIBLE.getBlock(), Blocks.f_271170_);
        crucible(models, DefaultMaterials.BAMBOO_CRUCIBLE.getBlock(), Blocks.f_256831_);
        bopModels(models);
        arsNouveauModels(models);
        aetherModels(models);
        blueSkiesModels(models);
    }

    private static void arsNouveauModels(MKBlockModelProvider models) {
        barrel(models, DefaultMaterials.ARCHWOOD_BARREL.getBlock(), (Block)ModCompatData.ARCHWOOD_PLANKS.get());
        sieve(models, DefaultMaterials.ARCHWOOD_SIEVE.getBlock(), (Block)ModCompatData.ARCHWOOD_PLANKS.get());
        compressedSieve(models, DefaultMaterials.CASCADING_ARCHWOOD_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.CASCADING_ARCHWOOD_LOG.get());
        compressedSieve(models, DefaultMaterials.BLAZING_ARCHWOOD_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.BLAZING_ARCHWOOD_LOG.get());
        compressedSieve(models, DefaultMaterials.VEXING_ARCHWOOD_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.VEXING_ARCHWOOD_LOG.get());
        compressedSieve(models, DefaultMaterials.FLOURISHING_ARCHWOOD_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.FLOURISHING_ARCHWOOD_LOG.get());
        crucible(models, DefaultMaterials.CASCADING_ARCHWOOD_CRUCIBLE.getBlock(), (Block)ModCompatData.CASCADING_ARCHWOOD_LOG.get());
        crucible(models, DefaultMaterials.BLAZING_ARCHWOOD_CRUCIBLE.getBlock(), (Block)ModCompatData.BLAZING_ARCHWOOD_LOG.get());
        crucible(models, DefaultMaterials.VEXING_ARCHWOOD_CRUCIBLE.getBlock(), (Block)ModCompatData.VEXING_ARCHWOOD_LOG.get());
        crucible(models, DefaultMaterials.FLOURISHING_ARCHWOOD_CRUCIBLE.getBlock(), (Block)ModCompatData.FLOURISHING_ARCHWOOD_LOG.get());
    }

    private static void aetherModels(MKBlockModelProvider models) {
        barrel(models, DefaultMaterials.SKYROOT_BARREL.getBlock(), (Block)ModCompatData.SKYROOT_PLANKS.get(), "construction/");
        sieve(models, DefaultMaterials.SKYROOT_SIEVE.getBlock(), (Block)ModCompatData.SKYROOT_PLANKS.get(), "construction/");
        compressedSieve(models, DefaultMaterials.SKYROOT_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.SKYROOT_LOG.get(), "natural/", "");
        compressedSieve(models, DefaultMaterials.GOLDEN_OAK_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.GOLDEN_OAK_LOG.get(), "natural/", "");
        crucible(models, DefaultMaterials.SKYROOT_CRUCIBLE.getBlock(), (Block)ModCompatData.SKYROOT_LOG.get(), "natural/", "");
        crucible(models, DefaultMaterials.GOLDEN_OAK_CRUCIBLE.getBlock(), (Block)ModCompatData.GOLDEN_OAK_LOG.get(), "natural/", "");
    }

    private static void blueSkiesModels(MKBlockModelProvider models) {
        String woodPrefix = "wood/";
        String logSuffix = "_side";
        barrel(models, DefaultMaterials.BLUEBRIGHT_BARREL.getBlock(), (Block)ModCompatData.BLUEBRIGHT_PLANKS.get(), "wood/");
        barrel(models, DefaultMaterials.STARLIT_BARREL.getBlock(), (Block)ModCompatData.STARLIT_PLANKS.get(), "wood/");
        barrel(models, DefaultMaterials.FROSTBRIGHT_BARREL.getBlock(), (Block)ModCompatData.FROSTBRIGHT_PLANKS.get(), "wood/");
        barrel(models, DefaultMaterials.COMET_BARREL.getBlock(), (Block)ModCompatData.COMET_PLANKS.get(), "wood/");
        barrel(models, DefaultMaterials.LUNAR_BARREL.getBlock(), (Block)ModCompatData.LUNAR_PLANKS.get(), "wood/");
        barrel(models, DefaultMaterials.DUSK_BARREL.getBlock(), (Block)ModCompatData.DUSK_PLANKS.get(), "wood/");
        barrel(models, DefaultMaterials.MAPLE_BARREL.getBlock(), (Block)ModCompatData.MAPLE_PLANKS.get(), "wood/");
        barrel(models, DefaultMaterials.CRYSTALLIZED_BARREL.getBlock(), (Block)ModCompatData.CRYSTALLIZED_PLANKS.get(), "wood/").renderType("translucent");
        sieve(models, DefaultMaterials.BLUEBRIGHT_SIEVE.getBlock(), (Block)ModCompatData.BLUEBRIGHT_PLANKS.get(), "wood/");
        sieve(models, DefaultMaterials.STARLIT_SIEVE.getBlock(), (Block)ModCompatData.STARLIT_PLANKS.get(), "wood/");
        sieve(models, DefaultMaterials.FROSTBRIGHT_SIEVE.getBlock(), (Block)ModCompatData.FROSTBRIGHT_PLANKS.get(), "wood/");
        sieve(models, DefaultMaterials.COMET_SIEVE.getBlock(), (Block)ModCompatData.COMET_PLANKS.get(), "wood/");
        sieve(models, DefaultMaterials.LUNAR_SIEVE.getBlock(), (Block)ModCompatData.LUNAR_PLANKS.get(), "wood/");
        sieve(models, DefaultMaterials.DUSK_SIEVE.getBlock(), (Block)ModCompatData.DUSK_PLANKS.get(), "wood/");
        sieve(models, DefaultMaterials.MAPLE_SIEVE.getBlock(), (Block)ModCompatData.MAPLE_PLANKS.get(), "wood/");
        sieve(models, DefaultMaterials.CRYSTALLIZED_SIEVE.getBlock(), (Block)ModCompatData.CRYSTALLIZED_PLANKS.get(), "wood/").renderType("translucent");
        compressedSieve(models, DefaultMaterials.BLUEBRIGHT_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.BLUEBRIGHT_LOG.get(), "wood/", "_side");
        compressedSieve(models, DefaultMaterials.STARLIT_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.STARLIT_LOG.get(), "wood/", "_side");
        compressedSieve(models, DefaultMaterials.FROSTBRIGHT_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.FROSTBRIGHT_LOG.get(), "wood/", "_side");
        compressedSieve(models, DefaultMaterials.COMET_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.COMET_LOG.get(), "wood/", "_side");
        compressedSieve(models, DefaultMaterials.LUNAR_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.LUNAR_LOG.get(), "wood/", "_side");
        compressedSieve(models, DefaultMaterials.DUSK_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.DUSK_LOG.get(), "wood/", "_side");
        compressedSieve(models, DefaultMaterials.MAPLE_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.MAPLE_LOG.get(), "wood/", "_side");
        compressedSieve(models, DefaultMaterials.CRYSTALLIZED_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.CRYSTALLIZED_LOG.get(), "wood/", "_side")
            .renderType("translucent");
        crucible(models, DefaultMaterials.BLUEBRIGHT_CRUCIBLE.getBlock(), (Block)ModCompatData.BLUEBRIGHT_LOG.get(), "wood/", "_side");
        crucible(models, DefaultMaterials.STARLIT_CRUCIBLE.getBlock(), (Block)ModCompatData.STARLIT_LOG.get(), "wood/", "_side");
        crucible(models, DefaultMaterials.FROSTBRIGHT_CRUCIBLE.getBlock(), (Block)ModCompatData.FROSTBRIGHT_LOG.get(), "wood/", "_side");
        crucible(models, DefaultMaterials.COMET_CRUCIBLE.getBlock(), (Block)ModCompatData.COMET_LOG.get(), "wood/", "_side");
        crucible(models, DefaultMaterials.LUNAR_CRUCIBLE.getBlock(), (Block)ModCompatData.LUNAR_LOG.get(), "wood/", "_side");
        crucible(models, DefaultMaterials.DUSK_CRUCIBLE.getBlock(), (Block)ModCompatData.DUSK_LOG.get(), "wood/", "_side");
        crucible(models, DefaultMaterials.MAPLE_CRUCIBLE.getBlock(), (Block)ModCompatData.MAPLE_LOG.get(), "wood/", "_side");
        crucible(models, DefaultMaterials.CRYSTALLIZED_CRUCIBLE.getBlock(), (Block)ModCompatData.CRYSTALLIZED_LOG.get(), "wood/", "_side")
            .renderType("translucent");
    }

    private static void bopModels(MKBlockModelProvider models) {
        barrel(models, DefaultMaterials.FIR_BARREL.getBlock(), (Block)ModCompatData.FIR_PLANKS.get());
        barrel(models, DefaultMaterials.REDWOOD_BARREL.getBlock(), (Block)ModCompatData.REDWOOD_PLANKS.get());
        barrel(models, DefaultMaterials.MAHOGANY_BARREL.getBlock(), (Block)ModCompatData.MAHOGANY_PLANKS.get());
        barrel(models, DefaultMaterials.JACARANDA_BARREL.getBlock(), (Block)ModCompatData.JACARANDA_PLANKS.get());
        barrel(models, DefaultMaterials.PALM_BARREL.getBlock(), (Block)ModCompatData.PALM_PLANKS.get());
        barrel(models, DefaultMaterials.WILLOW_BARREL.getBlock(), (Block)ModCompatData.WILLOW_PLANKS.get());
        barrel(models, DefaultMaterials.DEAD_BARREL.getBlock(), (Block)ModCompatData.DEAD_PLANKS.get());
        barrel(models, DefaultMaterials.MAGIC_BARREL.getBlock(), (Block)ModCompatData.MAGIC_PLANKS.get());
        barrel(models, DefaultMaterials.UMBRAN_BARREL.getBlock(), (Block)ModCompatData.UMBRAN_PLANKS.get());
        barrel(models, DefaultMaterials.HELLBARK_BARREL.getBlock(), (Block)ModCompatData.HELLBARK_PLANKS.get());
        sieve(models, DefaultMaterials.FIR_SIEVE.getBlock(), (Block)ModCompatData.FIR_PLANKS.get());
        sieve(models, DefaultMaterials.REDWOOD_SIEVE.getBlock(), (Block)ModCompatData.REDWOOD_PLANKS.get());
        sieve(models, DefaultMaterials.MAHOGANY_SIEVE.getBlock(), (Block)ModCompatData.MAHOGANY_PLANKS.get());
        sieve(models, DefaultMaterials.JACARANDA_SIEVE.getBlock(), (Block)ModCompatData.JACARANDA_PLANKS.get());
        sieve(models, DefaultMaterials.PALM_SIEVE.getBlock(), (Block)ModCompatData.PALM_PLANKS.get());
        sieve(models, DefaultMaterials.WILLOW_SIEVE.getBlock(), (Block)ModCompatData.WILLOW_PLANKS.get());
        sieve(models, DefaultMaterials.DEAD_SIEVE.getBlock(), (Block)ModCompatData.DEAD_PLANKS.get());
        sieve(models, DefaultMaterials.MAGIC_SIEVE.getBlock(), (Block)ModCompatData.MAGIC_PLANKS.get());
        sieve(models, DefaultMaterials.UMBRAN_SIEVE.getBlock(), (Block)ModCompatData.UMBRAN_PLANKS.get());
        sieve(models, DefaultMaterials.HELLBARK_SIEVE.getBlock(), (Block)ModCompatData.HELLBARK_PLANKS.get());
        compressedSieve(models, DefaultMaterials.FIR_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.FIR_LOG.get());
        compressedSieve(models, DefaultMaterials.REDWOOD_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.REDWOOD_LOG.get());
        compressedSieve(models, DefaultMaterials.MAHOGANY_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.MAHOGANY_LOG.get());
        compressedSieve(models, DefaultMaterials.JACARANDA_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.JACARANDA_LOG.get());
        compressedSieve(models, DefaultMaterials.PALM_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.PALM_LOG.get());
        compressedSieve(models, DefaultMaterials.WILLOW_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.WILLOW_LOG.get());
        compressedSieve(models, DefaultMaterials.DEAD_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.DEAD_LOG.get());
        compressedSieve(models, DefaultMaterials.MAGIC_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.MAGIC_LOG.get());
        compressedSieve(models, DefaultMaterials.UMBRAN_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.UMBRAN_LOG.get());
        compressedSieve(models, DefaultMaterials.HELLBARK_COMPRESSED_SIEVE.getBlock(), (Block)ModCompatData.HELLBARK_LOG.get());
        crucible(models, DefaultMaterials.FIR_CRUCIBLE.getBlock(), (Block)ModCompatData.FIR_LOG.get());
        crucible(models, DefaultMaterials.REDWOOD_CRUCIBLE.getBlock(), (Block)ModCompatData.REDWOOD_LOG.get());
        crucible(models, DefaultMaterials.MAHOGANY_CRUCIBLE.getBlock(), (Block)ModCompatData.MAHOGANY_LOG.get());
        crucible(models, DefaultMaterials.JACARANDA_CRUCIBLE.getBlock(), (Block)ModCompatData.JACARANDA_LOG.get());
        crucible(models, DefaultMaterials.PALM_CRUCIBLE.getBlock(), (Block)ModCompatData.PALM_LOG.get());
        crucible(models, DefaultMaterials.WILLOW_CRUCIBLE.getBlock(), (Block)ModCompatData.WILLOW_LOG.get());
        crucible(models, DefaultMaterials.DEAD_CRUCIBLE.getBlock(), (Block)ModCompatData.DEAD_LOG.get());
        crucible(models, DefaultMaterials.MAGIC_CRUCIBLE.getBlock(), (Block)ModCompatData.MAGIC_LOG.get());
        crucible(models, DefaultMaterials.UMBRAN_CRUCIBLE.getBlock(), (Block)ModCompatData.UMBRAN_LOG.get());
        crucible(models, DefaultMaterials.HELLBARK_CRUCIBLE.getBlock(), (Block)ModCompatData.HELLBARK_LOG.get());
    }

    public static void crucible(MKBlockModelProvider models, Block block) {
        crucible(models, block, block);
    }

    public static void compressedBlock(MKBlockModelProvider models, Block block, Block appearance) {
        ModelFile original = models.file(models.blockTexture(appearance));
        models.getVariantBuilder(block)
            .partialState()
            .addModels(
                new ConfiguredModel[]{
                    new ConfiguredModel(
                        ((BlockModelBuilder)((BlockModelBuilder)((CompositeModelBuilder)((BlockModelBuilder)models.models().getBuilder(models.name(block)))
                                        .customLoader(CompositeModelBuilder::begin))
                                    .child(
                                        "base",
                                        (BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)models.models().nested()).parent(original))
                                            .renderType("solid")
                                    )
                                    .child(
                                        "overlay",
                                        (BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)models.models().nested())
                                                    .parent(models.mcFile("cube_all")))
                                                .texture("all", models.modLoc("block/compressed_overlay")))
                                            .renderType("translucent")
                                    )
                                    .itemRenderOrder(new String[]{"base", "overlay"})
                                    .end())
                                .parent(models.mcFile("block")))
                            .texture("particle", models.blockTexture(appearance))
                    )
                }
            );
    }

    public static void crucible(MKBlockModelProvider models, Block block, Block appearance) {
        crucible(models, block, appearance, "", "");
    }

    public static BlockModelBuilder crucible(MKBlockModelProvider models, Block block, Block appearance, String pathPrefix, String pathSuffix) {
        ResourceLocation texture = texture(appearance, pathPrefix, pathSuffix);
        return (BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)singleModel(models, block)
                            .parent(models.modFile("template_crucible")))
                        .texture("inside", texture))
                    .texture("top", texture))
                .texture("bottom", texture))
            .texture("side", texture);
    }

    private static ResourceLocation texture(Block block, String prefix, String suffix) {
        ResourceLocation key = Objects.requireNonNull(ForgeRegistries.BLOCKS.getKey(block));
        return new ResourceLocation(key.m_135827_(), "block/" + prefix + key.m_135815_() + suffix);
    }

    public static void barrel(MKBlockModelProvider models, Block block, Block appearance) {
        barrel(models, block, appearance, "");
    }

    public static BlockModelBuilder barrel(MKBlockModelProvider models, Block block, Block appearance, String pathPrefix) {
        return (BlockModelBuilder)((BlockModelBuilder)singleModel(models, block).parent(models.modFile("template_barrel")))
            .texture("barrel", texture(appearance, pathPrefix, ""));
    }

    public static void sieve(MKBlockModelProvider models, Block block, Block appearance) {
        sieve(models, block, appearance, "");
    }

    public static BlockModelBuilder sieve(MKBlockModelProvider models, Block block, Block appearance, String pathPrefix) {
        return (BlockModelBuilder)((BlockModelBuilder)singleModel(models, block).parent(models.modFile("template_sieve")))
            .texture("texture", texture(appearance, pathPrefix, ""));
    }

    public static void compressedSieve(MKBlockModelProvider models, Block block, Block appearance) {
        compressedSieve(models, block, appearance, "", "");
    }

    public static BlockModelBuilder compressedSieve(MKBlockModelProvider models, Block block, Block appearance, String pathPrefix, String pathSuffix) {
        return (BlockModelBuilder)((BlockModelBuilder)singleModel(models, block).parent(models.modFile("template_compressed_sieve")))
            .texture("texture", texture(appearance, pathPrefix, pathSuffix));
    }

    public static BlockModelBuilder singleModel(MKBlockModelProvider models, Block block) {
        BlockModelBuilder builder = blockModel(models, block);
        models.getVariantBuilder(block).partialState().addModels(new ConfiguredModel[]{new ConfiguredModel(builder)});
        return builder;
    }

    public static BlockModelBuilder blockModel(MKBlockModelProvider models, Block block) {
        return (BlockModelBuilder)models.models().getBuilder(models.name(block));
    }
}
