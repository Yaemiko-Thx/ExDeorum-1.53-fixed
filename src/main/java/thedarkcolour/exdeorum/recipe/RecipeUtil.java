package thedarkcolour.exdeorum.recipe;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.Ingredient.ItemValue;
import net.minecraft.world.item.crafting.Ingredient.TagValue;
import net.minecraft.world.item.crafting.Ingredient.Value;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootDataType;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootContext.Builder;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.NumberProviders;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.ExDeorum;
import thedarkcolour.exdeorum.client.ClientsideCode;
import thedarkcolour.exdeorum.compat.PreferredOres;
import thedarkcolour.exdeorum.item.CompressedHammerItem;
import thedarkcolour.exdeorum.item.HammerItem;
import thedarkcolour.exdeorum.loot.SummationGenerator;
import thedarkcolour.exdeorum.recipe.barrel.BarrelCompostRecipe;
import thedarkcolour.exdeorum.recipe.barrel.BarrelFluidMixingRecipe;
import thedarkcolour.exdeorum.recipe.barrel.BarrelMixingRecipe;
import thedarkcolour.exdeorum.recipe.barrel.FluidTransformationRecipe;
import thedarkcolour.exdeorum.recipe.cache.BarrelFluidMixingRecipeCache;
import thedarkcolour.exdeorum.recipe.cache.CrookRecipeCache;
import thedarkcolour.exdeorum.recipe.cache.CrucibleHeatRecipeCache;
import thedarkcolour.exdeorum.recipe.cache.FluidTransformationRecipeCache;
import thedarkcolour.exdeorum.recipe.cache.SieveRecipeCache;
import thedarkcolour.exdeorum.recipe.cache.SingleIngredientRecipeCache;
import thedarkcolour.exdeorum.recipe.crook.CrookRecipe;
import thedarkcolour.exdeorum.recipe.crucible.CrucibleRecipe;
import thedarkcolour.exdeorum.recipe.hammer.CompressedHammerRecipe;
import thedarkcolour.exdeorum.recipe.hammer.HammerRecipe;
import thedarkcolour.exdeorum.recipe.sieve.CompressedSieveRecipe;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;
import thedarkcolour.exdeorum.registry.ENumberProviders;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

public final class RecipeUtil {
    private static final int CONSTANT_TYPE = 1;
    private static final int UNIFORM_TYPE = 2;
    private static final int BINOMIAL_TYPE = 3;
    private static final int SUMMATION_TYPE = 4;
    private static final int UNKNOWN_TYPE = 99;
    private static SingleIngredientRecipeCache<BarrelCompostRecipe> barrelCompostRecipeCache;
    private static SingleIngredientRecipeCache<CrucibleRecipe> lavaCrucibleRecipeCache;
    private static SingleIngredientRecipeCache<CrucibleRecipe> waterCrucibleRecipeCache;
    private static SingleIngredientRecipeCache<HammerRecipe> hammerRecipeCache;
    private static SingleIngredientRecipeCache<CompressedHammerRecipe> compressedHammerRecipeCache;
    private static SieveRecipeCache<SieveRecipe> sieveRecipeCache;
    private static SieveRecipeCache<CompressedSieveRecipe> compressedSieveRecipeCache;
    private static BarrelFluidMixingRecipeCache barrelFluidMixingRecipeCache;
    private static FluidTransformationRecipeCache fluidTransformationRecipeCache;
    private static CrookRecipeCache crookRecipeCache;
    private static CrucibleHeatRecipeCache crucibleHeatRecipeCache;

    public static void reload(RecipeManager recipes) {
        barrelCompostRecipeCache = new SingleIngredientRecipeCache<>(recipes, ERecipeTypes.BARREL_COMPOST);
        lavaCrucibleRecipeCache = new SingleIngredientRecipeCache<>(recipes, ERecipeTypes.LAVA_CRUCIBLE);
        waterCrucibleRecipeCache = new SingleIngredientRecipeCache<>(recipes, ERecipeTypes.WATER_CRUCIBLE);
        hammerRecipeCache = new SingleIngredientRecipeCache<HammerRecipe>(recipes, ERecipeTypes.HAMMER).trackAllRecipes();
        compressedHammerRecipeCache = new SingleIngredientRecipeCache<CompressedHammerRecipe>(recipes, ERecipeTypes.COMPRESSED_HAMMER).trackAllRecipes();
        sieveRecipeCache = new SieveRecipeCache<>(recipes, ERecipeTypes.SIEVE);
        compressedSieveRecipeCache = new SieveRecipeCache<>(recipes, ERecipeTypes.COMPRESSED_SIEVE);
        barrelFluidMixingRecipeCache = new BarrelFluidMixingRecipeCache(recipes);
        fluidTransformationRecipeCache = new FluidTransformationRecipeCache(recipes);
        crookRecipeCache = new CrookRecipeCache(recipes);
        crucibleHeatRecipeCache = new CrucibleHeatRecipeCache(recipes);
        HammerItem.refreshValidBlocks();
        CompressedHammerItem.refreshValidBlocks();
    }

    public static void unload() {
        barrelCompostRecipeCache = null;
        lavaCrucibleRecipeCache = null;
        waterCrucibleRecipeCache = null;
        hammerRecipeCache = null;
        compressedHammerRecipeCache = null;
        sieveRecipeCache = null;
        barrelFluidMixingRecipeCache = null;
        fluidTransformationRecipeCache = null;
        crookRecipeCache = null;
        crucibleHeatRecipeCache = null;
    }

    public static List<SieveRecipe> getSieveRecipes(Item mesh, ItemStack item) {
        return sieveRecipeCache.getRecipe(mesh, item);
    }

    public static List<CompressedSieveRecipe> getCompressedSieveRecipes(Item mesh, ItemStack item) {
        return compressedSieveRecipeCache.getRecipe(mesh, item);
    }

    @Nullable
    public static CrucibleRecipe getLavaCrucibleRecipe(ItemStack item) {
        return lavaCrucibleRecipeCache.getRecipe(item);
    }

    @Nullable
    public static CrucibleRecipe getWaterCrucibleRecipe(ItemStack item) {
        return waterCrucibleRecipeCache.getRecipe(item);
    }

    @Nullable
    public static BarrelCompostRecipe getBarrelCompostRecipe(ItemStack item) {
        return barrelCompostRecipeCache.getRecipe(item);
    }

    @Nullable
    public static HammerRecipe getHammerRecipe(Item item) {
        return hammerRecipeCache.getRecipe(item);
    }

    public static Collection<HammerRecipe> getCachedHammerRecipes() {
        return hammerRecipeCache.getAllRecipes();
    }

    @Nullable
    public static HammerRecipe getCompressedHammerRecipe(Item itemForm) {
        return compressedHammerRecipeCache.getRecipe(itemForm);
    }

    public static Collection<CompressedHammerRecipe> getCachedCompressedHammerRecipes() {
        return compressedHammerRecipeCache.getAllRecipes();
    }

    public static <C extends Container, T extends Recipe<C>> Collection<T> byType(RecipeManager manager, RecipeType<T> type) {
        return manager.m_44054_(type).values();
    }

    @Nullable
    public static RecipeManager getRecipeManager() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        return server == null ? (FMLEnvironment.dist == Dist.CLIENT ? ClientsideCode.getRecipeManager() : null) : server.m_129894_();
    }

    public static Ingredient readIngredient(JsonObject json, String key) {
        return GsonHelper.m_13885_(json, key) ? Ingredient.m_43917_(GsonHelper.m_13933_(json, key)) : Ingredient.m_43917_(GsonHelper.m_13930_(json, key));
    }

    public static Item readItem(JsonObject json, String key) {
        return CraftingHelper.getItem(GsonHelper.m_13906_(json, key), true);
    }

    public static Fluid readFluid(JsonObject json, String key) {
        String fluidName = GsonHelper.m_13906_(json, key);
        ResourceLocation fluidKey = new ResourceLocation(fluidName);
        if (!ForgeRegistries.FLUIDS.containsKey(fluidKey)) {
            throw new JsonSyntaxException("Unknown fluid '" + fluidName + "'");
        } else {
            Fluid fluid = (Fluid)ForgeRegistries.FLUIDS.getValue(fluidKey);
            if (fluid == Fluids.f_76191_) {
                throw new JsonSyntaxException("Invalid Fluid: " + fluidName);
            } else {
                return Objects.requireNonNull(fluid);
            }
        }
    }

    public static NumberProvider readNumberProvider(JsonObject json, String key) {
        JsonElement obj = json.get(key);
        if (obj != null && !obj.isJsonNull()) {
            NumberProvider provider = (NumberProvider)LootDataType.f_278407_.m_278857_().fromJson(obj, NumberProvider.class);
            if (provider == null) {
                throw new JsonSyntaxException("Invalid \"" + key + "\" number provider: " + obj);
            } else {
                return provider;
            }
        } else {
            throw new JsonSyntaxException("Missing required \"" + key + "\" number provider");
        }
    }

    public static void toNetworkNumberProvider(FriendlyByteBuf buffer, NumberProvider provider) {
        if (provider.m_142587_() == NumberProviders.f_165731_) {
            buffer.writeByte(1);
            buffer.writeFloat(((ConstantValue)provider).f_165688_);
        } else if (provider.m_142587_() == NumberProviders.f_165732_) {
            UniformGenerator uniform = (UniformGenerator)provider;
            buffer.writeByte(2);
            toNetworkNumberProvider(buffer, uniform.f_165774_);
            toNetworkNumberProvider(buffer, uniform.f_165775_);
        } else if (provider.m_142587_() == NumberProviders.f_165733_) {
            BinomialDistributionGenerator binomial = (BinomialDistributionGenerator)provider;
            buffer.writeByte(3);
            toNetworkNumberProvider(buffer, binomial.f_165653_);
            toNetworkNumberProvider(buffer, binomial.f_165654_);
        } else if (provider.m_142587_() == ENumberProviders.SUMMATION.get()) {
            SummationGenerator summation = (SummationGenerator)provider;
            NumberProvider[] providers = summation.providers();
            int length = providers.length;
            buffer.writeByte(4);
            buffer.writeByte(length);

            for (int i = 0; i < length; i++) {
                toNetworkNumberProvider(buffer, providers[i]);
            }
        } else {
            buffer.writeByte(99);
        }
    }

    public static NumberProvider fromNetworkNumberProvider(FriendlyByteBuf buffer) {
        return (NumberProvider)(switch (buffer.readByte()) {
            case 1 -> ConstantValue.m_165692_(buffer.readFloat());
            case 2 -> new UniformGenerator(fromNetworkNumberProvider(buffer), fromNetworkNumberProvider(buffer));
            case 3 -> new BinomialDistributionGenerator(fromNetworkNumberProvider(buffer), fromNetworkNumberProvider(buffer));
            case 4 -> {
                byte length = buffer.readByte();
                NumberProvider[] providers = new NumberProvider[length];

                for (int i = 0; i < length; i++) {
                    providers[i] = fromNetworkNumberProvider(buffer);
                }

                yield new SummationGenerator(providers);
            }
            default -> ConstantValue.m_165692_(1.0F);
        });
    }

    public static boolean areIngredientsEqual(Ingredient first, Ingredient second) {
        if (first == second) {
            return true;
        } else {
            if (first.isVanilla() && second.isVanilla()) {
                ObjectArrayList<Value> firstValues = new ObjectArrayList(first.f_43902_);
                ObjectArrayList<Value> secondValues = new ObjectArrayList(second.f_43902_);
                if (firstValues.size() == secondValues.size()) {
                    label31:
                    for (int i = 0; i < firstValues.size(); i++) {
                        Value firstValue = (Value)firstValues.get(i);

                        for (int j = 0; j < firstValues.size(); j++) {
                            if (areValuesEqual(firstValue, (Value)secondValues.get(j))) {
                                firstValues.remove(i);
                                secondValues.remove(j);
                                i--;
                                continue label31;
                            }
                        }

                        return false;
                    }

                    return true;
                }
            }

            return false;
        }
    }

    private static boolean areValuesEqual(Value firstValue, Value secondValue) {
        Class<?> firstKlass = firstValue.getClass();
        Class<?> secondKlass = secondValue.getClass();
        if (firstKlass == secondKlass) {
            if (firstKlass == ItemValue.class) {
                return ItemStack.m_41728_(((ItemValue)firstValue).f_43951_, ((ItemValue)secondValue).f_43951_);
            } else if (firstKlass == TagValue.class) {
                return ((TagValue)firstValue).f_43959_ == ((TagValue)secondValue).f_43959_;
            } else {
                Collection<ItemStack> firstItems = firstValue.m_6223_();
                Collection<ItemStack> secondItems = secondValue.m_6223_();
                int len = firstItems.size();
                if (len == secondItems.size()) {
                    Iterator<ItemStack> firstIter = firstItems.iterator();
                    Iterator<ItemStack> secondIter = secondItems.iterator();

                    while (firstIter.hasNext()) {
                        if (!ItemStack.m_41728_(firstIter.next(), secondIter.next())) {
                            return false;
                        }
                    }

                    return true;
                } else {
                    return false;
                }
            }
        } else {
            return false;
        }
    }

    public static boolean isCompostable(ItemStack stack) {
        return barrelCompostRecipeCache != null && barrelCompostRecipeCache.getRecipe(stack) != null;
    }

    @Nullable
    public static BarrelMixingRecipe getBarrelMixingRecipe(RecipeManager recipes, ItemStack stack, FluidStack fluid) {
        for (BarrelMixingRecipe recipe : byType(recipes, (RecipeType)ERecipeTypes.BARREL_MIXING.get())) {
            if (recipe.matches(stack, fluid)) {
                return recipe;
            }
        }

        return null;
    }

    @Nullable
    public static BarrelFluidMixingRecipe getFluidMixingRecipe(FluidStack base, Fluid additive) {
        BarrelFluidMixingRecipe recipe = barrelFluidMixingRecipeCache.getRecipe(base.getFluid(), additive);
        return recipe != null && base.getAmount() >= recipe.baseFluidAmount ? recipe : null;
    }

    @Nullable
    public static FluidTransformationRecipe getFluidTransformationRecipe(Fluid baseFluid, BlockState catalystState) {
        if (baseFluid != Fluids.f_76191_) {
            if (fluidTransformationRecipeCache == null) {
                fluidTransformationRecipeCache = new FluidTransformationRecipeCache(
                    Objects.requireNonNull(getRecipeManager(), "Error: Please report to ExDeorum GitHub page with your debug.log file!")
                );
            }

            return fluidTransformationRecipeCache.getRecipe(baseFluid, catalystState);
        } else {
            return null;
        }
    }

    public static double getExpectedValue(NumberProvider provider) {
        if (provider instanceof ConstantValue constant) {
            return constant.f_165688_;
        } else if (provider instanceof UniformGenerator uniform) {
            return getExpectedValue(uniform.f_165774_) + getExpectedValue(uniform.f_165775_) / 2.0;
        } else if (provider instanceof BinomialDistributionGenerator binomial) {
            return getExpectedValue(binomial.f_165653_) * getExpectedValue(binomial.f_165654_);
        } else if (provider instanceof SummationGenerator summation) {
            double avgSum = 0.0;

            for (NumberProvider child : summation.providers()) {
                double expectedValue = getExpectedValue(child);
                if (expectedValue == -1.0) {
                    return -1.0;
                }

                avgSum += expectedValue;
            }

            return avgSum;
        } else {
            return -1.0;
        }
    }

    @Nullable
    public static BlockPredicate readBlockPredicate(ResourceLocation recipeId, JsonObject json, String key) {
        BlockPredicate blockPredicate = BlockPredicate.fromJson(json.getAsJsonObject(key));
        if (blockPredicate == null) {
            ExDeorum.LOGGER
                .error("Invalid {} for recipe {}, refer to Ex Deorum documentation for syntax: {}", new Object[]{key, recipeId, json.getAsJsonObject(key)});
        }

        return blockPredicate;
    }

    @Nullable
    public static BlockPredicate readBlockPredicateNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {
        BlockPredicate blockPredicate = BlockPredicate.fromNetwork(buffer);
        if (blockPredicate == null) {
            ExDeorum.LOGGER.error("Failed to read block_predicate from network for recipe {}", recipeId);
        }

        return blockPredicate;
    }

    public static boolean isTagEmpty(TagKey<Item> tag) {
        return BuiltInRegistries.f_257033_.m_203431_(tag).map(set -> !set.iterator().hasNext()).orElse(PreferredOres.getPreferredOre(tag) == Items.f_41852_);
    }

    public static LootContext emptyLootContext(ServerLevel level) {
        return new Builder(new LootParams(level, Map.of(), Map.of(), 0.0F)).m_287259_(null);
    }

    public static List<CrookRecipe> getCrookRecipes(BlockState state) {
        return crookRecipeCache.getRecipes(state);
    }

    public static int getHeatValue(BlockState state) {
        return crucibleHeatRecipeCache == null ? 0 : crucibleHeatRecipeCache.getValue(state);
    }

    public static ObjectSet<Entry<BlockState>> getHeatSources() {
        return crucibleHeatRecipeCache.getEntries();
    }

    public static FluidStack readFluidStack(JsonObject json, String key) {
        if (json.has(key)) {
            JsonObject fluidJson = json.getAsJsonObject(key);
            if (fluidJson.has("FluidName")) {
                FluidStack stack = new FluidStack(readFluid(fluidJson, "FluidName"), GsonHelper.m_13927_(fluidJson, "Amount"));
                if (fluidJson.has("Tag")) {
                    stack.setTag(CraftingHelper.getNBT(fluidJson.get("Tag")));
                }

                return stack;
            } else {
                FluidStack stack = new FluidStack(readFluid(fluidJson, "fluid"), GsonHelper.m_13927_(fluidJson, "amount"));
                if (fluidJson.has("nbt")) {
                    stack.setTag(CraftingHelper.getNBT(fluidJson.get("nbt")));
                }

                return stack;
            }
        } else {
            throw new JsonSyntaxException("Missing fluid");
        }
    }

    public static JsonElement writeFluidStackJson(FluidStack fluidStack) {
        JsonObject object = new JsonObject();
        object.addProperty("fluid", getFluidId(fluidStack.getFluid()));
        object.addProperty("amount", fluidStack.getAmount());
        if (fluidStack.hasTag()) {
            object.addProperty("nbt", fluidStack.getTag().m_7916_());
        }

        return object;
    }

    public static JsonPrimitive writeBlockState(BlockState state) {
        ResourceLocation registryKey = BuiltInRegistries.f_256975_.m_7981_(state.m_60734_());
        Collection<Property> properties = state.m_61147_();
        if (properties.isEmpty()) {
            return new JsonPrimitive(registryKey.toString());
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append(registryKey);
            builder.append('[');
            Iterator<Property> iterator = properties.iterator();

            while (iterator.hasNext()) {
                Property property = iterator.next();
                builder.append(property.m_61708_());
                builder.append('=');
                builder.append(property.m_6940_(state.m_61143_(property)));
                if (iterator.hasNext()) {
                    builder.append(',');
                }
            }

            builder.append(']');
            return new JsonPrimitive(builder.toString());
        }
    }

    public static BlockState parseBlockState(String stateString) {
        try {
            return BlockStateParser.m_245437_(BuiltInRegistries.f_256975_.m_255303_(), stateString, false).f_234748_();
        } catch (CommandSyntaxException var2) {
            throw new IllegalArgumentException("Failed to parse BlockState string \"" + stateString + "\"");
        }
    }

    public static String getFluidId(Fluid baseFluid) {
        return BuiltInRegistries.f_257020_.m_7981_(baseFluid).toString();
    }

    public static String writeItemJson(Item result) {
        return BuiltInRegistries.f_257033_.m_7981_(result).toString();
    }

    @Nullable
    public static CompoundTag readNbtTag(JsonObject json, String key) {
        return json.has(key) ? CraftingHelper.getNBT(json.get(key)) : null;
    }
}
