package thedarkcolour.exdeorum.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.hammer.HammerRecipe;

public class HammerLootModifier extends LootModifier {
    public static final Codec<HammerLootModifier> CODEC = RecordCodecBuilder.create(inst -> LootModifier.codecStart(inst).apply(inst, HammerLootModifier::new));

    protected HammerLootModifier(LootItemCondition[] conditionsIn) {
        super(conditionsIn);
    }

    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        BlockState state = (BlockState)context.m_78953_(LootContextParams.f_81461_);
        if (state != null) {
            Item itemForm = state.m_60734_().m_5456_();
            if (itemForm != Items.f_41852_) {
                HammerRecipe recipe = this.getRecipe(itemForm);
                if (recipe != null) {
                    ObjectArrayList<ItemStack> newLoot = new ObjectArrayList();
                    int resultAmount = recipe.resultAmount.m_142683_(context);
                    if (context.m_78936_(LootContextParams.f_81463_)) {
                        ItemStack hammer = (ItemStack)context.m_165124_(LootContextParams.f_81463_);
                        resultAmount += calculateFortuneBonus(hammer, context.m_230907_(), resultAmount == 0);
                    }

                    if (resultAmount > 0) {
                        ItemStack result = new ItemStack(recipe.result, resultAmount);
                        result.m_41751_(recipe.getResultNbt());
                        newLoot.add(result);
                    }

                    return newLoot;
                }
            }
        }

        return generatedLoot;
    }

    @Nullable
    protected HammerRecipe getRecipe(Item itemForm) {
        return RecipeUtil.getHammerRecipe(itemForm);
    }

    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    public static int calculateFortuneBonus(ItemStack hammer, RandomSource rand, boolean zeroBaseDrops) {
        int fortune = hammer.getEnchantmentLevel(Enchantments.f_44987_);
        if (fortune != 0) {
            float chance = rand.m_188501_();
            if (zeroBaseDrops) {
                if (chance < 0.06F * fortune) {
                    return 1;
                }
            } else if (chance < 0.03F * fortune) {
                return 1;
            }
        }

        return 0;
    }
}
