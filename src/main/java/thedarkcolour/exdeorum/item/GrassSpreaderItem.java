package thedarkcolour.exdeorum.item;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thedarkcolour.exdeorum.registry.EItems;
import thedarkcolour.exdeorum.registry.ESounds;

public class GrassSpreaderItem extends Item {
    private final Supplier<BlockState> grassState;

    public GrassSpreaderItem(Properties properties, Supplier<BlockState> grassState) {
        super(properties);
        this.grassState = grassState;
    }

    public InteractionResult m_6225_(UseOnContext ctx) {
        Level level = ctx.m_43725_();
        BlockPos pos = ctx.m_8083_();
        Player player = ctx.m_43723_();
        BlockState state = level.m_8055_(pos);
        BlockState grass = this.grassState.get();
        if (!this.canSpread(state) || grass == state) {
            return InteractionResult.PASS;
        } else if (level.f_46443_) {
            level.m_142052_(pos, grass);
            return InteractionResult.SUCCESS;
        } else {
            level.m_7731_(pos, grass, 3);
            level.m_247517_(null, pos, (SoundEvent)ESounds.GRASS_SEEDS_PLACE.get(), SoundSource.BLOCKS);
            if (player == null || !player.m_150110_().f_35937_) {
                ctx.m_43722_().m_41774_(1);
            }

            return InteractionResult.CONSUME;
        }
    }

    public InteractionResult m_6880_(ItemStack stack, Player player, LivingEntity target, InteractionHand pUsedHand) {
        if (stack.m_41720_() == EItems.MYCELIUM_SPORES.get() && target instanceof Cow cow) {
            MushroomCow mushroomCow = (MushroomCow)EntityType.f_20504_.m_20615_(cow.m_9236_());
            if (mushroomCow != null) {
                if (!player.m_150110_().f_35937_) {
                    stack.m_41774_(1);
                }

                cow.m_146870_();
                mushroomCow.m_6027_(cow.m_20185_(), cow.m_20186_(), cow.m_20189_());
                mushroomCow.m_21153_(cow.m_21223_());
                mushroomCow.f_20883_ = cow.f_20883_;
                if (cow.m_8077_()) {
                    mushroomCow.m_6593_(cow.m_7770_());
                    mushroomCow.m_20340_(cow.m_20151_());
                }

                if (cow.m_21532_()) {
                    mushroomCow.m_21530_();
                }

                mushroomCow.m_20331_(cow.m_20147_());
                cow.m_9236_().m_7967_(mushroomCow);
                if (!cow.m_9236_().f_46443_) {
                    ((ServerLevel)cow.m_9236_()).m_8767_(ParticleTypes.f_123813_, cow.m_20185_(), cow.m_20227_(0.5), cow.m_20189_(), 1, 0.0, 0.0, 0.0, 0.0);
                }

                cow.m_5496_(SoundEvents.f_12071_, 2.0F, 1.0F);
            }
        }

        return InteractionResult.PASS;
    }

    public boolean canSpread(BlockState state) {
        return state.m_204336_(BlockTags.f_144274_);
    }
}
