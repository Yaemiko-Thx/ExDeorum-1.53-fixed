package thedarkcolour.exdeorum.item;

import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.registry.EFluids;
import thedarkcolour.exdeorum.registry.EItems;

public class PorcelainBucket extends Item {
    private final Supplier<? extends Fluid> fluid;

    public PorcelainBucket(Supplier<? extends Fluid> fluid, Properties properties) {
        super(properties);
        this.fluid = fluid;
    }

    public InteractionResult m_6880_(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (target instanceof Cow && !target.m_6162_()) {
            Level level = player.m_9236_();
            player.m_5496_(SoundEvents.f_11833_, 1.0F, 1.0F);
            if (!level.f_46443_) {
                ItemStack result = ItemUtils.m_41813_(
                    stack.m_41613_() == 1 ? stack.m_41777_() : stack, player, new ItemStack((ItemLike)EItems.PORCELAIN_MILK_BUCKET.get())
                );
                player.m_21008_(hand, result);
            }

            return InteractionResult.m_19078_(level.f_46443_);
        } else {
            return InteractionResult.PASS;
        }
    }

    public InteractionResultHolder<ItemStack> m_7203_(Level level, Player player, InteractionHand pHand) {
        ItemStack stack = player.m_21120_(pHand);
        BlockHitResult hitResult = m_41435_(
            level,
            player,
            this.fluid.get() == Fluids.f_76191_ ? net.minecraft.world.level.ClipContext.Fluid.SOURCE_ONLY : net.minecraft.world.level.ClipContext.Fluid.NONE
        );
        InteractionResultHolder<ItemStack> ret = ForgeEventFactory.onBucketUse(player, level, stack, hitResult);
        if (ret != null) {
            return ret;
        } else if (hitResult.m_6662_() == Type.MISS) {
            return InteractionResultHolder.m_19098_(stack);
        } else if (hitResult.m_6662_() != Type.BLOCK) {
            return InteractionResultHolder.m_19098_(stack);
        } else {
            BlockPos pos = hitResult.m_82425_();
            Direction face = hitResult.m_82434_();
            BlockPos relative = pos.m_121945_(face);
            if (level.m_7966_(player, pos) && player.m_36204_(relative, face, stack)) {
                if (this.fluid.get() != Fluids.f_76191_) {
                    BlockState state = level.m_8055_(pos);
                    BlockPos placePos = this.canBlockContainFluid(level, pos, state) ? pos : relative;
                    if (this.emptyContents(player, level, placePos, hitResult, stack)) {
                        if (player instanceof ServerPlayer serverPlayer) {
                            CriteriaTriggers.f_10591_.m_285767_(serverPlayer, placePos, stack);
                        }

                        player.m_36246_(Stats.f_12982_.m_12902_(this));
                        return InteractionResultHolder.m_19092_(this.getEmptySuccessItem(stack, player), level.m_5776_());
                    } else {
                        return InteractionResultHolder.m_19100_(stack);
                    }
                } else {
                    BlockState state = level.m_8055_(pos);
                    FluidType fluidType = state.m_60819_().getFluidType();
                    if ((fluidType == ForgeMod.WATER_TYPE.get() || fluidType == ForgeMod.LAVA_TYPE.get() || fluidType == EFluids.WITCH_WATER_TYPE.get())
                        && state.m_60734_() instanceof BucketPickup pickup) {
                        ItemStack result = pickup.m_142598_(level, pos, state);
                        if (fluidType == ForgeMod.WATER_TYPE.get()) {
                            result = new ItemStack((ItemLike)EItems.PORCELAIN_WATER_BUCKET.get());
                        } else if (fluidType == ForgeMod.LAVA_TYPE.get()) {
                            result = new ItemStack((ItemLike)EItems.PORCELAIN_LAVA_BUCKET.get());
                        } else {
                            result = new ItemStack((ItemLike)EItems.PORCELAIN_WITCH_WATER_BUCKET.get());
                        }

                        if (!result.m_41619_()) {
                            player.m_36246_(Stats.f_12982_.m_12902_(this));
                            pickup.getPickupSound(state).ifPresent(sound -> player.m_5496_(sound, 1.0F, 1.0F));
                            level.m_142346_(player, GameEvent.f_157816_, pos);
                            ItemStack filled = ItemUtils.m_41813_(stack, player, result);
                            if (!level.f_46443_) {
                                CriteriaTriggers.f_10576_.m_38772_((ServerPlayer)player, result);
                            }

                            return InteractionResultHolder.m_19092_(filled, level.m_5776_());
                        }
                    }

                    return InteractionResultHolder.m_19100_(stack);
                }
            } else {
                return InteractionResultHolder.m_19100_(stack);
            }
        }
    }

    private ItemStack getEmptySuccessItem(ItemStack stack, Player player) {
        if (!player.m_150110_().f_35937_) {
            return this.fluid.get() == Fluids.f_76195_ ? ItemStack.f_41583_ : new ItemStack((ItemLike)EItems.PORCELAIN_BUCKET.get());
        } else {
            return stack;
        }
    }

    public boolean emptyContents(@Nullable Player player, Level level, BlockPos pos, @Nullable BlockHitResult hitResult, @Nullable ItemStack container) {
        if (!(this.fluid.get() instanceof FlowingFluid)) {
            return false;
        } else {
            BlockState state = level.m_8055_(pos);
            Block block = state.m_60734_();
            boolean replacing = state.m_60722_(this.fluid.get());
            boolean canPlaceAtPos = state.m_60795_()
                || replacing
                || block instanceof LiquidBlockContainer liquidContainer && liquidContainer.m_6044_(level, pos, state, this.fluid.get());
            Optional<FluidStack> containedFluidStack = Optional.ofNullable(container).flatMap(FluidUtil::getFluidContained);
            if (!canPlaceAtPos) {
                return hitResult != null && this.emptyContents(player, level, hitResult.m_82425_().m_121945_(hitResult.m_82434_()), null, container);
            } else if (containedFluidStack.isPresent() && this.fluid.get().getFluidType().isVaporizedOnPlacement(level, pos, containedFluidStack.get())) {
                this.fluid.get().getFluidType().onVaporize(player, level, pos, containedFluidStack.get());
                return true;
            } else if (level.m_6042_().f_63857_() && this.fluid.get().m_205067_(FluidTags.f_13131_)) {
                int i = pos.m_123341_();
                int j = pos.m_123342_();
                int k = pos.m_123343_();
                level.m_5594_(
                    player, pos, SoundEvents.f_11937_, SoundSource.BLOCKS, 0.5F, 2.6F + (level.f_46441_.m_188501_() - level.f_46441_.m_188501_()) * 0.8F
                );

                for (int l = 0; l < 8; l++) {
                    level.m_7106_(ParticleTypes.f_123755_, i + Math.random(), j + Math.random(), k + Math.random(), 0.0, 0.0, 0.0);
                }

                return true;
            } else if (block instanceof LiquidBlockContainer liquidContainerx && liquidContainerx.m_6044_(level, pos, state, this.fluid.get())) {
                liquidContainerx.m_7361_(level, pos, state, ((FlowingFluid)this.fluid.get()).m_76068_(false));
                this.playEmptySound(player, level, pos);
                return true;
            } else {
                if (!level.f_46443_ && replacing && !state.m_278721_()) {
                    level.m_46961_(pos, true);
                }

                if (!level.m_7731_(pos, this.fluid.get().m_76145_().m_76188_(), 11) && !state.m_60819_().m_76170_()) {
                    return false;
                } else {
                    this.playEmptySound(player, level, pos);
                    return true;
                }
            }
        }
    }

    protected void playEmptySound(@Nullable Player pPlayer, LevelAccessor pLevel, BlockPos pPos) {
        SoundEvent sound = this.fluid.get().getFluidType().getSound(pPlayer, pLevel, pPos, SoundActions.BUCKET_EMPTY);
        if (sound == null) {
            sound = this.fluid.get().m_205067_(FluidTags.f_13132_) ? SoundEvents.f_11780_ : SoundEvents.f_11778_;
        }

        pLevel.m_5594_(pPlayer, pPos, sound, SoundSource.BLOCKS, 1.0F, 1.0F);
        pLevel.m_142346_(pPlayer, GameEvent.f_157769_, pPos);
    }

    protected boolean canBlockContainFluid(Level level, BlockPos pos, BlockState state) {
        return state.m_60734_() instanceof LiquidBlockContainer block && block.m_6044_(level, pos, state, this.fluid.get());
    }

    @Nullable
    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new PorcelainBucket.CapabilityProvider(stack);
    }

    static class CapabilityProvider implements ICapabilityProvider, IFluidHandlerItem {
        private final LazyOptional<IFluidHandlerItem> holder = LazyOptional.of(() -> this);
        private ItemStack container;

        public CapabilityProvider(ItemStack container) {
            this.container = container;
        }

        @NotNull
        public ItemStack getContainer() {
            return this.container;
        }

        @NotNull
        public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
            return ForgeCapabilities.FLUID_HANDLER_ITEM.orEmpty(cap, this.holder);
        }

        public int getTanks() {
            return 1;
        }

        @NotNull
        public FluidStack getFluidInTank(int tank) {
            return this.getFluid();
        }

        public int getTankCapacity(int tank) {
            return 1000;
        }

        public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
            return stack.getFluid() == Fluids.f_76195_
                || stack.getFluid() == Fluids.f_76193_
                || stack.getFluid() == EFluids.WITCH_WATER.get()
                || ForgeMod.MILK.isPresent() && stack.getFluid() == ForgeMod.MILK.get();
        }

        public int fill(FluidStack resource, FluidAction action) {
            if (this.container.m_41613_() == 1 && resource.getAmount() >= 1000 && this.getFluid().isEmpty() && this.isFluidValid(0, resource)) {
                if (action.execute()) {
                    this.setFluid(resource);
                }

                return 1000;
            } else {
                return 0;
            }
        }

        @NotNull
        public FluidStack drain(FluidStack resource, FluidAction action) {
            if (this.container.m_41613_() == 1 && resource.getAmount() >= 1000) {
                FluidStack stack = this.getFluid();
                if (!stack.isEmpty() && stack.isFluidEqual(resource)) {
                    if (action.execute()) {
                        this.setFluid(FluidStack.EMPTY);
                    }

                    return stack;
                } else {
                    return FluidStack.EMPTY;
                }
            } else {
                return FluidStack.EMPTY;
            }
        }

        @NotNull
        public FluidStack drain(int maxDrain, FluidAction action) {
            if (this.container.m_41613_() == 1 && maxDrain >= 1000) {
                FluidStack fluidStack = this.getFluid();
                if (!fluidStack.isEmpty()) {
                    if (action.execute()) {
                        this.setFluid(FluidStack.EMPTY);
                    }

                    return fluidStack;
                } else {
                    return FluidStack.EMPTY;
                }
            } else {
                return FluidStack.EMPTY;
            }
        }

        FluidStack getFluid() {
            Item item = this.container.m_41720_();
            if (item == EItems.PORCELAIN_LAVA_BUCKET.get()) {
                return new FluidStack(Fluids.f_76195_, 1000);
            } else if (item == EItems.PORCELAIN_WATER_BUCKET.get()) {
                return new FluidStack(Fluids.f_76193_, 1000);
            } else if (item == EItems.PORCELAIN_WITCH_WATER_BUCKET.get()) {
                return new FluidStack((Fluid)EFluids.WITCH_WATER.get(), 1000);
            } else {
                return item == EItems.PORCELAIN_MILK_BUCKET.get() && ForgeMod.MILK.isPresent()
                    ? new FluidStack((Fluid)ForgeMod.MILK.get(), 1000)
                    : FluidStack.EMPTY;
            }
        }

        protected void setFluid(FluidStack fluidStack) {
            if (fluidStack.isEmpty()) {
                this.container = new ItemStack((ItemLike)EItems.PORCELAIN_BUCKET.get());
            } else if (fluidStack.getFluid() == Fluids.f_76195_) {
                this.container = new ItemStack((ItemLike)EItems.PORCELAIN_LAVA_BUCKET.get());
            } else if (fluidStack.getFluid() == Fluids.f_76193_) {
                this.container = new ItemStack((ItemLike)EItems.PORCELAIN_WATER_BUCKET.get());
            } else if (fluidStack.getFluid() == EFluids.WITCH_WATER.get()) {
                this.container = new ItemStack((ItemLike)EItems.PORCELAIN_WITCH_WATER_BUCKET.get());
            } else if (ForgeMod.MILK.isPresent() && fluidStack.getFluid() == ForgeMod.MILK.get()) {
                this.container = new ItemStack((ItemLike)EItems.PORCELAIN_MILK_BUCKET.get());
            }
        }
    }
}
