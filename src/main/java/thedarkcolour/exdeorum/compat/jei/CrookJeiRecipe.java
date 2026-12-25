package thedarkcolour.exdeorum.compat.jei;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.compat.XeiUtil;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.crook.CrookRecipe;

abstract sealed class CrookJeiRecipe permits CrookJeiRecipe.StatesRecipe, CrookJeiRecipe.BlockRecipe {
    public final List<BlockState> states;
    public Item result;
    @Nullable
    private final CompoundTag resultNbt;
    public float chance;

    public CrookJeiRecipe(List<BlockState> states, Item result, @Nullable CompoundTag resultNbt, float chance) {
        this.states = states;
        this.result = result;
        this.resultNbt = resultNbt;
        this.chance = chance;
    }

    public abstract void addIngredients(IRecipeLayoutBuilder var1);

    static CrookJeiRecipe create(CrookRecipe recipe) {
        if (recipe.blockPredicate() instanceof BlockPredicate.BlockStatePredicate state) {
            return new CrookJeiRecipe.StatesRecipe(
                state,
                state.possibleStates()
                    .filter(blockState -> !blockState.m_61138_(BlockStateProperties.f_61362_) || !(Boolean)blockState.m_61143_(BlockStateProperties.f_61362_))
                    .toList(),
                recipe.result(),
                recipe.resultNbt(),
                recipe.chance()
            );
        } else if (recipe.blockPredicate() instanceof BlockPredicate.SingleBlockPredicate block) {
            return new CrookJeiRecipe.BlockRecipe(block.block(), recipe.result(), recipe.resultNbt(), recipe.chance());
        } else if (recipe.blockPredicate() instanceof BlockPredicate.TagPredicate tag) {
            ArrayList<BlockState> list = new ArrayList<>();

            for (Holder<Block> holder : BuiltInRegistries.f_256975_.m_206058_(tag.tag())) {
                if (holder.m_203633_()) {
                    list.add(((Block)holder.m_203334_()).m_49966_());
                }
            }

            return new CrookJeiRecipe.TagRecipe(tag.tag(), List.copyOf(list), recipe.result(), recipe.resultNbt(), recipe.chance());
        } else {
            throw new IllegalArgumentException("Invalid crook recipe??  ->  " + recipe);
        }
    }

    @Nullable
    public CompoundTag getResultNbt() {
        return this.resultNbt == null ? null : this.resultNbt.m_6426_();
    }

    static final class BlockRecipe extends CrookJeiRecipe {
        private final ItemStack itemIngredient;

        BlockRecipe(Block block, Item result, @Nullable CompoundTag resultNbt, float chance) {
            super(ImmutableList.of(block.m_49966_()), result, resultNbt, chance);
            Item item = block.m_5456_();
            if (item == Items.f_41852_) {
                this.itemIngredient = ItemStack.f_41583_;
            } else {
                this.itemIngredient = new ItemStack(item);
            }
        }

        @Override
        public void addIngredients(IRecipeLayoutBuilder builder) {
            if (!this.itemIngredient.m_41619_()) {
                builder.addInvisibleIngredients(RecipeIngredientRole.INPUT).addItemStack(this.itemIngredient);
            }
        }
    }

    static sealed class StatesRecipe extends CrookJeiRecipe permits CrookJeiRecipe.TagRecipe {
        private final List<ItemStack> itemIngredients;
        public final List<Component> requirements;

        StatesRecipe(
            @Nullable BlockPredicate.BlockStatePredicate predicate, List<BlockState> states, Item result, @Nullable CompoundTag resultNbt, float chance
        ) {
            super(states, result, resultNbt, chance);
            Builder<ItemStack> itemIngredients = ImmutableList.builder();
            HashSet<Block> blocks = new HashSet<>();

            for (BlockState state : this.states) {
                Block block = state.m_60734_();
                if (blocks.add(block)) {
                    Item item = block.m_5456_();
                    if (item != Items.f_41852_) {
                        itemIngredients.add(new ItemStack(item));
                    }
                }
            }

            this.itemIngredients = itemIngredients.build();
            this.requirements = XeiUtil.getStateRequirements(predicate);
        }

        @Override
        public void addIngredients(IRecipeLayoutBuilder builder) {
            if (!this.itemIngredients.isEmpty()) {
                builder.addInvisibleIngredients(RecipeIngredientRole.INPUT).addItemStacks(this.itemIngredients);
            }
        }
    }

    static final class TagRecipe extends CrookJeiRecipe.StatesRecipe {
        public final TagKey<Block> tag;

        public TagRecipe(TagKey<Block> tag, List<BlockState> states, Item result, @Nullable CompoundTag resultNbt, float chance) {
            super(null, states, result, resultNbt, chance);
            this.tag = tag;
        }
    }
}
