package thedarkcolour.exdeorum.data.recipe;

import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraftforge.common.crafting.ConditionalRecipe;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.registries.RegistryObject;
import thedarkcolour.exdeorum.data.ModCompatData;
import thedarkcolour.exdeorum.recipe.sieve.FinishedCompressedSieveRecipe;
import thedarkcolour.exdeorum.recipe.sieve.FinishedSieveRecipe;
import thedarkcolour.exdeorum.registry.ECompressedBlocks;
import thedarkcolour.exdeorum.registry.EItems;
import thedarkcolour.exdeorum.tag.EItemTags;
import thedarkcolour.modkit.data.MKRecipeProvider;

class SieveRecipes {
    private static final Ingredient DIRT = MKRecipeProvider.ingredient(Items.f_42329_);
    private static final Ingredient GRAVEL = MKRecipeProvider.ingredient(Items.f_41832_);
    private static final Ingredient SAND = MKRecipeProvider.ingredient(Items.f_41830_);
    private static final Ingredient DUST = MKRecipeProvider.ingredient((ItemLike)EItems.DUST.get());
    private static final Ingredient RED_SAND = MKRecipeProvider.ingredient(Items.f_41831_);
    private static final Ingredient CRUSHED_DEEPSLATE = MKRecipeProvider.ingredient((ItemLike)EItems.CRUSHED_DEEPSLATE.get());
    private static final Ingredient CRUSHED_BLACKSTONE = MKRecipeProvider.ingredient((ItemLike)EItems.CRUSHED_BLACKSTONE.get());
    private static final Ingredient CRUSHED_NETHERRACK = MKRecipeProvider.ingredient((ItemLike)EItems.CRUSHED_NETHERRACK.get());
    private static final Ingredient SOUL_SAND = MKRecipeProvider.ingredient(Items.f_42049_);
    private static final Ingredient CRUSHED_END_STONE = MKRecipeProvider.ingredient(EItems.CRUSHED_END_STONE);
    private static final Ingredient MOSS_BLOCK = MKRecipeProvider.ingredient(Items.f_151016_);
    private static final Map<Ingredient, Ingredient> COMPRESSED_VARIANTS = ImmutableMap.builder()
        .put(DIRT, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_DIRT.getTag()))
        .put(GRAVEL, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_GRAVEL.getTag()))
        .put(SAND, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_SAND.getTag()))
        .put(DUST, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_DUST.getTag()))
        .put(RED_SAND, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_RED_SAND.getTag()))
        .put(CRUSHED_DEEPSLATE, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_CRUSHED_DEEPSLATE.getTag()))
        .put(CRUSHED_BLACKSTONE, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_CRUSHED_BLACKSTONE.getTag()))
        .put(CRUSHED_NETHERRACK, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_CRUSHED_NETHERRACK.getTag()))
        .put(SOUL_SAND, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_SOUL_SAND.getTag()))
        .put(CRUSHED_END_STONE, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_CRUSHED_END_STONE.getTag()))
        .put(MOSS_BLOCK, MKRecipeProvider.ingredient(ECompressedBlocks.COMPRESSED_MOSS_BLOCK.getTag()))
        .build();

    static void sieveRecipes(Consumer<FinishedRecipe> writer) {
        List<RegistryObject<Item>> allMeshes = List.of(
            EItems.STRING_MESH, EItems.FLINT_MESH, EItems.IRON_MESH, EItems.GOLDEN_MESH, EItems.DIAMOND_MESH, EItems.NETHERITE_MESH
        );
        forMesh(writer, DIRT, EItems.STRING_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(7, 0.6F));
            drops.add(Items.f_42484_, chance(0.25F));
            drops.add(Items.f_42404_, chance(0.125F));
            drops.add(Items.f_42578_, chance(0.1F));
            drops.add(Items.f_42577_, chance(0.1F));
            drops.add(Items.f_42733_, chance(0.1F));
            drops.add(Items.f_42620_, chance(0.1F));
            drops.add(Items.f_42619_, chance(0.1F));
            drops.add((Item)EItems.GRASS_SEEDS.get(), chance(0.1F));
            drops.add((Item)EItems.MYCELIUM_SPORES.get(), chance(0.03F));
            drops.add(Items.f_41909_, chance(0.1F));
            drops.add(Items.f_42675_, chance(0.05F));
            drops.add(Items.f_41911_, chance(0.04F));
        });
        forMesh(writer, DIRT, EItems.FLINT_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(7, 0.6F));
            drops.add(Items.f_42484_, chance(0.3F));
            drops.add((Item)EItems.ANDESITE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(7, 0.4F));
            drops.add((Item)EItems.GRANITE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(7, 0.4F));
            drops.add((Item)EItems.DIORITE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(7, 0.4F));
            drops.add(Items.f_42404_, chance(0.15F));
            drops.add(Items.f_42578_, chance(0.12F));
            drops.add(Items.f_42577_, chance(0.12F));
            drops.add(Items.f_42620_, chance(0.13F));
            drops.add(Items.f_42619_, chance(0.13F));
            drops.add((Item)EItems.GRASS_SEEDS.get(), chance(0.15F));
            drops.add((Item)EItems.MYCELIUM_SPORES.get(), chance(0.05F));
            drops.add(Items.f_41909_, chance(0.15F));
            drops.add(Items.f_42675_, chance(0.03F));
            drops.add(Items.f_41911_, chance(0.04F));
            drops.add(Items.f_271209_, chance(0.03F));
            drops.add(Items.f_42780_, chance(0.05F));
            drops.addConditional((Item)ModCompatData.SOURCEBERRY.get(), chance(0.03F), Recipes.modInstalled("ars_nouveau"));
        });
        forMesh(writer, DIRT, EItems.IRON_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(8, 0.65F));
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.45F));
            drops.add(Items.f_42484_, chance(0.3F));
            drops.add(Items.f_42404_, chance(0.175F));
            drops.add(Items.f_42578_, chance(0.15F));
            drops.add(Items.f_42577_, chance(0.15F));
            drops.add(Items.f_42620_, chance(0.15F));
            drops.add(Items.f_42619_, chance(0.15F));
            drops.add((Item)EItems.GRASS_SEEDS.get(), chance(0.175F));
            drops.add((Item)EItems.MYCELIUM_SPORES.get(), chance(0.1F));
            drops.add(Items.f_41909_, chance(0.15F));
            drops.add(Items.f_42749_, chance(0.05F));
            drops.add(Items.f_41911_, chance(0.06F));
        });
        forMesh(writer, DIRT, EItems.GOLDEN_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(8, 0.7F));
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.55F));
            drops.add(Items.f_42484_, chance(0.2F));
            drops.add(Items.f_42404_, chance(0.2F));
            drops.add(Items.f_42578_, chance(0.165F));
            drops.add(Items.f_42577_, chance(0.165F));
            drops.add(Items.f_42620_, chance(0.175F));
            drops.add(Items.f_42619_, chance(0.175F));
            drops.add((Item)EItems.GRASS_SEEDS.get(), chance(0.25F));
            drops.add((Item)EItems.MYCELIUM_SPORES.get(), chance(0.13F));
            drops.add(Items.f_42587_, chance(0.05F));
            drops.add(Items.f_42749_, chance(0.05F));
            drops.add(Items.f_42677_, chance(0.02F));
            drops.add(Items.f_41911_, chance(0.05F));
        });
        forMesh(writer, DIRT, EItems.DIAMOND_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(8, 0.7F));
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.6F));
            drops.add(Items.f_42484_, BinomialDistributionGenerator.m_165659_(3, 0.3F));
            drops.add(Items.f_42620_, chance(0.25F));
            drops.add(Items.f_42619_, chance(0.25F));
            drops.add((Item)EItems.GRASS_SEEDS.get(), chance(0.15F));
            drops.add((Item)EItems.MYCELIUM_SPORES.get(), chance(0.1F));
            drops.add(Items.f_41911_, chance(0.06F));
        });
        forMesh(writer, DIRT, EItems.NETHERITE_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(5, 0.4F));
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.65F));
            drops.add(Items.f_42484_, BinomialDistributionGenerator.m_165659_(3, 0.4F));
            drops.add(Items.f_42620_, chance(0.3F));
            drops.add(Items.f_42619_, chance(0.3F));
            drops.add((Item)EItems.GRASS_SEEDS.get(), chance(0.2F));
            drops.add((Item)EItems.MYCELIUM_SPORES.get(), chance(0.2F));
            drops.add(Items.f_42677_, chance(0.01F));
            drops.add(Items.f_42436_, chance(0.0025F));
            drops.add(Items.f_41911_, chance(0.06F));
        });
        forMesh(writer, GRAVEL, EItems.STRING_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.4F));
            drops.add(Items.f_42484_, chance(0.2F));
            drops.add(Items.f_42413_, chance(0.1F));
            drops.add(Items.f_42534_, chance(0.03F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.08F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.1F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.03F));
            drops.add(Items.f_42415_, chance(0.02F));
            drops.add(Items.f_42616_, chance(0.01F));
            drops.add(Items.f_151049_, chance(0.01F));
            drops.addConditional((Item)EItems.ALUMINUM_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_ALUMINUM));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.03F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.ZINC_ORE_CHUNK.get(), chance(0.035F), Recipes.tagNotEmpty(EItemTags.ORES_ZINC));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.03F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.03F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
        });
        forMesh(writer, GRAVEL, EItems.FLINT_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.5F));
            drops.add((Item)EItems.ANDESITE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.4F));
            drops.add((Item)EItems.GRANITE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.4F));
            drops.add((Item)EItems.DIORITE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.4F));
            drops.add(Items.f_151087_, chance(0.15F));
            drops.add(Items.f_42484_, chance(0.25F));
            drops.add(Items.f_42413_, chance(0.125F));
            drops.add(Items.f_42534_, chance(0.05F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.1F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.12F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.04F));
            drops.add(Items.f_42415_, chance(0.03F));
            drops.add(Items.f_42616_, chance(0.015F));
            drops.add(Items.f_151049_, chance(0.015F));
            drops.addConditional((Item)EItems.ALUMINUM_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_ALUMINUM));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.055F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.ZINC_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_ZINC));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.03F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.075F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.055F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.0325F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
        });
        forMesh(writer, GRAVEL, EItems.IRON_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.5F));
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.55F));
            drops.add(Items.f_42484_, chance(0.15F));
            drops.add(Items.f_42413_, chance(0.15F));
            drops.add(Items.f_42534_, chance(0.08F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.12F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.14F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.06F));
            drops.add(Items.f_42415_, chance(0.05F));
            drops.add(Items.f_42616_, chance(0.04F));
            drops.add(Items.f_151049_, chance(0.04F));
            drops.addConditional((Item)EItems.ALUMINUM_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_ALUMINUM));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.055F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.045F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.ZINC_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_ZINC));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.045F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
        });
        forMesh(writer, GRAVEL, EItems.GOLDEN_MESH, drops -> {
            drops.add((Item)EItems.STONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.5F));
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.55F));
            drops.add(Items.f_42484_, chance(0.13F));
            drops.add(Items.f_42413_, chance(0.2F));
            drops.add(Items.f_42534_, chance(0.1F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.07F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.14F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.1F));
            drops.add(Items.f_42415_, chance(0.09F));
            drops.add(Items.f_42616_, chance(0.09F));
            drops.add(Items.f_151049_, chance(0.08F));
            drops.add(Items.f_42587_, chance(0.08F));
            drops.add(Items.f_151053_, chance(0.02F));
            drops.addConditional((Item)EItems.ALUMINUM_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_ALUMINUM));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.ZINC_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_ZINC));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
        });
        forMesh(writer, GRAVEL, EItems.DIAMOND_MESH, drops -> {
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(5, 0.6F));
            drops.add(Items.f_42484_, chance(0.05F));
            drops.add(Items.f_42413_, chance(0.06F));
            drops.add(Items.f_42534_, chance(0.11F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.07F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.15F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.08F));
            drops.add(Items.f_42415_, chance(0.08F));
            drops.add(Items.f_42616_, chance(0.07F));
            drops.add(Items.f_151049_, chance(0.06F));
            drops.addConditional((Item)EItems.ALUMINUM_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_ALUMINUM));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.ZINC_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_ZINC));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.105F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
        });
        forMesh(writer, GRAVEL, EItems.NETHERITE_MESH, drops -> {
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(6, 0.625F));
            drops.add(Items.f_42413_, chance(0.06F));
            drops.add(Items.f_42534_, chance(0.11F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.1F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.17F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.09F));
            drops.add(Items.f_42415_, chance(0.1F));
            drops.add(Items.f_42616_, chance(0.09F));
            drops.add(Items.f_151049_, chance(0.08F));
            drops.add(Items.f_42587_, chance(0.04F));
            drops.add(Items.f_151053_, chance(0.01F));
            drops.addConditional((Item)EItems.ALUMINUM_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_ALUMINUM));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.1F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.ZINC_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_ZINC));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.055F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.075F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
        });
        forMesh(writer, SAND, EItems.STRING_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.13F));
            drops.add(Items.f_42484_, chance(0.2F));
            drops.add(Items.f_41866_, chance(0.08F));
            drops.add(Items.f_42587_, chance(0.13F));
            drops.add(Items.f_42749_, chance(0.13F));
            drops.add(Items.f_41910_, chance(0.1F));
            drops.add(Items.f_41868_, chance(0.05F));
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_CRYSTAL.get(), chance(0.03F), Recipes.modInstalled("ae2"));
            drops.addConditional((Item)ModCompatData.CHARGED_CERTUS_QUARTZ_CRYSTAL.get(), chance(0.005F), Recipes.modInstalled("ae2"));
        });
        forMesh(writer, SAND, EItems.FLINT_MESH, drops -> {
            drops.add(Items.f_42484_, BinomialDistributionGenerator.m_165659_(2, 0.2F));
            drops.add(Items.f_41866_, chance(0.03F));
            drops.add(Items.f_42587_, chance(0.16F));
            drops.add(Items.f_42749_, chance(0.16F));
            drops.add((Item)EItems.RANDOM_POTTERY_SHERD.get(), chance(0.04F));
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_CRYSTAL.get(), chance(0.04F), Recipes.modInstalled("ae2"));
            drops.addConditional((Item)ModCompatData.CHARGED_CERTUS_QUARTZ_CRYSTAL.get(), chance(0.005F), Recipes.modInstalled("ae2"));
        });
        forMesh(writer, SAND, EItems.IRON_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.13F));
            drops.add(Items.f_42484_, chance(0.23F));
            drops.add(Items.f_41866_, chance(0.08F));
            drops.add(Items.f_42587_, chance(0.18F));
            drops.add(Items.f_42749_, chance(0.18F));
            drops.add(Items.f_41910_, chance(0.07F));
            drops.add(Items.f_41868_, chance(0.03F));
            drops.add(Items.f_42695_, chance(0.06F));
            drops.add(Items.f_42696_, chance(0.06F));
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_CRYSTAL.get(), chance(0.06F), Recipes.modInstalled("ae2"));
            drops.addConditional((Item)ModCompatData.CHARGED_CERTUS_QUARTZ_CRYSTAL.get(), chance(0.0125F), Recipes.modInstalled("ae2"));
        });
        forMesh(writer, SAND, EItems.GOLDEN_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.1F));
            drops.add(Items.f_42484_, chance(0.18F));
            drops.add(Items.f_41866_, chance(0.06F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(3, 0.28F));
            drops.add(Items.f_42749_, chance(0.16F));
            drops.add(Items.f_41910_, chance(0.05F));
            drops.add(Items.f_41868_, chance(0.03F));
            drops.add(Items.f_42695_, chance(0.08F));
            drops.add(Items.f_42696_, chance(0.08F));
            drops.add(Items.f_151053_, chance(0.04F));
            drops.add((Item)EItems.RANDOM_ARMOR_TRIM.get(), chance(0.02F));
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_CRYSTAL.get(), chance(0.07F), Recipes.modInstalled("ae2"));
            drops.addConditional((Item)ModCompatData.CHARGED_CERTUS_QUARTZ_CRYSTAL.get(), chance(0.015F), Recipes.modInstalled("ae2"));
        });
        forMesh(writer, SAND, EItems.DIAMOND_MESH, drops -> {
            drops.add(Items.f_42484_, chance(0.23F));
            drops.add(Items.f_42587_, chance(0.22F));
            drops.add(Items.f_42749_, chance(0.22F));
            drops.add(Items.f_42695_, chance(0.09F));
            drops.add(Items.f_42696_, chance(0.09F));
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_CRYSTAL.get(), chance(0.09F), Recipes.modInstalled("ae2"));
            drops.addConditional((Item)ModCompatData.CHARGED_CERTUS_QUARTZ_CRYSTAL.get(), chance(0.02F), Recipes.modInstalled("ae2"));
        });
        forMesh(writer, SAND, EItems.NETHERITE_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.15F));
            drops.add(Items.f_42484_, BinomialDistributionGenerator.m_165659_(2, 0.23F));
            drops.add(Items.f_42587_, chance(0.23F));
            drops.add(Items.f_42749_, chance(0.23F));
            drops.add(Items.f_41910_, chance(0.1F));
            drops.add(Items.f_41868_, chance(0.07F));
            drops.add(Items.f_42695_, chance(0.12F));
            drops.add(Items.f_42696_, chance(0.12F));
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_CRYSTAL.get(), chance(0.095F), Recipes.modInstalled("ae2"));
            drops.addConditional((Item)ModCompatData.CHARGED_CERTUS_QUARTZ_CRYSTAL.get(), chance(0.035F), Recipes.modInstalled("ae2"));
        });
        forMesh(writer, RED_SAND, EItems.STRING_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.12F));
            drops.add(Items.f_41866_, chance(0.07F));
            drops.add(Items.f_42587_, chance(0.09F));
            drops.add(Items.f_42451_, chance(0.08F));
            drops.add(Items.f_151053_, chance(0.03F));
        });
        forMesh(writer, RED_SAND, EItems.FLINT_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.12F));
            drops.add(Items.f_41866_, chance(0.07F));
            drops.add(Items.f_42587_, chance(0.12F));
            drops.add(Items.f_42451_, chance(0.09F));
            drops.add(Items.f_151053_, chance(0.04F));
        });
        forMesh(writer, RED_SAND, EItems.IRON_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.12F));
            drops.add(Items.f_41866_, chance(0.07F));
            drops.add(Items.f_42587_, chance(0.09F));
            drops.add(Items.f_42451_, chance(0.11F));
            drops.add(Items.f_151053_, chance(0.06F));
        });
        forMesh(writer, RED_SAND, EItems.GOLDEN_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.12F));
            drops.add(Items.f_41866_, chance(0.07F));
            drops.add(Items.f_42587_, chance(0.19F));
            drops.add(Items.f_42451_, chance(0.07F));
            drops.add(Items.f_151053_, chance(0.11F));
        });
        forMesh(writer, RED_SAND, EItems.DIAMOND_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.1F));
            drops.add(Items.f_41866_, chance(0.03F));
            drops.add(Items.f_42587_, chance(0.14F));
            drops.add(Items.f_42451_, chance(0.14F));
            drops.add(Items.f_151053_, chance(0.08F));
        });
        forMesh(writer, RED_SAND, EItems.NETHERITE_MESH, drops -> {
            drops.add(Items.f_41982_, chance(0.12F));
            drops.add(Items.f_42587_, chance(0.15F));
            drops.add(Items.f_42451_, chance(0.17F));
            drops.add(Items.f_151053_, chance(0.1F));
        });
        forMesh(writer, DUST, EItems.STRING_MESH, drops -> {
            drops.add(Items.f_42403_, chance(0.1F));
            drops.add(Items.f_42499_, chance(0.1F));
            drops.add(Items.f_42451_, chance(0.06F));
            drops.add(Items.f_42525_, chance(0.04F));
            drops.add(Items.f_42593_, chance(0.03F));
            drops.addConditional((Item)ModCompatData.GRAINS_OF_INFINITY.get(), chance(0.06F), Recipes.ENDERIO);
            drops.addConditional((Item)ModCompatData.YELLORIUM_DUST.get(), chance(0.05F), Recipes.EXTREME_REACTORS);
            drops.addConditional((Item)ModCompatData.SKY_STONE_DUST.get(), chance(0.06F), Recipes.AE2);
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_DUST.get(), chance(0.06F), Recipes.AE2);
        });
        forMesh(writer, DUST, EItems.FLINT_MESH, drops -> {
            drops.add(Items.f_42403_, chance(0.11F));
            drops.add(Items.f_42499_, chance(0.11F));
            drops.add(Items.f_42451_, chance(0.09F));
            drops.add(Items.f_42525_, chance(0.07F));
            drops.add(Items.f_42593_, chance(0.04F));
            drops.addConditional((Item)ModCompatData.GRAINS_OF_INFINITY.get(), chance(0.07F), Recipes.ENDERIO);
            drops.addConditional((Item)ModCompatData.YELLORIUM_DUST.get(), chance(0.055F), Recipes.EXTREME_REACTORS);
            drops.addConditional((Item)ModCompatData.SKY_STONE_DUST.get(), chance(0.07F), Recipes.AE2);
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_DUST.get(), chance(0.07F), Recipes.AE2);
        });
        forMesh(writer, DUST, EItems.IRON_MESH, drops -> {
            drops.add(Items.f_42403_, chance(0.13F));
            drops.add(Items.f_42499_, chance(0.12F));
            drops.add(Items.f_42451_, chance(0.1F));
            drops.add(Items.f_42525_, chance(0.09F));
            drops.add(Items.f_42593_, chance(0.05F));
            drops.add(Items.f_42749_, chance(0.06F));
            drops.addConditional((Item)ModCompatData.GRAINS_OF_INFINITY.get(), chance(0.09F), Recipes.ENDERIO);
            drops.addConditional((Item)ModCompatData.YELLORIUM_DUST.get(), chance(0.08F), Recipes.EXTREME_REACTORS);
            drops.addConditional((Item)ModCompatData.SKY_STONE_DUST.get(), chance(0.075F), Recipes.AE2);
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_DUST.get(), chance(0.075F), Recipes.AE2);
        });
        forMesh(writer, DUST, EItems.GOLDEN_MESH, drops -> {
            drops.add(Items.f_42403_, chance(0.13F));
            drops.add(Items.f_42499_, chance(0.11F));
            drops.add(Items.f_42451_, chance(0.12F));
            drops.add(Items.f_42525_, chance(0.11F));
            drops.add(Items.f_42593_, chance(0.06F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(2, 0.18F));
            drops.add(Items.f_151053_, chance(0.02F));
            drops.addConditional((Item)ModCompatData.GRAINS_OF_INFINITY.get(), chance(0.11F), Recipes.ENDERIO);
            drops.addConditional((Item)ModCompatData.YELLORIUM_DUST.get(), chance(0.1F), Recipes.EXTREME_REACTORS);
            drops.addConditional((Item)ModCompatData.SKY_STONE_DUST.get(), chance(0.08F), Recipes.AE2);
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_DUST.get(), chance(0.08F), Recipes.AE2);
        });
        forMesh(writer, DUST, EItems.DIAMOND_MESH, drops -> {
            drops.add(Items.f_42403_, chance(0.14F));
            drops.add(Items.f_42499_, chance(0.1F));
            drops.add(Items.f_42451_, chance(0.12F));
            drops.add(Items.f_42525_, chance(0.11F));
            drops.add(Items.f_42593_, chance(0.06F));
            drops.add(Items.f_42587_, chance(0.08F));
            drops.addConditional((Item)ModCompatData.GRAINS_OF_INFINITY.get(), chance(0.12F), Recipes.ENDERIO);
            drops.addConditional((Item)ModCompatData.YELLORIUM_DUST.get(), chance(0.12F), Recipes.EXTREME_REACTORS);
            drops.addConditional((Item)ModCompatData.SKY_STONE_DUST.get(), chance(0.1F), Recipes.AE2);
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_DUST.get(), chance(0.1F), Recipes.AE2);
        });
        forMesh(writer, DUST, EItems.NETHERITE_MESH, drops -> {
            drops.add(Items.f_42403_, chance(0.14F));
            drops.add(Items.f_42499_, chance(0.13F));
            drops.add(Items.f_42451_, chance(0.14F));
            drops.add(Items.f_42525_, chance(0.15F));
            drops.add(Items.f_42593_, chance(0.1F));
            drops.add(Items.f_42587_, chance(0.08F));
            drops.add(Items.f_42749_, chance(0.08F));
            drops.addConditional((Item)ModCompatData.GRAINS_OF_INFINITY.get(), chance(0.135F), Recipes.ENDERIO);
            drops.addConditional((Item)ModCompatData.YELLORIUM_DUST.get(), chance(0.14F), Recipes.EXTREME_REACTORS);
            drops.addConditional((Item)ModCompatData.SKY_STONE_DUST.get(), chance(0.11F), Recipes.AE2);
            drops.addConditional((Item)ModCompatData.CERTUS_QUARTZ_DUST.get(), chance(0.11F), Recipes.AE2);
        });
        forMesh(writer, CRUSHED_DEEPSLATE, EItems.STRING_MESH, drops -> {
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.5F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.12F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.12F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.08F));
            drops.add(Items.f_151049_, chance(0.05F));
            drops.add(Items.f_42415_, chance(0.04F));
            drops.add(Items.f_42534_, chance(0.04F));
            drops.add(Items.f_42616_, chance(0.03F));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.PLATINUM_ORE_CHUNK.get(), chance(0.03F), Recipes.tagNotEmpty(EItemTags.ORES_PLATINUM));
            drops.addConditional((Item)EItems.URANIUM_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_URANIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
            drops.addConditional((Item)EItems.LITHIUM_ORE_CHUNK.get(), chance(0.045F), Recipes.tagNotEmpty(EItemTags.ORES_LITHIUM));
        });
        forMesh(writer, CRUSHED_DEEPSLATE, EItems.FLINT_MESH, drops -> {
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.5F));
            drops.add((Item)EItems.TUFF_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.4F));
            drops.add((Item)EItems.CALCITE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.4F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.4F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.11F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.13F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.08F));
            drops.add(Items.f_151049_, chance(0.06F));
            drops.add(Items.f_42415_, chance(0.05F));
            drops.add(Items.f_42534_, chance(0.05F));
            drops.add(Items.f_42616_, chance(0.04F));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.PLATINUM_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_PLATINUM));
            drops.addConditional((Item)EItems.URANIUM_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_URANIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.1F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
            drops.addConditional((Item)EItems.LITHIUM_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_LITHIUM));
        });
        forMesh(writer, CRUSHED_DEEPSLATE, EItems.IRON_MESH, drops -> {
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.6F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.1F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.15F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.09F));
            drops.add(Items.f_151049_, chance(0.06F));
            drops.add(Items.f_42415_, chance(0.06F));
            drops.add(Items.f_42534_, chance(0.08F));
            drops.add(Items.f_42616_, chance(0.05F));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.1F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.1F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.1F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.PLATINUM_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_PLATINUM));
            drops.addConditional((Item)EItems.URANIUM_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_URANIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.075F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
            drops.addConditional((Item)EItems.LITHIUM_ORE_CHUNK.get(), chance(0.06F), Recipes.tagNotEmpty(EItemTags.ORES_LITHIUM));
        });
        forMesh(writer, CRUSHED_DEEPSLATE, EItems.GOLDEN_MESH, drops -> {
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.65F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.09F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.15F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.15F));
            drops.add(Items.f_151049_, chance(0.08F));
            drops.add(Items.f_42415_, chance(0.08F));
            drops.add(Items.f_42534_, chance(0.07F));
            drops.add(Items.f_42616_, chance(0.07F));
            drops.add(Items.f_151053_, chance(0.05F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(3, 0.1F));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.15F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.PLATINUM_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_PLATINUM));
            drops.addConditional((Item)EItems.URANIUM_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_URANIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.075F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
            drops.addConditional((Item)EItems.LITHIUM_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_LITHIUM));
        });
        forMesh(writer, CRUSHED_DEEPSLATE, EItems.DIAMOND_MESH, drops -> {
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.65F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.09F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.18F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.13F));
            drops.add(Items.f_151049_, chance(0.07F));
            drops.add(Items.f_42415_, chance(0.08F));
            drops.add(Items.f_42534_, chance(0.12F));
            drops.add(Items.f_42616_, chance(0.08F));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.13F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.PLATINUM_ORE_CHUNK.get(), chance(0.075F), Recipes.tagNotEmpty(EItemTags.ORES_PLATINUM));
            drops.addConditional((Item)EItems.URANIUM_ORE_CHUNK.get(), chance(0.1F), Recipes.tagNotEmpty(EItemTags.ORES_URANIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.095F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
            drops.addConditional((Item)EItems.LITHIUM_ORE_CHUNK.get(), chance(0.08F), Recipes.tagNotEmpty(EItemTags.ORES_LITHIUM));
        });
        forMesh(writer, CRUSHED_DEEPSLATE, EItems.NETHERITE_MESH, drops -> {
            drops.add((Item)EItems.DEEPSLATE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.7F));
            drops.add((Item)EItems.COPPER_ORE_CHUNK.get(), chance(0.1F));
            drops.add((Item)EItems.IRON_ORE_CHUNK.get(), chance(0.2F));
            drops.add((Item)EItems.GOLD_ORE_CHUNK.get(), chance(0.15F));
            drops.add(Items.f_151049_, chance(0.1F));
            drops.add(Items.f_42415_, chance(0.1F));
            drops.add(Items.f_42534_, chance(0.14F));
            drops.add(Items.f_42616_, chance(0.1F));
            drops.addConditional((Item)EItems.SILVER_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_SILVER));
            drops.addConditional((Item)EItems.LEAD_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_LEAD));
            drops.addConditional((Item)EItems.OSMIUM_ORE_CHUNK.get(), chance(0.14F), Recipes.tagNotEmpty(EItemTags.ORES_OSMIUM));
            drops.addConditional((Item)EItems.NICKEL_ORE_CHUNK.get(), chance(0.15F), Recipes.tagNotEmpty(EItemTags.ORES_NICKEL));
            drops.addConditional((Item)EItems.TIN_ORE_CHUNK.get(), chance(0.16F), Recipes.tagNotEmpty(EItemTags.ORES_TIN));
            drops.addConditional((Item)EItems.IRIDIUM_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_IRIDIUM));
            drops.addConditional((Item)EItems.PLATINUM_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_PLATINUM));
            drops.addConditional((Item)EItems.URANIUM_ORE_CHUNK.get(), chance(0.12F), Recipes.tagNotEmpty(EItemTags.ORES_URANIUM));
            drops.addConditional((Item)EItems.MAGNESIUM_ORE_CHUNK.get(), chance(0.14F), Recipes.tagNotEmpty(EItemTags.ORES_MAGNESIUM));
            drops.addConditional((Item)EItems.THORIUM_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_THORIUM));
            drops.addConditional((Item)EItems.BORON_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_BORON));
            drops.addConditional((Item)EItems.LITHIUM_ORE_CHUNK.get(), chance(0.085F), Recipes.tagNotEmpty(EItemTags.ORES_LITHIUM));
        });
        forMesh(writer, CRUSHED_BLACKSTONE, EItems.STRING_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.6F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.5F));
            drops.add(Items.f_42792_, chance(0.02F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(4, 0.2F));
            drops.add(Items.f_42542_, chance(0.08F));
            drops.add(Items.f_42403_, chance(0.07F));
            drops.add(Items.f_42498_, chance(0.07F));
        });
        forMesh(writer, CRUSHED_BLACKSTONE, EItems.FLINT_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.65F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.55F));
            drops.add(Items.f_42792_, chance(0.03F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(4, 0.225F));
            drops.add(Items.f_42542_, chance(0.09F));
            drops.add(Items.f_42403_, chance(0.09F));
            drops.add(Items.f_42498_, chance(0.08F));
        });
        forMesh(writer, CRUSHED_BLACKSTONE, EItems.IRON_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(5, 0.65F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.55F));
            drops.add(Items.f_42792_, chance(0.04F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(4, 0.25F));
            drops.add(Items.f_42542_, chance(0.09F));
            drops.add(Items.f_42403_, chance(0.09F));
            drops.add(Items.f_42498_, chance(0.08F));
        });
        forMesh(writer, CRUSHED_BLACKSTONE, EItems.GOLDEN_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(5, 0.7F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.5F));
            drops.add(Items.f_42792_, chance(0.05F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(8, 0.325F));
            drops.add(Items.f_42542_, chance(0.1F));
            drops.add(Items.f_42403_, chance(0.1F));
            drops.add(Items.f_42498_, chance(0.06F));
        });
        forMesh(writer, CRUSHED_BLACKSTONE, EItems.DIAMOND_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(5, 0.7F));
            drops.add(Items.f_42792_, chance(0.06F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(4, 0.275F));
            drops.add(Items.f_42542_, chance(0.11F));
            drops.add(Items.f_42403_, chance(0.11F));
        });
        forMesh(writer, CRUSHED_BLACKSTONE, EItems.NETHERITE_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(5, 0.75F));
            drops.add(Items.f_42792_, chance(0.1F));
            drops.add(Items.f_42587_, BinomialDistributionGenerator.m_165659_(4, 0.325F));
            drops.add(Items.f_42542_, chance(0.12F));
            drops.add(Items.f_42403_, chance(0.11F));
        });
        forMesh(writer, CRUSHED_NETHERRACK, EItems.STRING_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.4F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(3, 0.3F));
            drops.add(Items.f_42593_, chance(0.08F));
            drops.add(Items.f_42692_, chance(0.08F));
            drops.add(Items.f_42542_, chance(0.05F));
            drops.add(Items.f_42403_, chance(0.08F));
            drops.add((Item)EItems.WARPED_NYLIUM_SPORES.get(), chance(0.05F));
            drops.add((Item)EItems.CRIMSON_NYLIUM_SPORES.get(), chance(0.05F));
            drops.add(Items.f_42587_, chance(0.07F));
            drops.addConditional((Item)EItems.COBALT_ORE_CHUNK.get(), chance(0.04F), Recipes.tagNotEmpty(EItemTags.ORES_COBALT));
        });
        forMesh(writer, CRUSHED_NETHERRACK, EItems.FLINT_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.5F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.4F));
            drops.add(Items.f_42593_, chance(0.09F));
            drops.add(Items.f_42692_, chance(0.09F));
            drops.add(Items.f_42542_, chance(0.06F));
            drops.add(Items.f_42403_, chance(0.09F));
            drops.add((Item)EItems.WARPED_NYLIUM_SPORES.get(), chance(0.07F));
            drops.add((Item)EItems.CRIMSON_NYLIUM_SPORES.get(), chance(0.07F));
            drops.add(Items.f_42587_, chance(0.08F));
            drops.addConditional((Item)EItems.COBALT_ORE_CHUNK.get(), chance(0.05F), Recipes.tagNotEmpty(EItemTags.ORES_COBALT));
        });
        forMesh(writer, CRUSHED_NETHERRACK, EItems.IRON_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.6F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.45F));
            drops.add(Items.f_42593_, chance(0.1F));
            drops.add(Items.f_42692_, chance(0.11F));
            drops.add(Items.f_42542_, chance(0.07F));
            drops.add(Items.f_42403_, chance(0.1F));
            drops.add((Item)EItems.WARPED_NYLIUM_SPORES.get(), chance(0.08F));
            drops.add((Item)EItems.CRIMSON_NYLIUM_SPORES.get(), chance(0.08F));
            drops.add(Items.f_42587_, chance(0.1F));
            drops.addConditional((Item)EItems.COBALT_ORE_CHUNK.get(), chance(0.065F), Recipes.tagNotEmpty(EItemTags.ORES_COBALT));
        });
        forMesh(writer, CRUSHED_NETHERRACK, EItems.GOLDEN_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.6F));
            drops.add((Item)EItems.BASALT_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.45F));
            drops.add(Items.f_42593_, chance(0.11F));
            drops.add(Items.f_42692_, chance(0.13F));
            drops.add(Items.f_42542_, chance(0.08F));
            drops.add(Items.f_42403_, chance(0.11F));
            drops.add((Item)EItems.WARPED_NYLIUM_SPORES.get(), chance(0.08F));
            drops.add((Item)EItems.CRIMSON_NYLIUM_SPORES.get(), chance(0.08F));
            drops.add(Items.f_42587_, chance(0.14F));
            drops.add(Items.f_151053_, chance(0.03F));
            drops.addConditional((Item)EItems.COBALT_ORE_CHUNK.get(), chance(0.07F), Recipes.tagNotEmpty(EItemTags.ORES_COBALT));
        });
        forMesh(writer, CRUSHED_NETHERRACK, EItems.DIAMOND_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(4, 0.6F));
            drops.add(Items.f_42593_, chance(0.14F));
            drops.add(Items.f_42692_, chance(0.13F));
            drops.add(Items.f_42542_, chance(0.1F));
            drops.add(Items.f_42403_, chance(0.13F));
            drops.add(Items.f_42587_, chance(0.12F));
            drops.addConditional((Item)EItems.COBALT_ORE_CHUNK.get(), chance(0.09F), Recipes.tagNotEmpty(EItemTags.ORES_COBALT));
        });
        forMesh(writer, CRUSHED_NETHERRACK, EItems.NETHERITE_MESH, drops -> {
            drops.add((Item)EItems.BLACKSTONE_PEBBLE.get(), BinomialDistributionGenerator.m_165659_(5, 0.65F));
            drops.add(Items.f_42593_, chance(0.15F));
            drops.add(Items.f_42692_, chance(0.15F));
            drops.add(Items.f_42542_, chance(0.1F));
            drops.add(Items.f_42403_, chance(0.13F));
            drops.add(Items.f_42587_, chance(0.12F));
            drops.addConditional((Item)EItems.COBALT_ORE_CHUNK.get(), chance(0.11F), Recipes.tagNotEmpty(EItemTags.ORES_COBALT));
        });
        forMesh(writer, SOUL_SAND, EItems.STRING_MESH, drops -> {
            drops.add(Items.f_42692_, chance(0.12F));
            drops.add(Items.f_42403_, chance(0.07F));
            drops.add(Items.f_42500_, chance(0.08F));
            drops.add(Items.f_42586_, chance(0.06F));
            drops.add(Items.f_42588_, chance(0.06F));
            drops.add(Items.f_42525_, chance(0.06F));
        });
        forMesh(writer, SOUL_SAND, EItems.FLINT_MESH, drops -> {
            drops.add(Items.f_42692_, chance(0.14F));
            drops.add(Items.f_42403_, chance(0.08F));
            drops.add(Items.f_42500_, chance(0.1F));
            drops.add(Items.f_42586_, chance(0.07F));
            drops.add(Items.f_42525_, chance(0.07F));
            drops.add(Items.f_42588_, chance(0.06F));
            drops.add((Item)EItems.WARPED_NYLIUM_SPORES.get(), chance(0.03F));
            drops.add((Item)EItems.CRIMSON_NYLIUM_SPORES.get(), chance(0.03F));
        });
        forMesh(writer, SOUL_SAND, EItems.IRON_MESH, drops -> {
            drops.add(Items.f_42692_, chance(0.15F));
            drops.add(Items.f_42403_, chance(0.07F));
            drops.add(Items.f_42500_, chance(0.08F));
            drops.add(Items.f_42586_, chance(0.06F));
            drops.add(Items.f_42525_, chance(0.06F));
            drops.add(Items.f_42588_, chance(0.05F));
        });
        forMesh(writer, SOUL_SAND, EItems.GOLDEN_MESH, drops -> {
            drops.add(Items.f_42692_, chance(0.17F));
            drops.add(Items.f_42403_, chance(0.1F));
            drops.add(Items.f_42500_, chance(0.11F));
            drops.add(Items.f_42586_, chance(0.08F));
            drops.add(Items.f_42525_, chance(0.09F));
            drops.add(Items.f_42588_, chance(0.08F));
            drops.add(Items.f_42587_, chance(0.15F));
        });
        forMesh(writer, SOUL_SAND, EItems.DIAMOND_MESH, drops -> {
            drops.add(Items.f_42692_, chance(0.19F));
            drops.add(Items.f_42403_, chance(0.11F));
            drops.add(Items.f_42586_, chance(0.09F));
            drops.add(Items.f_42525_, chance(0.11F));
            drops.add(Items.f_42588_, chance(0.1F));
        });
        forMesh(writer, SOUL_SAND, EItems.NETHERITE_MESH, drops -> {
            drops.add(Items.f_42692_, chance(0.21F));
            drops.add(Items.f_42403_, chance(0.14F));
            drops.add(Items.f_42586_, chance(0.11F));
            drops.add(Items.f_42525_, chance(0.13F));
            drops.add(Items.f_42588_, chance(0.12F));
        });
        forMesh(writer, CRUSHED_END_STONE, EItems.STRING_MESH, drops -> {
            drops.add(Items.f_42584_, chance(0.07F));
            drops.add(Items.f_42730_, chance(0.09F));
            drops.add(Items.f_42003_, chance(0.04F));
            drops.add(Items.f_42545_, chance(0.02F));
        });
        forMesh(writer, CRUSHED_END_STONE, EItems.FLINT_MESH, drops -> {
            drops.add(Items.f_42584_, chance(0.08F));
            drops.add(Items.f_42730_, chance(0.11F));
            drops.add(Items.f_42003_, chance(0.06F));
            drops.add(Items.f_42545_, chance(0.03F));
        });
        forMesh(writer, CRUSHED_END_STONE, EItems.IRON_MESH, drops -> {
            drops.add(Items.f_42584_, chance(0.1F));
            drops.add(Items.f_42730_, chance(0.13F));
            drops.add(Items.f_42003_, chance(0.07F));
            drops.add(Items.f_42545_, chance(0.04F));
        });
        forMesh(writer, CRUSHED_END_STONE, EItems.GOLDEN_MESH, drops -> {
            drops.add(Items.f_42584_, chance(0.12F));
            drops.add(Items.f_42730_, chance(0.12F));
            drops.add(Items.f_42003_, chance(0.06F));
            drops.add(Items.f_42545_, chance(0.07F));
        });
        forMesh(writer, CRUSHED_END_STONE, EItems.DIAMOND_MESH, drops -> {
            drops.add(Items.f_42584_, chance(0.15F));
            drops.add(Items.f_42730_, chance(0.1F));
            drops.add(Items.f_42003_, chance(0.04F));
            drops.add(Items.f_42545_, chance(0.09F));
        });
        forMesh(writer, CRUSHED_END_STONE, EItems.NETHERITE_MESH, drops -> {
            drops.add(Items.f_42584_, chance(0.17F));
            drops.add(Items.f_42730_, chance(0.1F));
            drops.add(Items.f_42003_, chance(0.04F));
            drops.add(Items.f_42545_, chance(0.09F));
            drops.add(Items.f_220224_, chance(0.03F));
            drops.add(Items.f_220195_, chance(0.01F));
        });

        for (int i = 0; i < allMeshes.size(); i++) {
            RegistryObject<Item> mesh = allMeshes.get(i);
            int j = i;
            forMesh(writer, MOSS_BLOCK, mesh, drops -> {
                drops.add(Items.f_42799_, chance(0.13F));
                drops.add(Items.f_42800_, chance(0.11F));
                drops.add(Items.f_42801_, chance(0.11F));
                drops.add(Items.f_41827_, chance(0.11F));
                drops.add(Items.f_41828_, chance(0.11F));
                drops.add(Items.f_41826_, chance(0.11F));
                drops.add(Items.f_271375_, chance(0.11F));
                drops.add(Items.f_220175_, chance(0.11F));
                drops.add(Items.f_151012_, chance(0.08F + j * 0.01F));
                drops.add(Items.f_151079_, chance(0.04F + j * 0.075F));
                drops.add(Items.f_151019_, chance(0.07F + j * 0.025F));
                drops.add(Items.f_151018_, chance(0.05F + j * 0.02F));
                drops.add(Items.f_151014_, chance(0.03F + j * 0.015F));
                ICondition bop = Recipes.modInstalled("biomesoplenty");
                drops.addConditional((Item)ModCompatData.ORIGIN_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.FLOWERING_OAK_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.SNOWBLOSSOM_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.RAINBOW_BIRCH_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.YELLOW_AUTUMN_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.ORANGE_AUTUMN_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.MAPLE_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.FIR_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.REDWOOD_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.MAHOGANY_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.JACARANDA_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.PALM_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.WILLOW_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.DEAD_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.MAGIC_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.UMBRAN_SAPLING.get(), chance(0.04F), bop);
                drops.addConditional((Item)ModCompatData.HELLBARK_SAPLING.get(), chance(0.04F), bop);
                ICondition ars = Recipes.modInstalled("ars_nouveau");
                drops.addConditional((Item)ModCompatData.BLUE_ARCHWOOD_SAPLING.get(), chance(0.005F), ars);
                drops.addConditional((Item)ModCompatData.RED_ARCHWOOD_SAPLING.get(), chance(0.005F), ars);
                drops.addConditional((Item)ModCompatData.PURPLE_ARCHWOOD_SAPLING.get(), chance(0.005F), ars);
                drops.addConditional((Item)ModCompatData.GREEN_ARCHWOOD_SAPLING.get(), chance(0.005F), ars);
                drops.addConditional((Item)ModCompatData.SOURCEBERRY.get(), chance(0.01F), ars);
            });
        }

        forMesh(writer, MOSS_BLOCK, EItems.FLINT_MESH, drops -> {
            drops.add(Items.f_42780_, chance(0.03F));
            drops.add(Items.f_151013_, chance(0.03F));
            drops.add(Items.f_151025_, chance(0.04F));
            drops.add(Items.f_42094_, chance(0.04F));
        });
    }

    private static BinomialDistributionGenerator chance(float p) {
        return BinomialDistributionGenerator.m_165659_(1, p);
    }

    private static void forMesh(
        Consumer<FinishedRecipe> output, Ingredient block, RegistryObject<? extends Item> mesh, Consumer<SieveRecipes.MeshDrops> addDrops
    ) {
        String folder = mesh.getId().m_135815_().replace("_mesh", "/");
        String basePath = MKRecipeProvider.path(block.m_43908_()[0].m_41720_()) + "/" + folder;
        addDrops.accept(new SieveRecipes.MeshDrops(output, "sieve/" + basePath, "compressed_sieve/" + basePath, block, (Item)mesh.get()));
    }

    public static ResourceLocation modLoc(String path) {
        return new ResourceLocation("exdeorum", path);
    }

    private record MeshDrops(Consumer<FinishedRecipe> output, String basePath, String baseCompressedPath, Ingredient block, Item mesh) {
        private void add(Item result, NumberProvider resultAmount) {
            this.output
                .accept(
                    new FinishedSieveRecipe(SieveRecipes.modLoc(this.basePath + MKRecipeProvider.path(result)), this.mesh, this.block, result, resultAmount)
                );
            if (SieveRecipes.COMPRESSED_VARIANTS.containsKey(this.block)) {
                ResourceLocation compressedLoc = SieveRecipes.modLoc(this.baseCompressedPath + MKRecipeProvider.path(result));
                NumberProvider multiplied = Recipes.compressedMultiplier(resultAmount);
                this.output
                    .accept(new FinishedCompressedSieveRecipe(compressedLoc, this.mesh, SieveRecipes.COMPRESSED_VARIANTS.get(this.block), result, multiplied));
            }
        }

        private void addConditional(Item result, NumberProvider resultAmount, ICondition condition) {
            ResourceLocation path = SieveRecipes.modLoc(this.basePath + MKRecipeProvider.path(result));
            ConditionalRecipe.builder()
                .addCondition(condition)
                .addRecipe(new FinishedSieveRecipe(path, this.mesh, this.block, result, resultAmount))
                .build(this.output, path);
            if (SieveRecipes.COMPRESSED_VARIANTS.containsKey(this.block)) {
                ResourceLocation compressedLoc = SieveRecipes.modLoc(this.baseCompressedPath + MKRecipeProvider.path(result));
                NumberProvider multiplied = Recipes.compressedMultiplier(resultAmount);
                ConditionalRecipe.builder()
                    .addCondition(condition)
                    .addRecipe(
                        new FinishedCompressedSieveRecipe(compressedLoc, this.mesh, SieveRecipes.COMPRESSED_VARIANTS.get(this.block), result, multiplied)
                    )
                    .build(this.output, compressedLoc);
            }
        }
    }
}
