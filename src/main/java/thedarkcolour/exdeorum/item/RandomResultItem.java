package thedarkcolour.exdeorum.item;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.registry.EItems;

public class RandomResultItem extends Item {
    private final TagKey<Item> possibilities;

    public RandomResultItem(Properties properties, TagKey<Item> possibilities) {
        super(properties);
        this.possibilities = possibilities;
    }

    public InteractionResultHolder<ItemStack> m_7203_(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.m_21120_(hand);
        if (level.f_46443_) {
            return InteractionResultHolder.m_19090_(stack);
        } else {
            ArrayList<Item> possibleResults = new ArrayList<>();

            for (Holder<Item> holder : BuiltInRegistries.f_257033_.m_206058_(this.possibilities)) {
                possibleResults.add((Item)holder.m_203334_());
            }

            if (!player.m_150110_().f_35937_) {
                stack.m_41774_(1);
            }

            ItemStack newItem = new ItemStack((ItemLike)Util.m_214621_(possibleResults, level.f_46441_));
            player.m_150109_().m_150079_(newItem);
            return InteractionResultHolder.m_19096_(stack.m_41619_() ? player.m_21120_(hand) : stack);
        }
    }

    public void m_7373_(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag advanced) {
        if (this == EItems.RANDOM_ARMOR_TRIM.get()) {
            tooltip.add(Component.m_237115_("item.exdeorum.random_armor_trim.no_upgrade").m_130940_(ChatFormatting.DARK_GRAY));
        }
    }
}
