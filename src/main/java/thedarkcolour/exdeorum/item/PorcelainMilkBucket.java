package thedarkcolour.exdeorum.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MilkBucketItem;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.registry.EItems;

public class PorcelainMilkBucket extends MilkBucketItem {
    public PorcelainMilkBucket(Properties properties) {
        super(properties);
    }

    public ItemStack m_5922_(ItemStack stack, Level level, LivingEntity living) {
        ItemStack ret = super.m_5922_(new ItemStack(Items.f_42455_), level, living);
        return ret.m_41720_() == Items.f_42446_ ? new ItemStack((ItemLike)EItems.PORCELAIN_BUCKET.get()) : stack;
    }

    @Nullable
    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new PorcelainBucket.CapabilityProvider(stack);
    }
}
