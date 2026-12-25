package thedarkcolour.exdeorum.data.recipe;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.Tags.Items;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.ModLoadedCondition;
import net.minecraftforge.common.crafting.conditions.NotCondition;
import net.minecraftforge.common.crafting.conditions.TagEmptyCondition;
import net.minecraftforge.registries.RegistryObject;
import org.apache.commons.lang3.mutable.MutableObject;
import thedarkcolour.exdeorum.block.CompressedBlockType;
import thedarkcolour.exdeorum.block.InfestedLeavesBlock;
import thedarkcolour.exdeorum.data.ModCompatData;
import thedarkcolour.exdeorum.material.DefaultMaterials;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.TagResultRecipe;
import thedarkcolour.exdeorum.recipe.WeightedList;
import thedarkcolour.exdeorum.recipe.barrel.FinishedBarrelCompostRecipe;
import thedarkcolour.exdeorum.recipe.barrel.FinishedBarrelFluidMixingRecipe;
import thedarkcolour.exdeorum.recipe.barrel.FinishedBarrelMixingRecipe;
import thedarkcolour.exdeorum.recipe.barrel.FinishedFluidTransformationRecipe;
import thedarkcolour.exdeorum.recipe.crook.FinishedCrookRecipe;
import thedarkcolour.exdeorum.recipe.crucible.FinishedCrucibleHeatRecipe;
import thedarkcolour.exdeorum.recipe.crucible.FinishedCrucibleRecipe;
import thedarkcolour.exdeorum.recipe.hammer.FinishedCompressedHammerRecipe;
import thedarkcolour.exdeorum.recipe.hammer.FinishedHammerRecipe;
import thedarkcolour.exdeorum.registry.EBlocks;
import thedarkcolour.exdeorum.registry.ECompressedBlocks;
import thedarkcolour.exdeorum.registry.EFluids;
import thedarkcolour.exdeorum.registry.EItems;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;
import thedarkcolour.exdeorum.tag.EItemTags;
import thedarkcolour.modkit.data.MKRecipeProvider;

public class Recipes {
    private static final Ingredient SPORES_AND_SEEDS = MKRecipeProvider.ingredient(
        new Supplier[]{EItems.GRASS_SEEDS, EItems.MYCELIUM_SPORES, EItems.WARPED_NYLIUM_SPORES, EItems.CRIMSON_NYLIUM_SPORES}
    );
    static final ICondition AE2 = modInstalled("ae2");
    static final ICondition ENDERIO = modInstalled("enderio");
    static final ICondition EXTREME_REACTORS = modInstalled("bigreactors");

    public static void addRecipes(Consumer<FinishedRecipe> writer, MKRecipeProvider recipes) {
        craftingRecipes(writer, recipes);
        smeltingRecipes(recipes);
        SieveRecipes.sieveRecipes(writer);
        crucibleRecipes(writer);
        hammerRecipes(writer);
        compressedHammerRecipes(writer);
        crookRecipes(writer);
        crucibleHeatSources(writer);
        barrelCompostRecipes(writer);
        barrelMixingRecipes(writer);
        fluidTransformationRecipes(writer);
    }

    private static void craftingRecipes(Consumer<FinishedRecipe> writer, MKRecipeProvider recipes) {
        shapedCrook(recipes, EItems.CROOK, MKRecipeProvider.ingredient(Items.RODS_WOODEN));
        shapedCrook(recipes, EItems.BONE_CROOK, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42500_));
        shapedHammer(recipes, EItems.WOODEN_HAMMER, MKRecipeProvider.ingredient(ItemTags.f_13168_));
        shapedHammer(recipes, EItems.STONE_HAMMER, MKRecipeProvider.ingredient(ItemTags.f_13166_));
        shapedHammer(recipes, EItems.GOLDEN_HAMMER, MKRecipeProvider.ingredient(Items.INGOTS_GOLD));
        shapedHammer(recipes, EItems.IRON_HAMMER, MKRecipeProvider.ingredient(Items.INGOTS_IRON));
        shapedHammer(recipes, EItems.DIAMOND_HAMMER, MKRecipeProvider.ingredient(Items.GEMS_DIAMOND));
        recipes.netheriteUpgrade(
            RecipeCategory.TOOLS, MKRecipeProvider.ingredient((ItemLike)EItems.DIAMOND_HAMMER.get()), (ItemLike)EItems.NETHERITE_HAMMER.get()
        );
        uShaped(
            recipes,
            DefaultMaterials.OAK_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41837_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41914_)
        );
        uShaped(
            recipes,
            DefaultMaterials.SPRUCE_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41838_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41915_)
        );
        uShaped(
            recipes,
            DefaultMaterials.BIRCH_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41839_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41916_)
        );
        uShaped(
            recipes,
            DefaultMaterials.JUNGLE_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41840_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41917_)
        );
        uShaped(
            recipes,
            DefaultMaterials.ACACIA_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41841_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41918_)
        );
        uShaped(
            recipes,
            DefaultMaterials.DARK_OAK_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41842_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41919_)
        );
        uShaped(
            recipes,
            DefaultMaterials.MANGROVE_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_220179_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_220183_)
        );
        uShaped(
            recipes,
            DefaultMaterials.CHERRY_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_271090_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_271349_)
        );
        uShaped(
            recipes,
            DefaultMaterials.BAMBOO_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_256933_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_243860_)
        );
        uShaped(
            recipes,
            DefaultMaterials.CRIMSON_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41843_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41920_)
        );
        uShaped(
            recipes,
            DefaultMaterials.WARPED_CRUCIBLE.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41844_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41921_)
        );
        uShaped(
            recipes,
            (Item)EItems.UNFIRED_PORCELAIN_CRUCIBLE.get(),
            MKRecipeProvider.ingredient((ItemLike)EItems.PORCELAIN_CLAY_BALL.get()),
            MKRecipeProvider.ingredient((ItemLike)EItems.PORCELAIN_CLAY_BALL.get())
        );
        modUShaped(recipes, "biomesoplenty", ModCompatData.FIR_LOG_ITEM, ModCompatData.FIR_SLAB, DefaultMaterials.FIR_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.REDWOOD_LOG_ITEM, ModCompatData.REDWOOD_SLAB, DefaultMaterials.REDWOOD_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.MAHOGANY_LOG_ITEM, ModCompatData.MAHOGANY_SLAB, DefaultMaterials.MAHOGANY_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.JACARANDA_LOG_ITEM, ModCompatData.JACARANDA_SLAB, DefaultMaterials.JACARANDA_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.PALM_LOG_ITEM, ModCompatData.PALM_SLAB, DefaultMaterials.PALM_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.WILLOW_LOG_ITEM, ModCompatData.WILLOW_SLAB, DefaultMaterials.WILLOW_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.DEAD_LOG_ITEM, ModCompatData.DEAD_SLAB, DefaultMaterials.DEAD_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.MAGIC_LOG_ITEM, ModCompatData.MAGIC_SLAB, DefaultMaterials.MAGIC_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.UMBRAN_LOG_ITEM, ModCompatData.UMBRAN_SLAB, DefaultMaterials.UMBRAN_CRUCIBLE.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.HELLBARK_LOG_ITEM, ModCompatData.HELLBARK_SLAB, DefaultMaterials.HELLBARK_CRUCIBLE.getItem());
        modUShaped(
            recipes,
            "ars_nouveau",
            ModCompatData.CASCADING_ARCHWOOD_LOG_ITEM,
            ModCompatData.ARCHWOOD_SLAB,
            DefaultMaterials.CASCADING_ARCHWOOD_CRUCIBLE.getItem()
        );
        modUShaped(
            recipes, "ars_nouveau", ModCompatData.BLAZING_ARCHWOOD_LOG_ITEM, ModCompatData.ARCHWOOD_SLAB, DefaultMaterials.BLAZING_ARCHWOOD_CRUCIBLE.getItem()
        );
        modUShaped(
            recipes, "ars_nouveau", ModCompatData.VEXING_ARCHWOOD_LOG_ITEM, ModCompatData.ARCHWOOD_SLAB, DefaultMaterials.VEXING_ARCHWOOD_CRUCIBLE.getItem()
        );
        modUShaped(
            recipes,
            "ars_nouveau",
            ModCompatData.FLOURISHING_ARCHWOOD_LOG_ITEM,
            ModCompatData.ARCHWOOD_SLAB,
            DefaultMaterials.FLOURISHING_ARCHWOOD_CRUCIBLE.getItem()
        );
        modUShaped(recipes, "aether", ModCompatData.GOLDEN_OAK_LOG_ITEM, ModCompatData.SKYROOT_SLAB, DefaultMaterials.GOLDEN_OAK_CRUCIBLE.getItem());
        modUShaped(recipes, "aether", ModCompatData.SKYROOT_LOG_ITEM, ModCompatData.SKYROOT_SLAB, DefaultMaterials.SKYROOT_CRUCIBLE.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.BLUEBRIGHT_LOG_ITEM, ModCompatData.BLUEBRIGHT_SLAB, DefaultMaterials.BLUEBRIGHT_CRUCIBLE.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.STARLIT_LOG_ITEM, ModCompatData.STARLIT_SLAB, DefaultMaterials.STARLIT_CRUCIBLE.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.FROSTBRIGHT_LOG_ITEM, ModCompatData.FROSTBRIGHT_SLAB, DefaultMaterials.FROSTBRIGHT_CRUCIBLE.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.COMET_LOG_ITEM, ModCompatData.COMET_SLAB, DefaultMaterials.COMET_CRUCIBLE.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.LUNAR_LOG_ITEM, ModCompatData.LUNAR_SLAB, DefaultMaterials.LUNAR_CRUCIBLE.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.DUSK_LOG_ITEM, ModCompatData.DUSK_SLAB, DefaultMaterials.DUSK_CRUCIBLE.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.MAPLE_LOG_ITEM, ModCompatData.MAPLE_SLAB, DefaultMaterials.MAPLE_CRUCIBLE.getItem());
        modUShaped(
            recipes, "blue_skies", ModCompatData.CRYSTALLIZED_LOG_ITEM, ModCompatData.CRYSTALLIZED_SLAB, DefaultMaterials.CRYSTALLIZED_CRUCIBLE.getItem()
        );
        uShaped(
            recipes,
            DefaultMaterials.OAK_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42647_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41914_)
        );
        uShaped(
            recipes,
            DefaultMaterials.SPRUCE_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42700_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41915_)
        );
        uShaped(
            recipes,
            DefaultMaterials.BIRCH_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42753_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41916_)
        );
        uShaped(
            recipes,
            DefaultMaterials.JUNGLE_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42794_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41917_)
        );
        uShaped(
            recipes,
            DefaultMaterials.ACACIA_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42795_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41918_)
        );
        uShaped(
            recipes,
            DefaultMaterials.DARK_OAK_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42796_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41919_)
        );
        uShaped(
            recipes,
            DefaultMaterials.MANGROVE_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_220174_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_220183_)
        );
        uShaped(
            recipes,
            DefaultMaterials.CHERRY_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_271154_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_271349_)
        );
        uShaped(
            recipes,
            DefaultMaterials.BAMBOO_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_243694_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_243860_)
        );
        uShaped(
            recipes,
            DefaultMaterials.CRIMSON_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42797_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41920_)
        );
        uShaped(
            recipes,
            DefaultMaterials.WARPED_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42798_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41921_)
        );
        uShaped(
            recipes,
            DefaultMaterials.STONE_BARREL.getItem(),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41905_),
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41922_)
        );
        modUShaped(recipes, "biomesoplenty", ModCompatData.FIR_PLANKS_ITEM, ModCompatData.FIR_SLAB, DefaultMaterials.FIR_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.REDWOOD_PLANKS_ITEM, ModCompatData.REDWOOD_SLAB, DefaultMaterials.REDWOOD_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.MAHOGANY_PLANKS_ITEM, ModCompatData.MAHOGANY_SLAB, DefaultMaterials.MAHOGANY_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.JACARANDA_PLANKS_ITEM, ModCompatData.JACARANDA_SLAB, DefaultMaterials.JACARANDA_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.PALM_PLANKS_ITEM, ModCompatData.PALM_SLAB, DefaultMaterials.PALM_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.WILLOW_PLANKS_ITEM, ModCompatData.WILLOW_SLAB, DefaultMaterials.WILLOW_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.DEAD_PLANKS_ITEM, ModCompatData.DEAD_SLAB, DefaultMaterials.DEAD_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.MAGIC_PLANKS_ITEM, ModCompatData.MAGIC_SLAB, DefaultMaterials.MAGIC_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.UMBRAN_PLANKS_ITEM, ModCompatData.UMBRAN_SLAB, DefaultMaterials.UMBRAN_BARREL.getItem());
        modUShaped(recipes, "biomesoplenty", ModCompatData.HELLBARK_PLANKS_ITEM, ModCompatData.HELLBARK_SLAB, DefaultMaterials.HELLBARK_BARREL.getItem());
        modUShaped(recipes, "ars_nouveau", ModCompatData.ARCHWOOD_PLANKS_ITEM, ModCompatData.ARCHWOOD_SLAB, DefaultMaterials.ARCHWOOD_BARREL.getItem());
        modUShaped(recipes, "aether", ModCompatData.SKYROOT_PLANKS_ITEM, ModCompatData.SKYROOT_SLAB, DefaultMaterials.SKYROOT_BARREL.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.BLUEBRIGHT_PLANKS_ITEM, ModCompatData.BLUEBRIGHT_SLAB, DefaultMaterials.BLUEBRIGHT_BARREL.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.STARLIT_PLANKS_ITEM, ModCompatData.STARLIT_SLAB, DefaultMaterials.STARLIT_BARREL.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.FROSTBRIGHT_PLANKS_ITEM, ModCompatData.FROSTBRIGHT_SLAB, DefaultMaterials.FROSTBRIGHT_BARREL.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.COMET_PLANKS_ITEM, ModCompatData.COMET_SLAB, DefaultMaterials.COMET_BARREL.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.LUNAR_PLANKS_ITEM, ModCompatData.LUNAR_SLAB, DefaultMaterials.LUNAR_BARREL.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.DUSK_PLANKS_ITEM, ModCompatData.DUSK_SLAB, DefaultMaterials.DUSK_BARREL.getItem());
        modUShaped(recipes, "blue_skies", ModCompatData.MAPLE_PLANKS_ITEM, ModCompatData.MAPLE_SLAB, DefaultMaterials.MAPLE_BARREL.getItem());
        modUShaped(
            recipes, "blue_skies", ModCompatData.CRYSTALLIZED_PLANKS_ITEM, ModCompatData.CRYSTALLIZED_SLAB, DefaultMaterials.CRYSTALLIZED_BARREL.getItem()
        );
        recipes.grid2x2(net.minecraft.world.item.Items.f_42594_, MKRecipeProvider.ingredient(EItems.STONE_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_42170_, MKRecipeProvider.ingredient(EItems.ANDESITE_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_42064_, MKRecipeProvider.ingredient(EItems.DIORITE_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_41958_, MKRecipeProvider.ingredient(EItems.GRANITE_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_151035_, MKRecipeProvider.ingredient(EItems.DEEPSLATE_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_151048_, MKRecipeProvider.ingredient(EItems.TUFF_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_151047_, MKRecipeProvider.ingredient(EItems.CALCITE_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_42755_, MKRecipeProvider.ingredient(EItems.BLACKSTONE_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_42051_, MKRecipeProvider.ingredient(EItems.BASALT_PEBBLE));
        recipes.grid2x2(net.minecraft.world.item.Items.f_41834_, MKRecipeProvider.ingredient(EItems.IRON_ORE_CHUNK));
        recipes.grid2x2(net.minecraft.world.item.Items.f_41833_, MKRecipeProvider.ingredient(EItems.GOLD_ORE_CHUNK));
        recipes.grid2x2(net.minecraft.world.item.Items.f_150965_, MKRecipeProvider.ingredient(EItems.COPPER_ORE_CHUNK));
        recipes.grid2x2(net.minecraft.world.item.Items.f_151016_, MKRecipeProvider.ingredient(EItems.GRASS_SEEDS));
        recipes.grid3x3(RecipeCategory.TOOLS, (ItemLike)EItems.COMPRESSED_WOODEN_HAMMER.get(), MKRecipeProvider.ingredient(EItems.WOODEN_HAMMER));
        recipes.grid3x3(RecipeCategory.TOOLS, (ItemLike)EItems.COMPRESSED_STONE_HAMMER.get(), MKRecipeProvider.ingredient(EItems.STONE_HAMMER));
        recipes.grid3x3(RecipeCategory.TOOLS, (ItemLike)EItems.COMPRESSED_GOLDEN_HAMMER.get(), MKRecipeProvider.ingredient(EItems.GOLDEN_HAMMER));
        recipes.grid3x3(RecipeCategory.TOOLS, (ItemLike)EItems.COMPRESSED_IRON_HAMMER.get(), MKRecipeProvider.ingredient(EItems.IRON_HAMMER));
        recipes.grid3x3(RecipeCategory.TOOLS, (ItemLike)EItems.COMPRESSED_DIAMOND_HAMMER.get(), MKRecipeProvider.ingredient(EItems.DIAMOND_HAMMER));
        recipes.grid3x3(RecipeCategory.TOOLS, (ItemLike)EItems.COMPRESSED_NETHERITE_HAMMER.get(), MKRecipeProvider.ingredient(EItems.NETHERITE_HAMMER));

        for (CompressedBlockType variant : ECompressedBlocks.ALL_VARIANTS) {
            Block storage = variant.getBlock();
            Block material = variant.getBase();
            if (!variant.hasCompressium() && !variant.hasAtc()) {
                recipes.grid3x3(RecipeCategory.BUILDING_BLOCKS, storage, Ingredient.m_43929_(new ItemLike[]{material}));
            } else {
                ArrayList<ICondition> conditions = new ArrayList<>();
                if (variant.hasAtc()) {
                    conditions.add(modNotInstalled("allthecompressed"));
                }

                if (variant.hasCompressium()) {
                    conditions.add(modNotInstalled("compressium"));
                }

                recipes.conditional(
                    MKRecipeProvider.path(storage),
                    conditions,
                    newWriter -> recipes.grid3x3(RecipeCategory.BUILDING_BLOCKS, storage, Ingredient.m_43929_(new ItemLike[]{material}))
                );
            }

            ShapelessRecipeBuilder fromStorage = new ShapelessRecipeBuilder(RecipeCategory.MISC, material, 9);
            MKRecipeProvider.unlockedByHaving(fromStorage, storage);
            fromStorage.m_126209_(storage);
            fromStorage.m_126140_(writer, MKRecipeProvider.id(material).m_266382_("_from_" + MKRecipeProvider.id(storage).m_135815_()));
        }

        compressedSieve(recipes, DefaultMaterials.OAK_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41837_));
        compressedSieve(recipes, DefaultMaterials.SPRUCE_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41838_));
        compressedSieve(recipes, DefaultMaterials.BIRCH_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41839_));
        compressedSieve(recipes, DefaultMaterials.JUNGLE_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41840_));
        compressedSieve(recipes, DefaultMaterials.ACACIA_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41841_));
        compressedSieve(recipes, DefaultMaterials.DARK_OAK_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41842_));
        compressedSieve(recipes, DefaultMaterials.MANGROVE_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_220179_));
        compressedSieve(recipes, DefaultMaterials.CHERRY_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_271090_));
        compressedSieve(recipes, DefaultMaterials.BAMBOO_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_256933_));
        compressedSieve(recipes, DefaultMaterials.WARPED_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41844_));
        compressedSieve(recipes, DefaultMaterials.CRIMSON_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41843_));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.FIR_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.FIR_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.REDWOOD_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.REDWOOD_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.MAHOGANY_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.MAHOGANY_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.JACARANDA_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.JACARANDA_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.PALM_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.PALM_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.WILLOW_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.WILLOW_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.DEAD_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.DEAD_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.MAGIC_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.MAGIC_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.UMBRAN_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.UMBRAN_LOG_ITEM));
        modCompressedSieve(recipes, "biomesoplenty", DefaultMaterials.HELLBARK_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.HELLBARK_LOG_ITEM));
        modCompressedSieve(
            recipes,
            "ars_nouveau",
            DefaultMaterials.CASCADING_ARCHWOOD_COMPRESSED_SIEVE,
            MKRecipeProvider.ingredient(ModCompatData.CASCADING_ARCHWOOD_LOG_ITEM)
        );
        modCompressedSieve(
            recipes, "ars_nouveau", DefaultMaterials.BLAZING_ARCHWOOD_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.BLAZING_ARCHWOOD_LOG_ITEM)
        );
        modCompressedSieve(
            recipes, "ars_nouveau", DefaultMaterials.VEXING_ARCHWOOD_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.VEXING_ARCHWOOD_LOG_ITEM)
        );
        modCompressedSieve(
            recipes,
            "ars_nouveau",
            DefaultMaterials.FLOURISHING_ARCHWOOD_COMPRESSED_SIEVE,
            MKRecipeProvider.ingredient(ModCompatData.FLOURISHING_ARCHWOOD_LOG_ITEM)
        );
        modCompressedSieve(recipes, "aether", DefaultMaterials.SKYROOT_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.SKYROOT_LOG_ITEM));
        modCompressedSieve(recipes, "aether", DefaultMaterials.GOLDEN_OAK_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.GOLDEN_OAK_LOG_ITEM));
        modCompressedSieve(recipes, "blue_skies", DefaultMaterials.BLUEBRIGHT_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.BLUEBRIGHT_LOG_ITEM));
        modCompressedSieve(recipes, "blue_skies", DefaultMaterials.STARLIT_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.STARLIT_LOG_ITEM));
        modCompressedSieve(
            recipes, "blue_skies", DefaultMaterials.FROSTBRIGHT_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.FROSTBRIGHT_LOG_ITEM)
        );
        modCompressedSieve(recipes, "blue_skies", DefaultMaterials.COMET_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.COMET_LOG_ITEM));
        modCompressedSieve(recipes, "blue_skies", DefaultMaterials.LUNAR_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.LUNAR_LOG_ITEM));
        modCompressedSieve(recipes, "blue_skies", DefaultMaterials.DUSK_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.DUSK_LOG_ITEM));
        modCompressedSieve(recipes, "blue_skies", DefaultMaterials.MAPLE_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.MAPLE_LOG_ITEM));
        modCompressedSieve(
            recipes, "blue_skies", DefaultMaterials.CRYSTALLIZED_COMPRESSED_SIEVE, MKRecipeProvider.ingredient(ModCompatData.CRYSTALLIZED_LOG_ITEM)
        );
        grid2x2TagResult(writer, recipes, EItemTags.ORES_ALUMINUM, MKRecipeProvider.ingredient(EItems.ALUMINUM_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_COBALT, MKRecipeProvider.ingredient(EItems.COBALT_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_SILVER, MKRecipeProvider.ingredient(EItems.SILVER_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_LEAD, MKRecipeProvider.ingredient(EItems.LEAD_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_PLATINUM, MKRecipeProvider.ingredient(EItems.PLATINUM_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_NICKEL, MKRecipeProvider.ingredient(EItems.NICKEL_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_URANIUM, MKRecipeProvider.ingredient(EItems.URANIUM_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_OSMIUM, MKRecipeProvider.ingredient(EItems.OSMIUM_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_TIN, MKRecipeProvider.ingredient(EItems.TIN_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_ZINC, MKRecipeProvider.ingredient(EItems.ZINC_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_IRIDIUM, MKRecipeProvider.ingredient(EItems.IRIDIUM_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_THORIUM, MKRecipeProvider.ingredient(EItems.THORIUM_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_MAGNESIUM, MKRecipeProvider.ingredient(EItems.MAGNESIUM_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_LITHIUM, MKRecipeProvider.ingredient(EItems.LITHIUM_ORE_CHUNK));
        grid2x2TagResult(writer, recipes, EItemTags.ORES_BORON, MKRecipeProvider.ingredient(EItems.BORON_ORE_CHUNK));
        sieve(recipes, DefaultMaterials.OAK_SIEVE.getItem(), net.minecraft.world.item.Items.f_42647_, net.minecraft.world.item.Items.f_41914_);
        sieve(recipes, DefaultMaterials.SPRUCE_SIEVE.getItem(), net.minecraft.world.item.Items.f_42700_, net.minecraft.world.item.Items.f_41915_);
        sieve(recipes, DefaultMaterials.BIRCH_SIEVE.getItem(), net.minecraft.world.item.Items.f_42753_, net.minecraft.world.item.Items.f_41916_);
        sieve(recipes, DefaultMaterials.JUNGLE_SIEVE.getItem(), net.minecraft.world.item.Items.f_42794_, net.minecraft.world.item.Items.f_41917_);
        sieve(recipes, DefaultMaterials.ACACIA_SIEVE.getItem(), net.minecraft.world.item.Items.f_42795_, net.minecraft.world.item.Items.f_41918_);
        sieve(recipes, DefaultMaterials.DARK_OAK_SIEVE.getItem(), net.minecraft.world.item.Items.f_42796_, net.minecraft.world.item.Items.f_41919_);
        sieve(recipes, DefaultMaterials.MANGROVE_SIEVE.getItem(), net.minecraft.world.item.Items.f_220174_, net.minecraft.world.item.Items.f_220183_);
        sieve(recipes, DefaultMaterials.CHERRY_SIEVE.getItem(), net.minecraft.world.item.Items.f_271154_, net.minecraft.world.item.Items.f_271349_);
        sieve(recipes, DefaultMaterials.BAMBOO_SIEVE.getItem(), net.minecraft.world.item.Items.f_243694_, net.minecraft.world.item.Items.f_243860_);
        sieve(recipes, DefaultMaterials.CRIMSON_SIEVE.getItem(), net.minecraft.world.item.Items.f_42797_, net.minecraft.world.item.Items.f_41920_);
        sieve(recipes, DefaultMaterials.WARPED_SIEVE.getItem(), net.minecraft.world.item.Items.f_42798_, net.minecraft.world.item.Items.f_41921_);
        modSieve(recipes, "biomesoplenty", ModCompatData.FIR_PLANKS_ITEM, ModCompatData.FIR_SLAB, DefaultMaterials.FIR_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.REDWOOD_PLANKS_ITEM, ModCompatData.REDWOOD_SLAB, DefaultMaterials.REDWOOD_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.MAHOGANY_PLANKS_ITEM, ModCompatData.MAHOGANY_SLAB, DefaultMaterials.MAHOGANY_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.JACARANDA_PLANKS_ITEM, ModCompatData.JACARANDA_SLAB, DefaultMaterials.JACARANDA_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.PALM_PLANKS_ITEM, ModCompatData.PALM_SLAB, DefaultMaterials.PALM_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.WILLOW_PLANKS_ITEM, ModCompatData.WILLOW_SLAB, DefaultMaterials.WILLOW_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.DEAD_PLANKS_ITEM, ModCompatData.DEAD_SLAB, DefaultMaterials.DEAD_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.MAGIC_PLANKS_ITEM, ModCompatData.MAGIC_SLAB, DefaultMaterials.MAGIC_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.UMBRAN_PLANKS_ITEM, ModCompatData.UMBRAN_SLAB, DefaultMaterials.UMBRAN_SIEVE.getItem());
        modSieve(recipes, "biomesoplenty", ModCompatData.HELLBARK_PLANKS_ITEM, ModCompatData.HELLBARK_SLAB, DefaultMaterials.HELLBARK_SIEVE.getItem());
        modSieve(recipes, "ars_nouveau", ModCompatData.ARCHWOOD_PLANKS_ITEM, ModCompatData.ARCHWOOD_SLAB, DefaultMaterials.ARCHWOOD_SIEVE.getItem());
        modSieve(recipes, "aether", ModCompatData.SKYROOT_PLANKS_ITEM, ModCompatData.SKYROOT_SLAB, DefaultMaterials.SKYROOT_SIEVE.getItem());
        modSieve(recipes, "blue_skies", ModCompatData.BLUEBRIGHT_PLANKS_ITEM, ModCompatData.BLUEBRIGHT_SLAB, DefaultMaterials.BLUEBRIGHT_SIEVE.getItem());
        modSieve(recipes, "blue_skies", ModCompatData.STARLIT_PLANKS_ITEM, ModCompatData.STARLIT_SLAB, DefaultMaterials.STARLIT_SIEVE.getItem());
        modSieve(recipes, "blue_skies", ModCompatData.FROSTBRIGHT_PLANKS_ITEM, ModCompatData.FROSTBRIGHT_SLAB, DefaultMaterials.FROSTBRIGHT_SIEVE.getItem());
        modSieve(recipes, "blue_skies", ModCompatData.COMET_PLANKS_ITEM, ModCompatData.COMET_SLAB, DefaultMaterials.COMET_SIEVE.getItem());
        modSieve(recipes, "blue_skies", ModCompatData.LUNAR_PLANKS_ITEM, ModCompatData.LUNAR_SLAB, DefaultMaterials.LUNAR_SIEVE.getItem());
        modSieve(recipes, "blue_skies", ModCompatData.DUSK_PLANKS_ITEM, ModCompatData.DUSK_SLAB, DefaultMaterials.DUSK_SIEVE.getItem());
        modSieve(recipes, "blue_skies", ModCompatData.MAPLE_PLANKS_ITEM, ModCompatData.MAPLE_SLAB, DefaultMaterials.MAPLE_SIEVE.getItem());
        modSieve(recipes, "blue_skies", ModCompatData.CRYSTALLIZED_PLANKS_ITEM, ModCompatData.CRYSTALLIZED_SLAB, DefaultMaterials.CRYSTALLIZED_SIEVE.getItem());
        recipes.grid3x3((ItemLike)EItems.STRING_MESH.get(), MKRecipeProvider.ingredient(Items.STRING));
        mesh(recipes, EItems.FLINT_MESH, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42484_));
        mesh(recipes, EItems.IRON_MESH, MKRecipeProvider.ingredient(Items.INGOTS_IRON));
        mesh(recipes, EItems.GOLDEN_MESH, MKRecipeProvider.ingredient(Items.INGOTS_GOLD));
        mesh(recipes, EItems.DIAMOND_MESH, MKRecipeProvider.ingredient(Items.GEMS_DIAMOND));
        meshUpgrade(recipes, EItems.FLINT_MESH, EItems.STRING_MESH, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42484_));
        meshUpgrade(recipes, EItems.IRON_MESH, EItems.FLINT_MESH, MKRecipeProvider.ingredient(Items.INGOTS_IRON));
        meshUpgrade(recipes, EItems.GOLDEN_MESH, EItems.IRON_MESH, MKRecipeProvider.ingredient(Items.INGOTS_GOLD));
        meshUpgrade(recipes, EItems.DIAMOND_MESH, EItems.GOLDEN_MESH, MKRecipeProvider.ingredient(Items.GEMS_DIAMOND));
        recipes.netheriteUpgrade(RecipeCategory.MISC, MKRecipeProvider.ingredient(EItems.DIAMOND_MESH), (ItemLike)EItems.NETHERITE_MESH.get());
        wateringCan(recipes, EItems.WOODEN_WATERING_CAN, MKRecipeProvider.ingredient(ItemTags.f_13168_));
        wateringCan(recipes, EItems.STONE_WATERING_CAN, MKRecipeProvider.ingredient(ItemTags.f_13165_));
        wateringCan(recipes, EItems.IRON_WATERING_CAN, MKRecipeProvider.ingredient(Items.INGOTS_IRON));
        wateringCan(recipes, EItems.GOLDEN_WATERING_CAN, MKRecipeProvider.ingredient(Items.INGOTS_GOLD));
        wateringCan(recipes, EItems.DIAMOND_WATERING_CAN, MKRecipeProvider.ingredient(Items.GEMS_DIAMOND));
        recipes.netheriteUpgrade(RecipeCategory.TOOLS, MKRecipeProvider.ingredient(EItems.DIAMOND_WATERING_CAN), (ItemLike)EItems.NETHERITE_WATERING_CAN.get());
        recipes.shapelessCrafting(
            RecipeCategory.MISC,
            new ItemStack((ItemLike)EItems.PORCELAIN_CLAY_BALL.get()),
            new Object[]{
                MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42461_), MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42499_)
            }
        );
        recipes.shapedCrafting(RecipeCategory.MISC, (ItemLike)EItems.UNFIRED_PORCELAIN_BUCKET.get(), recipe -> {
            recipe.define('#', EItems.PORCELAIN_CLAY_BALL);
            recipe.pattern("# #");
            recipe.pattern(" # ");
        });
        recipes.shapedCrafting(RecipeCategory.MISC, (ItemLike)EItems.SCULK_CORE.get(), recipe -> {
            recipe.define('#', net.minecraft.world.item.Items.f_220224_);
            recipe.define('O', net.minecraft.world.item.Items.f_42584_);
            recipe.pattern(" # ");
            recipe.pattern("#O#");
            recipe.pattern(" # ");
        });
        recipes.shapedCrafting(RecipeCategory.FOOD, (ItemLike)EItems.END_CAKE.get(), recipe -> {
            recipe.define('P', net.minecraft.world.item.Items.f_42545_);
            recipe.define('S', net.minecraft.world.item.Items.f_42501_);
            recipe.define('E', Items.EGGS);
            recipe.define('C', EItems.CRUSHED_END_STONE);
            recipe.pattern("PPP");
            recipe.pattern("SES");
            recipe.pattern("CCC");
        });
        recipes.shapedCrafting(RecipeCategory.BUILDING_BLOCKS, net.minecraft.world.item.Items.f_41902_, recipe -> {
            recipe.define('S', Blocks.f_50374_);
            recipe.define('W', ItemTags.f_13167_);
            recipe.define('C', EItems.WOOD_CHIPPINGS);
            recipe.pattern("WCW");
            recipe.pattern("CSC");
            recipe.pattern("WCW");
            MKRecipeProvider.unlockedByHaving(recipe, (ItemLike)EItems.WOOD_CHIPPINGS.get());
        });
        recipes.shapedCrafting(RecipeCategory.MISC, (ItemLike)EItems.MECHANICAL_SIEVE.get(), recipe -> {
            recipe.define('#', net.minecraft.world.item.Items.f_41913_);
            recipe.define('G', net.minecraft.world.item.Items.f_41904_);
            recipe.define('H', net.minecraft.world.item.Items.f_42155_);
            recipe.define('I', net.minecraft.world.item.Items.f_42025_);
            recipe.pattern("#G#");
            recipe.pattern("IHI");
            recipe.pattern("I I");
            MKRecipeProvider.unlockedByHaving(recipe, net.minecraft.world.item.Items.f_42155_);
        });
        recipes.shapedCrafting(RecipeCategory.MISC, (ItemLike)EItems.MECHANICAL_HAMMER.get(), recipe -> {
            recipe.define('#', net.minecraft.world.item.Items.f_41913_);
            recipe.define('H', net.minecraft.world.item.Items.f_42155_);
            recipe.define('T', EItemTags.HAMMERS);
            recipe.define('I', net.minecraft.world.item.Items.f_42416_);
            recipe.pattern("III");
            recipe.pattern("ITI");
            recipe.pattern("#H#");
            MKRecipeProvider.unlockedByHaving(recipe, net.minecraft.world.item.Items.f_42155_);
        });
    }

    private static void modUShaped(
        MKRecipeProvider recipes, String modid, RegistryObject<? extends Item> sides, RegistryObject<? extends Item> middle, Item result
    ) {
        recipes.conditional(
            MKRecipeProvider.path(result),
            List.of(modInstalled(modid)),
            writer1 -> uShaped(recipes, result, MKRecipeProvider.ingredient(sides), MKRecipeProvider.ingredient(middle))
        );
    }

    private static void modSieve(
        MKRecipeProvider recipes, String modid, RegistryObject<? extends Item> planks, RegistryObject<? extends Item> slab, Item result
    ) {
        recipes.conditional(
            MKRecipeProvider.path(result), List.of(modInstalled(modid)), writer1 -> sieve(recipes, result, (Item)planks.get(), (Item)slab.get())
        );
    }

    private static void grid2x2TagResult(Consumer<FinishedRecipe> writer, MKRecipeProvider recipes, TagKey<Item> resultTag, Ingredient ingredient) {
        MutableObject<FinishedRecipe> wrappedRecipe = new MutableObject();
        recipes.pushWriter(
            wrappedRecipe::setValue,
            newWriter -> recipes.shapedCrafting(
                resultTag.f_203868_().m_135815_() + "_tag", RecipeCategory.MISC, net.minecraft.world.item.Items.f_41852_, recipe -> {
                    recipe.define('#', ingredient);
                    recipe.pattern("##");
                    recipe.pattern("##");
                }
            )
        );
        writer.accept(new TagResultRecipe.Finished(resultTag, (FinishedRecipe)wrappedRecipe.getValue()));
    }

    private static void shapedCrook(MKRecipeProvider recipes, RegistryObject<? extends Item> crook, Ingredient stick) {
        recipes.shapedCrafting(RecipeCategory.TOOLS, (ItemLike)crook.get(), recipe -> {
            recipe.define('x', stick);
            recipe.pattern("xx");
            recipe.pattern(" x");
            recipe.pattern(" x");
        });
    }

    private static void shapedHammer(MKRecipeProvider recipes, RegistryObject<? extends Item> hammer, Ingredient material) {
        recipes.shapedCrafting(RecipeCategory.TOOLS, (ItemLike)hammer.get(), recipe -> {
            recipe.define('m', material);
            recipe.define('s', Items.RODS_WOODEN);
            recipe.pattern(" m ");
            recipe.pattern(" sm");
            recipe.pattern("s  ");
        });
    }

    private static void uShaped(MKRecipeProvider recipes, Item result, Ingredient sides, Ingredient middle) {
        recipes.shapedCrafting(RecipeCategory.MISC, result, recipe -> {
            recipe.define('s', sides);
            recipe.define('m', middle);
            recipe.pattern("s s");
            recipe.pattern("s s");
            recipe.pattern("sms");
        });
    }

    private static void sieve(MKRecipeProvider recipes, Item result, Item planks, Item slab) {
        recipes.shapedCrafting(RecipeCategory.MISC, result, recipe -> {
            recipe.define('O', planks);
            recipe.define('_', slab);
            recipe.define('I', Items.RODS_WOODEN);
            recipe.pattern("O O");
            recipe.pattern("O_O");
            recipe.pattern("I I");
        });
    }

    private static void compressedSieve(MKRecipeProvider recipes, ItemLike result, Ingredient log) {
        recipes.shapedCrafting(RecipeCategory.MISC, result.m_5456_(), recipe -> {
            recipe.define('O', log);
            recipe.define('I', Items.RODS_WOODEN);
            recipe.define('_', Items.INGOTS_IRON);
            recipe.pattern("O O");
            recipe.pattern("O_O");
            recipe.pattern("I I");
        });
    }

    private static void modCompressedSieve(MKRecipeProvider recipes, String modid, ItemLike result, Ingredient log) {
        recipes.conditional(MKRecipeProvider.path(result), List.of(modInstalled(modid)), writer1 -> compressedSieve(recipes, result, log));
    }

    private static void mesh(MKRecipeProvider recipes, Supplier<? extends Item> result, Ingredient ingredient) {
        recipes.shapedCrafting(RecipeCategory.MISC, (ItemLike)result.get(), recipe -> {
            recipe.define('#', ingredient);
            recipe.define('S', MKRecipeProvider.ingredient(Items.STRING));
            recipe.pattern("S#S");
            recipe.pattern("#S#");
            recipe.pattern("S#S");
        });
    }

    private static void meshUpgrade(
        MKRecipeProvider recipes, RegistryObject<? extends Item> newMesh, RegistryObject<? extends Item> previousMesh, Ingredient ingredient
    ) {
        recipes.shapedCrafting(
            newMesh.getId().m_135815_() + "_from_" + previousMesh.getId().m_135815_(), RecipeCategory.MISC, (ItemLike)newMesh.get(), recipe -> {
                recipe.define('#', ingredient);
                recipe.define('M', (ItemLike)previousMesh.get());
                recipe.pattern(" # ");
                recipe.pattern("#M#");
                recipe.pattern(" # ");
            }
        );
    }

    private static void wateringCan(MKRecipeProvider recipes, Supplier<? extends Item> result, Ingredient shell) {
        recipes.shapedCrafting(RecipeCategory.TOOLS, (ItemLike)result.get(), recipe -> {
            recipe.define('#', shell);
            recipe.define('B', net.minecraft.world.item.Items.f_42399_);
            recipe.pattern("#  ");
            recipe.pattern("#B#");
            recipe.pattern(" # ");
        });
    }

    private static void smeltingRecipes(MKRecipeProvider recipes) {
        recipes.smelting(MKRecipeProvider.ingredient(EItems.UNFIRED_PORCELAIN_CRUCIBLE), DefaultMaterials.PORCELAIN_CRUCIBLE.getItem(), 0.1F);
        recipes.smelting(MKRecipeProvider.ingredient(EItems.UNFIRED_PORCELAIN_BUCKET), (ItemLike)EItems.PORCELAIN_BUCKET.get(), 0.1F);
        recipes.foodCooking((ItemLike)EItems.SILK_WORM.get(), (ItemLike)EItems.COOKED_SILK_WORM.get(), 0.1F);
    }

    private static void crucibleRecipes(Consumer<FinishedRecipe> writer) {
        lavaCrucible(writer, "cobblestone", MKRecipeProvider.ingredient(Items.COBBLESTONE), 250);
        lavaCrucible(writer, "stone", MKRecipeProvider.ingredient(Items.STONE), 250);
        lavaCrucible(writer, "gravel", MKRecipeProvider.ingredient(Items.GRAVEL), 250);
        lavaCrucible(writer, "netherrack", MKRecipeProvider.ingredient(Items.NETHERRACK), 500);
        waterCrucible(writer, "saplings", MKRecipeProvider.ingredient(ItemTags.f_13180_), 100);
        waterCrucible(writer, "leaves", MKRecipeProvider.ingredient(ItemTags.f_13143_), 250);
        waterCrucible(writer, "small_flowers", MKRecipeProvider.ingredient(ItemTags.f_13145_), 100);
        waterCrucible(writer, "tall_flowers", MKRecipeProvider.ingredient(ItemTags.f_13148_), 200);
        waterCrucible(writer, "mushrooms", MKRecipeProvider.ingredient(Items.MUSHROOMS), 100);
        waterCrucible(writer, "lily_pad", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42094_), 150);
        waterCrucible(writer, "sugar_cane", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41909_), 100);
        waterCrucible(writer, "vine", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42029_), 100);
        waterCrucible(writer, "seeds_and_spores", SPORES_AND_SEEDS, 50);
        waterCrucible(writer, "seeds", MKRecipeProvider.ingredient(Items.SEEDS), 50);
        waterCrucible(
            writer, "grass", MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_41864_, net.minecraft.world.item.Items.f_42210_}), 100
        );
        waterCrucible(writer, "grass_block", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42276_), 150);
        waterCrucible(
            writer,
            "sweet_berries",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42780_, net.minecraft.world.item.Items.f_151079_}),
            50
        );
        waterCrucible(writer, "melon_slice", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42575_), 50);
        waterCrucible(writer, "potato", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42620_), 100);
        waterCrucible(writer, "carrot", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42619_), 100);
        waterCrucible(writer, "beetroot", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42732_), 100);
        waterCrucible(writer, "apple", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42410_), 100);
        waterCrucible(writer, "cactus", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41982_), 250);
        waterCrucible(writer, "pumpkin", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42046_), 250);
        waterCrucible(writer, "melon", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42028_), 250);
        waterCrucible(writer, "seagrass", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41867_), 100);
        waterCrucible(writer, "sea_pickle", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41868_), 200);
        waterCrucible(writer, "moss", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_151016_), 150);
        waterCrucible(writer, "moss_carpet", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_151015_), 100);
        waterCrucible(writer, "spore_blossom", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_151014_), 150);
    }

    private static void lavaCrucible(Consumer<FinishedRecipe> writer, String id, Ingredient ingredient, int volume) {
        writer.accept(
            new FinishedCrucibleRecipe(
                modLoc("lava_crucible/" + id), (RecipeSerializer<?>)ERecipeSerializers.LAVA_CRUCIBLE.get(), ingredient, Fluids.f_76195_, volume
            )
        );
    }

    private static void waterCrucible(Consumer<FinishedRecipe> writer, String id, Ingredient ingredient, int volume) {
        writer.accept(
            new FinishedCrucibleRecipe(
                modLoc("water_crucible/" + id), (RecipeSerializer<?>)ERecipeSerializers.WATER_CRUCIBLE.get(), ingredient, Fluids.f_76193_, volume
            )
        );
    }

    private static void hammerRecipes(Consumer<FinishedRecipe> writer) {
        hammerRecipe(
            writer,
            "gravel",
            MKRecipeProvider.ingredient(
                new ItemLike[]{
                    net.minecraft.world.item.Items.f_42594_,
                    net.minecraft.world.item.Items.f_42064_,
                    net.minecraft.world.item.Items.f_41958_,
                    net.minecraft.world.item.Items.f_42170_
                }
            ),
            Blocks.f_49994_
        );
        hammerRecipe(writer, "sand", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41832_), Blocks.f_49992_);
        hammerRecipe(
            writer,
            "dust",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_41830_, net.minecraft.world.item.Items.f_41831_}),
            (ItemLike)EBlocks.DUST.get()
        );
        hammerRecipe(
            writer,
            "crushed_deepslate",
            MKRecipeProvider.ingredient(new ItemLike[]{Blocks.f_152550_, Blocks.f_152551_}),
            (ItemLike)EBlocks.CRUSHED_DEEPSLATE.get()
        );
        hammerRecipe(writer, "crushed_netherrack", MKRecipeProvider.ingredient(Blocks.f_50134_), (ItemLike)EBlocks.CRUSHED_NETHERRACK.get());
        hammerRecipe(writer, "crushed_blackstone", MKRecipeProvider.ingredient(Blocks.f_50730_), (ItemLike)EBlocks.CRUSHED_BLACKSTONE.get());
        hammerRecipe(writer, "crushed_end_stone", MKRecipeProvider.ingredient(Blocks.f_50259_), (ItemLike)EBlocks.CRUSHED_END_STONE.get());
        hammerRecipe(writer, "red_sand", MKRecipeProvider.ingredient(EBlocks.CRUSHED_NETHERRACK), Blocks.f_49993_);
        hammerRecipe(
            writer,
            "crushing_sandstone",
            MKRecipeProvider.ingredient(
                new ItemLike[]{
                    net.minecraft.world.item.Items.f_41856_,
                    net.minecraft.world.item.Items.f_41858_,
                    net.minecraft.world.item.Items.f_41857_,
                    net.minecraft.world.item.Items.f_41993_
                }
            ),
            net.minecraft.world.item.Items.f_41830_
        );
        hammerRecipe(
            writer,
            "crushing_red_sandstone",
            MKRecipeProvider.ingredient(
                new ItemLike[]{
                    net.minecraft.world.item.Items.f_42252_,
                    net.minecraft.world.item.Items.f_42254_,
                    net.minecraft.world.item.Items.f_42253_,
                    net.minecraft.world.item.Items.f_41992_
                }
            ),
            net.minecraft.world.item.Items.f_41831_
        );
        hammerRecipe(
            writer, "crushing_stone_bricks", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42018_), net.minecraft.world.item.Items.f_42020_
        );
        hammerRecipe(
            writer,
            "stone_pebbles",
            MKRecipeProvider.ingredient(
                new ItemLike[]{
                    net.minecraft.world.item.Items.f_41905_,
                    net.minecraft.world.item.Items.f_42018_,
                    net.minecraft.world.item.Items.f_42021_,
                    net.minecraft.world.item.Items.f_42020_
                }
            ),
            (ItemLike)EItems.STONE_PEBBLE.get(),
            new UniformGenerator(ConstantValue.m_165692_(1.0F), ConstantValue.m_165692_(6.0F))
        );
        hammerRecipe(
            writer,
            "basalt",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42052_, net.minecraft.world.item.Items.f_151026_}),
            net.minecraft.world.item.Items.f_42051_
        );
        hammerRecipe(
            writer,
            "wood_chippings",
            MKRecipeProvider.ingredient(ItemTags.f_13182_),
            (ItemLike)EItems.WOOD_CHIPPINGS.get(),
            new UniformGenerator(ConstantValue.m_165692_(3.0F), ConstantValue.m_165692_(8.0F))
        );
        hammerRecipe(writer, "tube_coral", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42285_), net.minecraft.world.item.Items.f_42290_);
        hammerRecipe(writer, "brain_coral", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42286_), net.minecraft.world.item.Items.f_42291_);
        hammerRecipe(writer, "bubble_coral", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42287_), net.minecraft.world.item.Items.f_42292_);
        hammerRecipe(writer, "fire_coral", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42288_), net.minecraft.world.item.Items.f_42293_);
        hammerRecipe(writer, "horn_coral", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42289_), net.minecraft.world.item.Items.f_42294_);
        hammerRecipe(writer, "tube_coral_fan", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42290_), net.minecraft.world.item.Items.f_42300_);
        hammerRecipe(writer, "brain_coral_fan", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42291_), net.minecraft.world.item.Items.f_42301_);
        hammerRecipe(writer, "bubble_coral_fan", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42292_), net.minecraft.world.item.Items.f_42302_);
        hammerRecipe(writer, "fire_coral_fan", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42293_), net.minecraft.world.item.Items.f_42356_);
        hammerRecipe(writer, "horn_coral_fan", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42294_), net.minecraft.world.item.Items.f_42357_);
        hammerRecipe(
            writer,
            "prismarine",
            MKRecipeProvider.ingredient(
                new ItemLike[]{net.minecraft.world.item.Items.f_42192_, net.minecraft.world.item.Items.f_42193_, net.minecraft.world.item.Items.f_42194_}
            ),
            net.minecraft.world.item.Items.f_42695_,
            UniformGenerator.m_165780_(1.0F, 4.0F)
        );
        hammerRecipe(
            writer,
            "pointed_dripstone",
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_151054_),
            net.minecraft.world.item.Items.f_151087_,
            UniformGenerator.m_165780_(2.0F, 4.0F)
        );
    }

    private static void compressedHammerRecipes(Consumer<FinishedRecipe> writer) {
        compressedHammerRecipe(
            writer,
            net.minecraft.world.item.Items.f_41832_,
            MKRecipeProvider.ingredient(
                new TagKey[]{
                    ECompressedBlocks.COMPRESSED_COBBLESTONE.getTag(),
                    ECompressedBlocks.COMPRESSED_DIORITE.getTag(),
                    ECompressedBlocks.COMPRESSED_GRANITE.getTag(),
                    ECompressedBlocks.COMPRESSED_ANDESITE.getTag()
                }
            )
        );
        compressedHammerRecipe(writer, net.minecraft.world.item.Items.f_41830_, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_GRAVEL.getTag()));
        compressedHammerRecipe(writer, (ItemLike)EItems.DUST.get(), MKRecipeProvider.ingredient(EItemTags.COMPRESSED_SANDS));
        compressedHammerRecipe(
            writer,
            (ItemLike)EItems.CRUSHED_DEEPSLATE.get(),
            MKRecipeProvider.ingredient(new TagKey[]{ECompressedBlocks.COMPRESSED_DEEPSLATE.getTag(), ECompressedBlocks.COMPRESSED_COBBLED_DEEPSLATE.getTag()})
        );
        compressedHammerRecipe(writer, (ItemLike)EItems.CRUSHED_NETHERRACK.get(), MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_NETHERRACK.getTag()));
        compressedHammerRecipe(writer, (ItemLike)EItems.CRUSHED_BLACKSTONE.get(), MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_BLACKSTONE.getTag()));
        compressedHammerRecipe(writer, (ItemLike)EItems.CRUSHED_END_STONE.get(), MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_END_STONE.getTag()));
        compressedHammerRecipe(
            writer, net.minecraft.world.item.Items.f_41831_, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_CRUSHED_NETHERRACK.getTag())
        );
    }

    private static void compressedHammerRecipe(Consumer<FinishedRecipe> writer, ItemLike result, Ingredient block) {
        writer.accept(
            new FinishedCompressedHammerRecipe(
                modLoc("compressed_hammer/" + MKRecipeProvider.path(result)), block, result.m_5456_(), ConstantValue.m_165692_(9.0F)
            )
        );
    }

    private static void hammerRecipe(Consumer<FinishedRecipe> writer, String name, Ingredient block, ItemLike result) {
        hammerRecipe(writer, name, block, result, ConstantValue.m_165692_(1.0F));
    }

    private static void hammerRecipe(Consumer<FinishedRecipe> writer, String name, Ingredient block, ItemLike result, NumberProvider resultAmount) {
        writer.accept(new FinishedHammerRecipe(modLoc("hammer/" + name), block, result.m_5456_(), resultAmount));
    }

    private static void crookRecipes(Consumer<FinishedRecipe> writer) {
        crookRecipe(writer, "silkworm", BlockPredicate.blockTag(BlockTags.f_13035_), (ItemLike)EItems.SILK_WORM.get(), 0.01F);
        BlockPredicate fullyInfestedLeaves = BlockPredicate.blockState(
            (Block)EBlocks.INFESTED_LEAVES.get(), Builder.m_67693_().m_67703_(InfestedLeavesBlock.FULLY_INFESTED, true).m_67706_()
        );
        crookRecipe(writer, "silkworm_bonus", fullyInfestedLeaves, (ItemLike)EItems.SILK_WORM.get(), 0.01F);
        crookRecipe(writer, "string_roll_1", fullyInfestedLeaves, net.minecraft.world.item.Items.f_42401_, 0.4F);
        crookRecipe(writer, "string_roll_2", fullyInfestedLeaves, net.minecraft.world.item.Items.f_42401_, 0.1F);
    }

    private static void crookRecipe(Consumer<FinishedRecipe> writer, String name, BlockPredicate blockPredicate, ItemLike result, float chance) {
        writer.accept(new FinishedCrookRecipe(modLoc("crook/" + name), blockPredicate, result.m_5456_(), chance));
    }

    private static void crucibleHeatSources(Consumer<FinishedRecipe> writer) {
        crucibleHeatSource(writer, Blocks.f_50081_, 1);
        crucibleHeatSource(writer, Blocks.f_50082_, 1);
        crucibleHeatSource(writer, Blocks.f_50681_, 1);
        crucibleHeatSource(writer, Blocks.f_50139_, 2);
        crucibleHeatSource(writer, Blocks.f_50140_, 2);
        crucibleHeatSource(writer, Blocks.f_50682_, 2);
        crucibleHeatSource(writer, Blocks.f_49991_, 3);
        crucibleHeatSource(writer, Blocks.f_50083_, 5);
        crucibleHeatSource(writer, Blocks.f_50084_, 5);
        crucibleHeatSource(
            writer, "lit_campfire", BlockPredicate.blockState(Blocks.f_50683_, Builder.m_67693_().m_67703_(CampfireBlock.f_51227_, true).m_67706_()), 2
        );
        crucibleHeatSource(
            writer, "lit_soul_campfire", BlockPredicate.blockState(Blocks.f_50684_, Builder.m_67693_().m_67703_(CampfireBlock.f_51227_, true).m_67706_()), 2
        );
    }

    private static void crucibleHeatSource(Consumer<FinishedRecipe> writer, Block block, int heatValue) {
        crucibleHeatSource(writer, BuiltInRegistries.f_256975_.m_7981_(block).m_135815_(), BlockPredicate.singleBlock(block), heatValue);
    }

    private static void crucibleHeatSource(Consumer<FinishedRecipe> writer, String name, BlockPredicate blockPredicate, int heatValue) {
        writer.accept(new FinishedCrucibleHeatRecipe(modLoc("crucible_heat_source/" + name), blockPredicate, heatValue));
    }

    private static void barrelCompostRecipes(Consumer<FinishedRecipe> writer) {
        barrelCompost(writer, "saplings", MKRecipeProvider.ingredient(ItemTags.f_13180_), 125);
        barrelCompost(writer, "leaves", MKRecipeProvider.ingredient(ItemTags.f_13143_), 125);
        barrelCompost(writer, "small_flowers", MKRecipeProvider.ingredient(ItemTags.f_13145_), 100);
        barrelCompost(writer, "tall_flowers", MKRecipeProvider.ingredient(ItemTags.f_13148_), 150);
        barrelCompost(writer, "mushrooms", MKRecipeProvider.ingredient(Items.MUSHROOMS), 100);
        barrelCompost(writer, "lily_pad", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42094_), 100);
        barrelCompost(writer, "sugar_cane", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41909_), 80);
        barrelCompost(writer, "vine", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42029_), 100);
        barrelCompost(
            writer, "grass", MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_41864_, net.minecraft.world.item.Items.f_41865_}), 100
        );
        barrelCompost(
            writer,
            "tall_grass",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42210_, net.minecraft.world.item.Items.f_42211_}),
            150
        );
        barrelCompost(writer, "seagrass", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41867_), 80);
        barrelCompost(writer, "nether_wart", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42588_), 100);
        barrelCompost(writer, "seeds", MKRecipeProvider.ingredient(Items.SEEDS), 80);
        barrelCompost(writer, "wheat", MKRecipeProvider.ingredient(Items.CROPS_WHEAT), 80);
        barrelCompost(
            writer,
            "berries",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42780_, net.minecraft.world.item.Items.f_151079_}),
            80
        );
        barrelCompost(writer, "melon", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42028_), 200);
        barrelCompost(writer, "cake", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42502_), 500);
        barrelCompost(writer, "pumpkin", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42046_), 500);
        barrelCompost(writer, "carrots", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42619_), 100);
        barrelCompost(
            writer,
            "potatoes",
            MKRecipeProvider.ingredient(
                new ItemLike[]{net.minecraft.world.item.Items.f_42620_, net.minecraft.world.item.Items.f_42674_, net.minecraft.world.item.Items.f_42675_}
            ),
            80
        );
        barrelCompost(writer, "beetroot", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42732_), 80);
        barrelCompost(writer, "moss_block", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_151016_), 150);
        barrelCompost(writer, "moss_carpet", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_151015_), 100);
        barrelCompost(writer, "spores_and_seeds", SPORES_AND_SEEDS, 80);
        barrelCompost(writer, "bamboo", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41911_), 100);
        barrelCompost(writer, "cactus", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41982_), 125);
        barrelCompost(writer, "dead_bush", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41866_), 80);
        barrelCompost(writer, "chorus_flower", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42003_), 150);
        barrelCompost(writer, "chorus_fruit", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42730_), 80);
        barrelCompost(writer, "chorus_plant", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42002_), 150);
        barrelCompost(
            writer, "kelp", MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_41910_, net.minecraft.world.item.Items.f_42576_}), 80
        );
        barrelCompost(writer, "sea_pickle", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41868_), 80);
        barrelCompost(writer, "spore_blossom", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_151014_), 125);
        barrelCompost(writer, "weeping_vines", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41907_), 100);
        barrelCompost(writer, "twisting_vines", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41908_), 100);
        barrelCompost(writer, "wood_chippings", MKRecipeProvider.ingredient(EItems.WOOD_CHIPPINGS), 125);
        barrelCompost(writer, "rotten_flesh", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42583_), 100);
        barrelCompost(writer, "spider_eye", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42591_), 80);
        barrelCompost(writer, "fermented_spider_eye", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42592_), 100);
        barrelCompost(writer, "string", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42401_), 40);
        barrelCompost(writer, "rabbit_foot", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42648_), 100);
        barrelCompost(
            writer, "pork", MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42485_, net.minecraft.world.item.Items.f_42486_}), 150
        );
        barrelCompost(
            writer, "beef", MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42579_, net.minecraft.world.item.Items.f_42580_}), 150
        );
        barrelCompost(
            writer,
            "chicken",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42581_, net.minecraft.world.item.Items.f_42582_}),
            125
        );
        barrelCompost(
            writer,
            "mutton",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42658_, net.minecraft.world.item.Items.f_42659_}),
            125
        );
        barrelCompost(
            writer,
            "salmon",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42527_, net.minecraft.world.item.Items.f_42531_}),
            125
        );
        barrelCompost(
            writer,
            "rabbit",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42697_, net.minecraft.world.item.Items.f_42698_}),
            100
        );
        barrelCompost(
            writer, "cod", MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42526_, net.minecraft.world.item.Items.f_42530_}), 100
        );
        barrelCompost(writer, "tropical_fish", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42528_), 80);
        barrelCompost(writer, "pufferfish", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42529_), 80);
        barrelCompost(writer, "egg", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42521_), 100);
        barrelCompost(writer, "melon_slice", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42575_), 40);
        barrelCompost(
            writer, "silk_worms", MKRecipeProvider.ingredient(new ItemLike[]{(ItemLike)EItems.SILK_WORM.get(), (ItemLike)EItems.COOKED_SILK_WORM.get()}), 40
        );
        barrelCompost(writer, "apple", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42410_), 100);
        barrelCompost(writer, "cookie", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42572_), 100);
        barrelCompost(writer, "pumpkin_pie", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42687_), 150);
        barrelCompost(writer, "bread", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42406_), 125);
        barrelCompost(writer, "mushroom_stew", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42400_), 200);
        barrelCompost(writer, "suspicious_stew", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42718_), 200);
        barrelCompost(writer, "beetroot_soup", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42734_), 150);
        barrelCompost(writer, "rabbit_stew", MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42699_), 200);
        barrelCompost(
            writer,
            "golden_apples",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42436_, net.minecraft.world.item.Items.f_42437_}),
            1000
        );
        barrelCompost(
            writer,
            "golden_carrot",
            MKRecipeProvider.ingredient(new ItemLike[]{net.minecraft.world.item.Items.f_42677_, net.minecraft.world.item.Items.f_42677_}),
            500
        );
    }

    private static void barrelCompost(Consumer<FinishedRecipe> writer, String id, Ingredient ingredient, int volume) {
        writer.accept(new FinishedBarrelCompostRecipe(modLoc("barrel_compost/" + id), ingredient, volume));
    }

    private static void barrelMixingRecipes(Consumer<FinishedRecipe> writer) {
        barrelMixing(writer, MKRecipeProvider.ingredient((ItemLike)EItems.DUST.get()), Fluids.f_76193_, net.minecraft.world.item.Items.f_41983_);
        barrelMixing(writer, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42455_), Fluids.f_76193_, net.minecraft.world.item.Items.f_42204_);
        barrelMixing(
            writer,
            "_from_porcelain_bucket",
            MKRecipeProvider.ingredient((ItemLike)EItems.PORCELAIN_MILK_BUCKET.get()),
            Fluids.f_76193_,
            net.minecraft.world.item.Items.f_42204_
        );
        barrelFluidMixing(writer, Fluids.f_76193_, (Fluid)ForgeMod.MILK.get(), net.minecraft.world.item.Items.f_42204_, true);
        barrelMixing(writer, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42452_), Fluids.f_76193_, net.minecraft.world.item.Items.f_41980_);
        barrelFluidMixing(writer, Fluids.f_76193_, Fluids.f_76195_, net.minecraft.world.item.Items.f_41905_, false);
        barrelFluidMixing(writer, (Fluid)EFluids.WITCH_WATER.get(), Fluids.f_76195_, net.minecraft.world.item.Items.f_42048_, true);
        barrelFluidMixing(writer, Fluids.f_76195_, (Fluid)EFluids.WITCH_WATER.get(), net.minecraft.world.item.Items.f_42755_, true);
        barrelMixing(writer, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42525_), Fluids.f_76195_, net.minecraft.world.item.Items.f_42102_);
        barrelFluidMixing(writer, Fluids.f_76195_, Fluids.f_76193_, net.minecraft.world.item.Items.f_41999_, false);
        barrelMixing(writer, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42518_), Fluids.f_76195_, net.minecraft.world.item.Items.f_42542_);
        barrelMixing(writer, MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_42049_), Fluids.f_76195_, net.minecraft.world.item.Items.f_42050_);
        barrelMixing(
            writer,
            MKRecipeProvider.ingredient(net.minecraft.world.item.Items.f_41830_),
            (Fluid)EFluids.WITCH_WATER.get(),
            net.minecraft.world.item.Items.f_42049_
        );
    }

    private static void barrelMixing(Consumer<FinishedRecipe> writer, Ingredient ingredient, Fluid fluidType, Item result) {
        barrelMixing(writer, "", ingredient, fluidType, result);
    }

    private static void barrelMixing(Consumer<FinishedRecipe> writer, String suffix, Ingredient ingredient, Fluid fluidType, Item result) {
        writer.accept(new FinishedBarrelMixingRecipe(modLoc("barrel_mixing/" + MKRecipeProvider.path(result) + suffix), ingredient, fluidType, 1000, result));
    }

    private static void barrelFluidMixing(Consumer<FinishedRecipe> writer, Fluid base, Fluid additive, Item result, boolean consumesAdditive) {
        writer.accept(
            new FinishedBarrelFluidMixingRecipe(modLoc("barrel_fluid_mixing/" + MKRecipeProvider.path(result)), base, 1000, additive, result, consumesAdditive)
        );
    }

    private static void fluidTransformationRecipes(Consumer<FinishedRecipe> writer) {
        writer.accept(
            new FinishedFluidTransformationRecipe(
                modLoc("barrel_fluid_transformation/witch_water"),
                Fluids.f_76193_,
                (Fluid)EFluids.WITCH_WATER.get(),
                2822231,
                BlockPredicate.singleBlock(Blocks.f_50195_),
                WeightedList.<BlockState>builder().add(50, Blocks.f_50073_.m_49966_()).add(50, Blocks.f_50072_.m_49966_()).build(),
                1700
            )
        );
    }

    static ResourceLocation modLoc(String path) {
        return new ResourceLocation("exdeorum", path);
    }

    static ICondition tagNotEmpty(TagKey<Item> tag) {
        return new NotCondition(new TagEmptyCondition(tag.f_203868_()));
    }

    static ICondition modInstalled(String modid) {
        return new ModLoadedCondition(modid);
    }

    static ICondition modNotInstalled(String modid) {
        return new NotCondition(modInstalled(modid));
    }

    static NumberProvider compressedMultiplier(NumberProvider resultAmount) {
        if (resultAmount instanceof BinomialDistributionGenerator binomial) {
            return BinomialDistributionGenerator.m_165659_(
                (int)((ConstantValue)binomial.f_165653_).f_165688_ * 7, ((ConstantValue)binomial.f_165654_).f_165688_
            );
        } else {
            throw new IllegalArgumentException("Unable to multiply type " + resultAmount.getClass());
        }
    }
}
