package thedarkcolour.exdeorum.compat;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModInfo;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.loot.SummationGenerator;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.RecipeUtil;

public class XeiUtil {
    public static final int ONE_TO_ONE_WIDTH = 72;
    public static final int ONE_TO_ONE_HEIGHT = 18;
    public static final int BARREL_MIXING_WIDTH = 120;
    public static final int BARREL_MIXING_HEIGHT = 18;
    public static final int BARREL_COMPOST_WIDTH = 120;
    public static final int BARREL_COMPOST_HEIGHT = 18;
    public static final Component REQUIRES_CERTAIN_STATE = Component.m_237115_("gui.exdeorum.category.crook.requires_state").m_130940_(ChatFormatting.GRAY);
    public static final int SIEVE_WIDTH = 162;
    public static final int SIEVE_ROW_START = 28;
    public static final int SIEVE_ROW_HEIGHT = 18;
    public static final Component BY_HAND_ONLY_LABEL = Component.m_237115_("gui.exdeorum.category.sieve.by_hand_only").m_130940_(ChatFormatting.RED);
    public static final DecimalFormat FORMATTER = new DecimalFormat();

    public static Component formatChance(double probability) {
        String chance = FORMATTER.format(probability * 100.0);
        return Component.m_237110_("gui.exdeorum.category.sieve.chance", new Object[]{chance}).m_130940_(ChatFormatting.GRAY);
    }

    public static List<BlockState> getStates(BlockPredicate predicate) {
        if (predicate instanceof BlockPredicate.BlockStatePredicate state) {
            return state.possibleStates()
                .filter(blockState -> !blockState.m_61138_(BlockStateProperties.f_61362_) || !(Boolean)blockState.m_61143_(BlockStateProperties.f_61362_))
                .toList();
        } else if (predicate instanceof BlockPredicate.SingleBlockPredicate block) {
            return ImmutableList.of(block.block().m_49966_());
        } else if (predicate instanceof BlockPredicate.TagPredicate tag) {
            ArrayList<BlockState> list = new ArrayList<>();

            for (Holder<Block> holder : BuiltInRegistries.f_256975_.m_206058_(tag.tag())) {
                if (holder.m_203633_()) {
                    list.add(((Block)holder.m_203334_()).m_49966_());
                }
            }

            return list;
        } else {
            throw new IllegalArgumentException("Invalid Block Predicate");
        }
    }

    public static Component getModDisplayName(String modId) {
        String string = ModList.get()
            .getModContainerById(modId)
            .map(ModContainer::getModInfo)
            .<String>map(IModInfo::getDisplayName)
            .orElseGet(() -> StringUtils.capitalize(modId));
        String withoutFormattingCodes = ChatFormatting.m_126649_(string);
        return Component.m_237113_(withoutFormattingCodes == null ? "" : withoutFormattingCodes)
            .m_130938_(style -> style.m_131155_(true).m_131140_(ChatFormatting.BLUE));
    }

    public static List<Component> getBlockTooltip(List<Component> extraDetails, Block block) {
        String modId = BuiltInRegistries.f_256975_.m_7981_(block).m_135827_();
        ArrayList<Component> tooltip = new ArrayList<>();
        tooltip.add(Component.m_237115_(block.m_7705_()));
        tooltip.addAll(extraDetails);
        tooltip.add(getModDisplayName(modId));
        return tooltip;
    }

    public static ImmutableList<Component> getStateRequirements(@Nullable BlockPredicate.BlockStatePredicate predicate) {
        Builder<Component> requirements = ImmutableList.builder();
        if (predicate != null && predicate.properties().m_67666_() instanceof JsonObject obj) {
            for (Entry<String, JsonElement> entry : obj.entrySet()) {
                requirements.add(Component.m_237113_("  " + entry.getKey() + "=" + entry.getValue().toString()).m_130940_(ChatFormatting.GRAY));
            }
        }

        return requirements.build();
    }

    public static List<Component> getExtraDetails(BlockPredicate predicate) {
        List<Component> extraDetails;
        if (predicate instanceof BlockPredicate.TagPredicate tag) {
            extraDetails = ImmutableList.of(Component.m_237113_("#" + tag.tag().f_203868_()).m_130940_(ChatFormatting.GRAY));
        } else if (predicate instanceof BlockPredicate.BlockStatePredicate state) {
            ImmutableList<Component> requirements = getStateRequirements(state);
            extraDetails = new ArrayList<>(requirements.size() + 1);
            extraDetails.add(REQUIRES_CERTAIN_STATE);
            extraDetails.addAll(requirements);
        } else {
            extraDetails = List.of();
        }

        return extraDetails;
    }

    public static void addSieveDropTooltip(boolean byHandOnly, NumberProvider provider, Consumer<Component> tooltipLines) {
        if (byHandOnly) {
            tooltipLines.accept(BY_HAND_ONLY_LABEL);
        }

        if (provider instanceof BinomialDistributionGenerator binomial) {
            if (binomial.f_165653_ instanceof ConstantValue constant && constant.f_165688_ == 1.0F) {
                Component chanceLabel = formatChance(RecipeUtil.getExpectedValue(binomial.f_165654_));
                tooltipLines.accept(chanceLabel);
            } else {
                addAvgOutput(tooltipLines, RecipeUtil.getExpectedValue(provider));
            }

            addMinMaxes(tooltipLines, 0.0, getMax(binomial.f_165653_));
        } else if (provider.getClass() != ConstantValue.class) {
            double val = RecipeUtil.getExpectedValue(provider);
            if (val != -1.0) {
                addAvgOutput(tooltipLines, val);
                if (provider instanceof UniformGenerator || provider instanceof SummationGenerator) {
                    addMinMaxes(tooltipLines, getMin(provider), getMax(provider));
                }
            }
        }
    }

    private static double getMin(NumberProvider provider) {
        if (provider instanceof ConstantValue value) {
            return value.f_165688_;
        } else if (provider instanceof UniformGenerator uniform) {
            return getMin(uniform.f_165774_);
        } else if (provider instanceof BinomialDistributionGenerator) {
            return 0.0;
        } else if (!(provider instanceof SummationGenerator summation)) {
            return 0.0;
        } else {
            double sum = 0.0;

            for (NumberProvider child : summation.providers()) {
                sum += getMin(child);
            }

            return sum;
        }
    }

    private static double getMax(NumberProvider provider) {
        if (provider instanceof ConstantValue value) {
            return value.f_165688_;
        } else if (provider instanceof UniformGenerator uniform) {
            return getMax(uniform.f_165775_);
        } else if (provider instanceof BinomialDistributionGenerator binomial) {
            return getMax(binomial.f_165653_);
        } else if (!(provider instanceof SummationGenerator summation)) {
            return 0.0;
        } else {
            double sum = 0.0;

            for (NumberProvider child : summation.providers()) {
                sum += getMax(child);
            }

            return sum;
        }
    }

    private static void addAvgOutput(Consumer<Component> tooltipLines, double avgValue) {
        String avgOutput = FORMATTER.format(avgValue);
        tooltipLines.accept(Component.m_237110_("gui.exdeorum.category.sieve.average_output", new Object[]{avgOutput}).m_130940_(ChatFormatting.GRAY));
    }

    private static void addMinMaxes(Consumer<Component> tooltipLines, double min, double max) {
        String minFormatted = FORMATTER.format(min);
        String maxFormatted = FORMATTER.format(max);
        tooltipLines.accept(Component.m_237110_("gui.exdeorum.category.sieve.min_output", new Object[]{minFormatted}).m_130940_(ChatFormatting.GRAY));
        tooltipLines.accept(Component.m_237110_("gui.exdeorum.category.sieve.max_output", new Object[]{maxFormatted}).m_130940_(ChatFormatting.GRAY));
    }

    public static void addCrucibleHeatRecipes(XeiUtil.HeatRecipeAcceptor acceptor) {
        Object2IntOpenHashMap<Block> values = new Object2IntOpenHashMap();
        ObjectIterator var2 = RecipeUtil.getHeatSources().iterator();

        while (var2.hasNext()) {
            it.unimi.dsi.fastutil.objects.Object2IntMap.Entry<BlockState> entry = (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry<BlockState>)var2.next();
            BlockState state = (BlockState)entry.getKey();
            Block block = state.m_60734_();
            if (!(block instanceof WallTorchBlock) && block != Blocks.f_50016_) {
                int newValue = entry.getIntValue();
                values.computeInt(block, (key, value) -> {
                    if (value != null) {
                        return Math.max(value, newValue);
                    } else {
                        return newValue == 0 ? null : newValue;
                    }
                });
            }
        }

        var2 = values.object2IntEntrySet().iterator();

        while (var2.hasNext()) {
            it.unimi.dsi.fastutil.objects.Object2IntMap.Entry<Block> entry = (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry<Block>)var2.next();
            acceptor.accept(entry.getIntValue(), ((Block)entry.getKey()).m_49966_());
        }
    }

    static {
        FORMATTER.setMinimumFractionDigits(0);
        FORMATTER.setMaximumFractionDigits(3);
    }

    public interface HeatRecipeAcceptor {
        void accept(int var1, BlockState var2);
    }
}
