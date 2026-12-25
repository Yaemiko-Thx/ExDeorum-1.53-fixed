package thedarkcolour.exdeorum.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SculkShriekerBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Math;
import thedarkcolour.exdeorum.registry.ESounds;

public class SculkCoreItem extends Item {
    public SculkCoreItem(Properties properties) {
        super(properties);
    }

    public InteractionResult m_6225_(UseOnContext context) {
        Level level = context.m_43725_();
        BlockPos pos = context.m_8083_();
        BlockState state = level.m_8055_(pos);
        if (state.m_60734_() == Blocks.f_220858_ && !(Boolean)state.m_61143_(SculkShriekerBlock.f_222154_)) {
            ItemStack stack = context.m_43722_();
            Player player = context.m_43723_();
            if (!level.f_46443_) {
                if (!player.m_150110_().f_35937_) {
                    stack.m_41774_(1);
                }

                level.m_7731_(pos, (BlockState)state.m_61124_(SculkShriekerBlock.f_222154_, true), 3);
            } else {
                RandomSource rand = level.f_46441_;

                for (int i = 0; i < 10; i++) {
                    int j = i * 36;
                    double radians = Math.toRadians(j);

                    for (int k = 0; k < 3; k++) {
                        level.m_7106_(
                            ParticleTypes.f_123760_,
                            pos.m_123341_() + 0.5 + 0.3 * (-0.5 + rand.m_188501_()),
                            pos.m_123342_() + 0.5625,
                            pos.m_123343_() + 0.5 + 0.3 * (-0.5 + rand.m_188501_()),
                            Math.cos(radians) * 0.15,
                            0.15,
                            Math.sin(radians) * 0.15
                        );
                    }
                }
            }

            level.m_5594_(null, pos, (SoundEvent)ESounds.SCULK_CORE_ACTIVATE.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
            return InteractionResult.m_19078_(level.f_46443_);
        } else {
            return InteractionResult.PASS;
        }
    }
}
