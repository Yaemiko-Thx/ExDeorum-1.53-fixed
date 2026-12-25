package thedarkcolour.exdeorum.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import thedarkcolour.exdeorum.tag.EItemTags;

public class EndCakeBlock extends CakeBlock {
    public EndCakeBlock(Properties properties) {
        super(properties);
        this.m_49959_((BlockState)((BlockState)this.m_49965_().m_61090_()).m_61124_(f_51180_, 6));
    }

    public InteractionResult m_6227_(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.m_21120_(hand);
        if (stack.m_204117_(EItemTags.END_CAKE_MATERIAL)) {
            int bites = (Integer)state.m_61143_(f_51180_);
            if (bites == 0) {
                return InteractionResult.FAIL;
            } else {
                if (!level.f_46443_) {
                    if (!player.m_150110_().f_35937_) {
                        stack.m_41774_(1);
                    }

                    level.m_7731_(pos, (BlockState)state.m_61124_(f_51180_, bites - 1), 3);
                }

                return InteractionResult.m_19078_(level.f_46443_);
            }
        } else if (!player.m_6144_()) {
            int bites = (Integer)state.m_61143_(f_51180_);
            if (!level.f_46443_ && tryTeleport((ServerLevel)level, player)) {
                player.m_36220_(Stats.f_12942_);
                player.m_36324_().m_38707_(2, 0.1F);
                level.m_142346_(player, GameEvent.f_157806_, pos);
                if (bites < 6) {
                    level.m_7731_(pos, (BlockState)state.m_61124_(f_51180_, bites + 1), 3);
                } else {
                    level.m_7471_(pos, false);
                    level.m_142346_(player, GameEvent.f_157794_, pos);
                }
            }

            return InteractionResult.m_19078_(level.f_46443_);
        } else {
            return InteractionResult.PASS;
        }
    }

    private static boolean tryTeleport(ServerLevel level, Player player) {
        if (level.m_46472_() != Level.f_46430_ && player.m_6072_()) {
            ServerLevel endLevel = level.m_7654_().m_129880_(Level.f_46430_);
            if (endLevel != null) {
                player.m_5489_(endLevel);
                return true;
            }
        }

        return false;
    }
}
