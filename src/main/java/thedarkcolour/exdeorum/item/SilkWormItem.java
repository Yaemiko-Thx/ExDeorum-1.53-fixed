package thedarkcolour.exdeorum.item;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thedarkcolour.exdeorum.block.InfestedLeavesBlock;
import thedarkcolour.exdeorum.blockentity.InfestedLeavesBlockEntity;
import thedarkcolour.exdeorum.registry.EBlocks;
import thedarkcolour.exdeorum.registry.ESounds;

public class SilkWormItem extends Item {
    public SilkWormItem(Properties properties) {
        super(properties);
    }

    public InteractionResult m_6225_(UseOnContext context) {
        BlockPos pos = context.m_8083_();
        Level level = context.m_43725_();
        BlockState state = level.m_8055_(pos);
        if (!state.m_60795_() && state.m_204336_(BlockTags.f_13035_) && state.m_60734_() != EBlocks.INFESTED_LEAVES.get()) {
            if (!level.f_46443_) {
                InfestedLeavesBlock.setBlock(level, pos, state);
                level.m_247517_(null, pos, (SoundEvent)ESounds.SILK_WORM_INFEST.get(), SoundSource.BLOCKS);
                if (level.m_7702_(pos) instanceof InfestedLeavesBlockEntity leaves) {
                    leaves.setMimic(state);
                }

                context.m_43722_().m_41774_(1);
            }

            return InteractionResult.m_19078_(level.f_46443_);
        } else {
            return InteractionResult.PASS;
        }
    }

    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        if (entity.f_19797_ == 1 && entity.m_19749_() == null) {
            entity.m_9236_().m_6269_(null, entity, (SoundEvent)ESounds.SILK_WORM_DROP.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
        }

        return false;
    }
}
