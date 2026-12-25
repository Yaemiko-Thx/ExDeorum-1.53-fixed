package thedarkcolour.exdeorum.compat.emi;

import com.google.common.collect.UnmodifiableIterator;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiInitRegistry;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiRenderable;
import dev.emi.emi.api.stack.EmiStack;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.WallTorchBlock;
import thedarkcolour.exdeorum.compat.ClientXeiUtil;
import thedarkcolour.exdeorum.compat.CompatHelper;
import thedarkcolour.exdeorum.compat.XeiSieveRecipe;
import thedarkcolour.exdeorum.material.DefaultMaterials;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.crucible.CrucibleHeatRecipe;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;
import thedarkcolour.exdeorum.registry.EItems;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

@EmiEntrypoint
public class ExDeorumEmiPlugin implements EmiPlugin {
    static final EmiRecipeCategory BARREL_COMPOST = emiCategory(
        "barrel_compost", (graphics, x, y, partialTick) -> ClientXeiUtil.renderFilledCompostBarrel(graphics, x, y)
    );
    static final EmiRecipeCategory BARREL_MIXING = emiCategory("barrel_mixing", EmiStack.of(DefaultMaterials.OAK_BARREL));
    static final EmiRecipeCategory BARREL_FLUID_MIXING = emiCategory("barrel_fluid_mixing", EmiStack.of(DefaultMaterials.STONE_BARREL));
    static final EmiRecipeCategory LAVA_CRUCIBLE = emiCategory("lava_crucible", EmiStack.of(DefaultMaterials.PORCELAIN_CRUCIBLE));
    static final EmiRecipeCategory WATER_CRUCIBLE = emiCategory("water_crucible", EmiStack.of(DefaultMaterials.OAK_CRUCIBLE));
    static final EmiRecipeCategory CRUCIBLE_HEAT_SOURCES = emiCategory("crucible_heat_sources", EmiStack.of(DefaultMaterials.PORCELAIN_CRUCIBLE));
    static final EmiRecipeCategory SIEVE = emiCategory("sieve", EmiStack.of(DefaultMaterials.OAK_SIEVE));
    static final EmiRecipeCategory COMPRESSED_SIEVE = emiCategory("compressed_sieve", EmiStack.of(DefaultMaterials.OAK_COMPRESSED_SIEVE));
    static final EmiRecipeCategory HAMMER = emiCategory("hammer", EmiStack.of((ItemLike)EItems.DIAMOND_HAMMER.get()));
    static final EmiRecipeCategory COMPRESSED_HAMMER = emiCategory("compressed_hammer", EmiStack.of((ItemLike)EItems.COMPRESSED_DIAMOND_HAMMER.get()));
    static final EmiRecipeCategory CROOK = emiCategory("crook", EmiStack.of((ItemLike)EItems.CROOK.get()));

    private static EmiRecipeCategory emiCategory(String name, EmiRenderable icon) {
        return new EmiRecipeCategory(new ResourceLocation("exdeorum", name), icon);
    }

    public void register(EmiRegistry registry) {
        addCategories(registry);
        addWorkstations(registry);
        addRecipes(registry);
    }

    private static void addCategories(EmiRegistry registry) {
        registry.addCategory(BARREL_COMPOST);
        registry.addCategory(BARREL_MIXING);
        registry.addCategory(BARREL_FLUID_MIXING);
        registry.addCategory(LAVA_CRUCIBLE);
        registry.addCategory(WATER_CRUCIBLE);
        registry.addCategory(CRUCIBLE_HEAT_SOURCES);
        registry.addCategory(SIEVE);
        registry.addCategory(COMPRESSED_SIEVE);
        registry.addCategory(HAMMER);
        registry.addCategory(COMPRESSED_HAMMER);
        registry.addCategory(CROOK);
    }

    private static void addWorkstations(EmiRegistry registry) {
        for (ItemLike barrel : CompatHelper.getAvailableBarrels(true)) {
            EmiStack stack = EmiStack.of(barrel);
            registry.addWorkstation(BARREL_COMPOST, stack);
            registry.addWorkstation(BARREL_MIXING, stack);
            registry.addWorkstation(BARREL_FLUID_MIXING, stack);
        }

        for (ItemLike lavaCrucible : CompatHelper.getAvailableLavaCrucibles(true)) {
            EmiStack stack = EmiStack.of(lavaCrucible);
            registry.addWorkstation(LAVA_CRUCIBLE, stack);
            registry.addWorkstation(CRUCIBLE_HEAT_SOURCES, stack);
        }

        for (ItemLike waterCrucible : CompatHelper.getAvailableWaterCrucibles(true)) {
            registry.addWorkstation(WATER_CRUCIBLE, EmiStack.of(waterCrucible));
        }

        for (ItemLike sieve : CompatHelper.getAvailableSieves(true, true)) {
            registry.addWorkstation(SIEVE, EmiStack.of(sieve));
        }

        for (ItemLike compressedSieve : CompatHelper.getAvailableCompressedSieves(true)) {
            registry.addWorkstation(COMPRESSED_SIEVE, EmiStack.of(compressedSieve));
        }

        registry.addWorkstation(HAMMER, EmiStack.of((ItemLike)EItems.WOODEN_HAMMER.get()));
        registry.addWorkstation(HAMMER, EmiStack.of((ItemLike)EItems.STONE_HAMMER.get()));
        registry.addWorkstation(HAMMER, EmiStack.of((ItemLike)EItems.GOLDEN_HAMMER.get()));
        registry.addWorkstation(HAMMER, EmiStack.of((ItemLike)EItems.IRON_HAMMER.get()));
        registry.addWorkstation(HAMMER, EmiStack.of((ItemLike)EItems.DIAMOND_HAMMER.get()));
        registry.addWorkstation(HAMMER, EmiStack.of((ItemLike)EItems.NETHERITE_HAMMER.get()));
        registry.addWorkstation(HAMMER, EmiStack.of((ItemLike)EItems.MECHANICAL_HAMMER.get()));
        registry.addWorkstation(COMPRESSED_HAMMER, EmiStack.of((ItemLike)EItems.COMPRESSED_WOODEN_HAMMER.get()));
        registry.addWorkstation(COMPRESSED_HAMMER, EmiStack.of((ItemLike)EItems.COMPRESSED_STONE_HAMMER.get()));
        registry.addWorkstation(COMPRESSED_HAMMER, EmiStack.of((ItemLike)EItems.COMPRESSED_GOLDEN_HAMMER.get()));
        registry.addWorkstation(COMPRESSED_HAMMER, EmiStack.of((ItemLike)EItems.COMPRESSED_IRON_HAMMER.get()));
        registry.addWorkstation(COMPRESSED_HAMMER, EmiStack.of((ItemLike)EItems.COMPRESSED_DIAMOND_HAMMER.get()));
        registry.addWorkstation(COMPRESSED_HAMMER, EmiStack.of((ItemLike)EItems.COMPRESSED_NETHERITE_HAMMER.get()));
        registry.addWorkstation(CROOK, EmiStack.of((ItemLike)EItems.CROOK.get()));
        registry.addWorkstation(CROOK, EmiStack.of((ItemLike)EItems.BONE_CROOK.get()));
    }

    private static void addRecipes(EmiRegistry registry) {
        EmiUtil.addAll(registry, ERecipeTypes.BARREL_COMPOST, BarrelCompostEmiRecipe::new);
        EmiUtil.addAll(registry, ERecipeTypes.BARREL_MIXING, BarrelMixingEmiRecipe.Items::new);
        EmiUtil.addAll(registry, ERecipeTypes.BARREL_FLUID_MIXING, BarrelMixingEmiRecipe.Fluids::new);
        EmiUtil.addAll(registry, ERecipeTypes.LAVA_CRUCIBLE, CrucibleEmiRecipe.Lava::new);
        EmiUtil.addAll(registry, ERecipeTypes.WATER_CRUCIBLE, CrucibleEmiRecipe.Water::new);

        for (CrucibleHeatRecipe value : registry.getRecipeManager().m_44054_((RecipeType)ERecipeTypes.CRUCIBLE_HEAT_SOURCE.get()).values()) {
            if (!(value.blockPredicate() instanceof BlockPredicate.SingleBlockPredicate block && block.block() instanceof WallTorchBlock)) {
                registry.addRecipe(new CrucibleHeatEmiRecipe(value));
            }
        }

        UnmodifiableIterator var5 = XeiSieveRecipe.getAllRecipesGrouped((RecipeType<? extends SieveRecipe>)ERecipeTypes.SIEVE.get(), XeiSieveRecipe.SIEVE_ROWS)
            .iterator();

        while (var5.hasNext()) {
            XeiSieveRecipe recipe = (XeiSieveRecipe)var5.next();
            registry.addRecipe(new SieveEmiRecipe.Sieve(recipe));
        }

        var5 = XeiSieveRecipe.getAllRecipesGrouped((RecipeType<? extends SieveRecipe>)ERecipeTypes.COMPRESSED_SIEVE.get(), XeiSieveRecipe.COMPRESSED_SIEVE_ROWS)
            .iterator();

        while (var5.hasNext()) {
            XeiSieveRecipe recipe = (XeiSieveRecipe)var5.next();
            registry.addRecipe(new SieveEmiRecipe.CompressedSieve(recipe));
        }

        EmiUtil.addAll(registry, ERecipeTypes.HAMMER, HammerEmiRecipe.Hammer::new);
        EmiUtil.addAll(registry, ERecipeTypes.COMPRESSED_HAMMER, HammerEmiRecipe.CompressedHammer::new);
        EmiUtil.addAll(registry, ERecipeTypes.CROOK, CrookEmiRecipe::new);
    }

    public void initialize(EmiInitRegistry registry) {
        Set<ItemLike> toRemove = new HashSet<>();
        toRemove.addAll(CompatHelper.getAvailableBarrels(false));
        toRemove.addAll(CompatHelper.getAvailableSieves(false, false));
        toRemove.addAll(CompatHelper.getAvailableLavaCrucibles(false));
        toRemove.addAll(CompatHelper.getAvailableWaterCrucibles(false));
        Set<Item> toRemoveItems = new HashSet<>();

        for (ItemLike itemLike : toRemove) {
            toRemoveItems.add(itemLike.m_5456_());
        }

        registry.disableStacks(stack -> toRemoveItems.contains(stack.getItemStack().m_41720_()));
    }
}
