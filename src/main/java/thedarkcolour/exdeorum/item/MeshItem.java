package thedarkcolour.exdeorum.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

public class MeshItem extends Item {
    public MeshItem(Properties properties) {
        super(properties);
    }

    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return enchantment == Enchantments.f_44984_ || enchantment == Enchantments.f_44987_;
    }

    public boolean m_8120_(ItemStack pStack) {
        return true;
    }

    public int m_6473_() {
        return 10;
    }
}
