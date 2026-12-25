package thedarkcolour.exdeorum.item;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags.Items;
import thedarkcolour.exdeorum.registry.EItems;

public class CrookItem extends Item {
    private final float speed;

    public CrookItem(Properties properties, float speed) {
        super(properties);
        this.speed = speed;
    }

    public float m_8102_(ItemStack pStack, BlockState pState) {
        return pState.m_204336_(BlockTags.f_13035_) ? this.speed : 1.0F;
    }

    public boolean m_6813_(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity living) {
        if (!level.f_46443_ && state.m_60800_(level, pos) != 0.0F) {
            stack.m_41622_(1, living, p_40992_ -> p_40992_.m_21166_(EquipmentSlot.MAINHAND));
        }

        return true;
    }

    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return enchantment == Enchantments.f_44987_ || enchantment == Enchantments.f_44986_ || enchantment == Enchantments.f_44984_;
    }

    public boolean m_6832_(ItemStack tool, ItemStack material) {
        return this == EItems.BONE_CROOK.get() ? material.m_204117_(Items.BONES) : material.m_204117_(ItemTags.f_13168_);
    }

    public InteractionResult m_6880_(ItemStack stack, Player playerIn, LivingEntity living, InteractionHand hand) {
        Vec3 difference = playerIn.m_20182_().m_82546_(living.m_20182_());
        double distance = difference.m_165924_();
        double scalarX = difference.f_82479_ / distance;
        double scalarZ = difference.f_82481_ / distance;
        double dx = scalarX * 1.5;
        double dz = scalarZ * 1.5;
        living.m_20256_(living.m_20184_().m_82520_(dx, 0.0, dz));
        return InteractionResult.SUCCESS;
    }
}
