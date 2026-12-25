package thedarkcolour.exdeorum.compat.rei;

import me.shedaniel.rei.api.client.entry.filtering.base.BasicFilteringRule;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.EntryIngredient.Builder;
import me.shedaniel.rei.api.common.entry.type.VanillaEntryTypes;
import me.shedaniel.rei.forge.REIPluginClient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import thedarkcolour.exdeorum.compat.CompatHelper;

@REIPluginClient
public class ExDeorumReiPlugin implements REIClientPlugin {
    public void registerBasicEntryFiltering(BasicFilteringRule<?> rule) {
        rule.hide(() -> {
            Builder builder = EntryIngredient.builder();

            for (ItemLike barrel : CompatHelper.getAvailableBarrels(false)) {
                builder.add(EntryStack.of(VanillaEntryTypes.ITEM, new ItemStack(barrel)));
            }

            for (ItemLike sieve : CompatHelper.getAvailableSieves(false, false)) {
                builder.add(EntryStack.of(VanillaEntryTypes.ITEM, new ItemStack(sieve)));
            }

            for (ItemLike crucible : CompatHelper.getAvailableLavaCrucibles(false)) {
                builder.add(EntryStack.of(VanillaEntryTypes.ITEM, new ItemStack(crucible)));
            }

            for (ItemLike crucible : CompatHelper.getAvailableWaterCrucibles(false)) {
                builder.add(EntryStack.of(VanillaEntryTypes.ITEM, new ItemStack(crucible)));
            }

            for (ItemLike compressedSieve : CompatHelper.getAvailableCompressedSieves(false)) {
                builder.add(EntryStack.of(VanillaEntryTypes.ITEM, new ItemStack(compressedSieve)));
            }

            return builder.build();
        });
    }
}
