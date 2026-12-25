package thedarkcolour.exdeorum.item;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.blockentity.BarrelBlockEntity;
import thedarkcolour.exdeorum.registry.ESounds;
import thedarkcolour.exdeorum.tag.EBlockTags;

public class WateringCanItem extends Item {
    private static final int WATERING_INTERVAL = 4;
    private static final int STARTUP_TIME = 10;
    private static boolean isWatering = false;
    private final int capacity;
    private final boolean renewing;
    private final boolean usableInMachines;

    public WateringCanItem(int capacity, Properties properties) {
        super(properties);
        this.capacity = capacity;
        this.renewing = capacity >= 4000;
        this.usableInMachines = false;
    }

    protected WateringCanItem(boolean usableInMachines, Properties properties) {
        super(properties);
        this.capacity = 4000;
        this.renewing = true;
        this.usableInMachines = usableInMachines;
    }

    public static ItemStack getFull(Supplier<? extends Item> wateringCan) {
        ItemStack stack = new ItemStack((ItemLike)wateringCan.get());
        stack.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM)
            .ifPresent(handler -> handler.fill(new FluidStack(Fluids.f_76193_, Integer.MAX_VALUE), FluidAction.EXECUTE));
        return stack;
    }

    public boolean m_142522_(ItemStack stack) {
        return this.renewing
            ? stack.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).map(handler -> handler.getFluidInTank(0).getAmount() < this.capacity).orElse(true)
            : true;
    }

    public int m_142159_(ItemStack pStack) {
        return 4159204;
    }

    public int m_142158_(ItemStack stack) {
        return stack.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM)
            .map(fluidHandler -> Math.round(fluidHandler.getFluidInTank(0).getAmount() * 13.0F / this.capacity))
            .orElse(0);
    }

    public int m_8105_(ItemStack stack) {
        return 72000;
    }

    public UseAnim m_6164_(ItemStack stack) {
        return UseAnim.NONE;
    }

    public void m_7373_(ItemStack stack, @Nullable Level pLevel, List<Component> tooltip, TooltipFlag pIsAdvanced) {
        stack.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM)
            .ifPresent(
                fluidHandler -> tooltip.add(
                    Component.m_237115_("block.minecraft.water")
                        .m_7220_(
                            Component.m_237110_(
                                "item.exdeorum.watering_can_fluid_display", new Object[]{fluidHandler.getFluidInTank(0).getAmount(), this.capacity}
                            )
                        )
                        .m_130940_(ChatFormatting.GRAY)
                )
            );
    }

    public InteractionResultHolder<ItemStack> m_7203_(Level level, Player player, InteractionHand hand) {
        ItemStack itemInHand = player.m_21120_(hand);
        return itemInHand.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).map(fluidHandler -> {
            if (fluidHandler.getFluidInTank(0).getAmount() < this.capacity) {
                BlockHitResult hitResult = m_41435_(level, player, Fluid.SOURCE_ONLY);
                if (hitResult.m_6662_() == Type.BLOCK) {
                    BlockPos pos = hitResult.m_82425_();
                    BlockState state = level.m_8055_(pos);
                    if (state.m_60819_().m_76152_() == Fluids.f_76193_ && state.m_60734_() instanceof BucketPickup pickup) {
                        if (!level.f_46443_) {
                            fluidHandler.fill(new FluidStack(Fluids.f_76193_, 1000), FluidAction.EXECUTE);
                            pickup.m_142598_(level, pos, state);
                            pickup.getPickupSound(state).ifPresent(sound -> player.m_5496_(sound, 1.0F, 1.0F));
                        }

                        return InteractionResultHolder.m_19092_(itemInHand, level.f_46443_);
                    }
                }
            }

            if (!fluidHandler.getFluidInTank(0).isEmpty()) {
                boolean realPlayer = !(player instanceof FakePlayer);
                if (realPlayer) {
                    player.m_6672_(hand);
                } else if (this.usableInMachines) {
                    this.m_5929_(level, player, itemInHand, 72000);
                }

                return InteractionResultHolder.m_19096_(itemInHand);
            } else {
                return InteractionResultHolder.m_19098_(itemInHand);
            }
        }).orElse(InteractionResultHolder.m_19098_(itemInHand));
    }

    public void m_5929_(Level level, LivingEntity living, ItemStack stack, int remainingTicks) {
        int useTicks = 72000 - remainingTicks;
        if (useTicks >= 10 || living instanceof FakePlayer) {
            stack.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM)
                .ifPresent(
                    fluidHandler -> {
                        if (!fluidHandler.getFluidInTank(0).isEmpty()) {
                            double reachDist = living instanceof Player player
                                ? player.getBlockReach()
                                : living.m_21133_((Attribute)ForgeMod.BLOCK_REACH.get());
                            if (living.m_19907_(reachDist, 0.0F, true) instanceof BlockHitResult blockHit && blockHit.m_6662_() == Type.BLOCK) {
                                BlockPos pos = blockHit.m_82425_();
                                BlockState state = level.m_8055_(pos);
                                if (!level.f_46443_) {
                                    if (useTicks % 4 == 0) {
                                        this.tryWatering((ServerLevel)level, pos, state);
                                        if ((!this.renewing || fluidHandler.getFluidInTank(0).getAmount() != this.capacity)
                                            && !(living instanceof Player playerx && playerx.m_150110_().f_35937_)) {
                                            ((WateringCanItem.CapabilityProvider)fluidHandler).drain();
                                        }
                                    }

                                    if (useTicks % 2 == 0) {
                                        this.waterParticles(level, pos, state);
                                    }

                                    if ((useTicks - 10) % 20 == 0) {
                                        level.m_5594_(
                                            null,
                                            pos,
                                            (SoundEvent)ESounds.WATERING_CAN_USE.get(),
                                            living.m_5720_(),
                                            this.getClass() == WideWateringCanItem.class ? 0.6F : 0.3F,
                                            1.5F
                                        );
                                    }
                                } else {
                                    isWatering = true;
                                }
                            } else {
                                isWatering = false;
                            }
                        } else {
                            living.m_5810_();
                            isWatering = false;
                        }
                    }
                );
        }
    }

    public void m_5551_(ItemStack stack, Level level, LivingEntity living, int timeCharged) {
        if (timeCharged > 10) {
            level.m_7785_(
                living.m_20185_(), living.m_20186_(), living.m_20189_(), (SoundEvent)ESounds.WATERING_CAN_STOP.get(), living.m_5720_(), 0.6F, 0.7F, false
            );
        }
    }

    protected void tryWatering(ServerLevel level, BlockPos pos, BlockState state) {
        if (state.m_204336_(EBlockTags.WATERING_CAN_TICKABLE)) {
            if (state.m_204336_(BlockTags.f_13104_)) {
                if (level.f_46441_.m_188503_(3) == 0) {
                    state.m_222972_(level, pos, level.f_46441_);
                    level.m_46796_(1505, pos, 0);
                }
            } else if (state.m_60734_() instanceof SugarCaneBlock block) {
                MutableBlockPos cursor = pos.m_122032_();

                while (level.m_46739_(cursor.m_122184_(0, 1, 0)) && level.m_8055_(cursor).m_60734_() == block) {
                }

                BlockState topState = level.m_8055_(cursor.m_122184_(0, -1, 0));
                topState.m_222972_(level, cursor, level.f_46441_);
            } else {
                state.m_222972_(level, pos, level.f_46441_);
            }
        } else if (BarrelBlockEntity.isHotFluid(state.m_60819_().getFluidType())) {
            level.m_46796_(1501, pos, 0);
        } else if (state.m_60734_() == Blocks.f_50093_) {
            hydrateFarmland(level, pos, state);
        }

        BlockPos below = pos.m_7495_();
        BlockState belowState = level.m_8055_(below);
        if (belowState.m_60734_() == Blocks.f_50093_) {
            hydrateFarmland(level, below, belowState);
        }
    }

    private static void hydrateFarmland(ServerLevel level, BlockPos pos, BlockState state) {
        BlockPos randomPos = pos.m_7918_(level.f_46441_.m_216332_(-1, 1), 0, level.f_46441_.m_216332_(-1, 1));
        if (randomPos != pos) {
            pos = randomPos;
            state = level.m_8055_(randomPos);
            if (state.m_60734_() != Blocks.f_50093_) {
                return;
            }
        }

        if ((Integer)state.m_61143_(FarmBlock.f_53243_) < 7) {
            level.m_46597_(pos, (BlockState)state.m_61124_(FarmBlock.f_53243_, 7));
        }
    }

    protected void waterParticles(Level level, BlockPos pos, BlockState state) {
        if (level instanceof ServerLevel serverLevel) {
            double x = pos.m_123341_() + 0.5 + level.f_46441_.m_188583_() / 8.0;
            double y = pos.m_123342_();
            double z = pos.m_123343_() + 0.5 + level.f_46441_.m_188583_() / 8.0;
            VoxelShape collisionShape = state.m_60812_(level, pos);
            if (!collisionShape.m_83281_()) {
                y += collisionShape.m_83297_(Axis.Y);
            }

            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (level.f_46441_.m_188499_()) {
                        serverLevel.m_8767_(ParticleTypes.f_123761_, x + i * 0.33, y, z + j * 0.33, 2, 0.0, 0.0, 0.0, 0.2);
                    }
                }
            }
        }
    }

    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new WateringCanItem.CapabilityProvider(stack, this.capacity);
    }

    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(WateringCanItem.ClientExtensions.INSTANCE);
    }

    private static class CapabilityProvider extends FluidHandlerItemStack {
        public CapabilityProvider(@NotNull ItemStack container, int capacity) {
            super(container, capacity);
        }

        public boolean canFillFluidType(FluidStack fluid) {
            return fluid.getFluid() == Fluids.f_76193_;
        }

        public boolean canDrainFluidType(FluidStack fluid) {
            return false;
        }

        public void drain() {
            FluidStack contained = this.getFluid();
            int drainAmount = Math.min(contained.getAmount(), 1);
            FluidStack drained = contained.copy();
            drained.setAmount(drainAmount);
            contained.shrink(drainAmount);
            if (contained.isEmpty()) {
                this.setContainerToEmpty();
            } else {
                this.setFluid(contained);
            }
        }
    }

    private static enum ClientExtensions implements IClientItemExtensions {
        INSTANCE;

        public boolean applyForgeHandTransform(
            PoseStack poseStack, LocalPlayer player, HumanoidArm arm, ItemStack itemInHand, float partialTick, float equipProcess, float swingProcess
        ) {
            if (player.m_6117_()) {
                int useTicks = 71999 - player.m_21212_();
                float step = useTicks + partialTick;
                float startProgress = easeOutCubic(Math.min(step, 10.0F) / 10.0F);
                poseStack.m_85837_(-0.2 * startProgress, -0.2 * startProgress, 0.0);
                if (startProgress == 1.0F && WateringCanItem.isWatering) {
                    float sin = Mth.m_14031_(0.35F * (step - 10.0F));
                    poseStack.m_272245_(com.mojang.math.Axis.f_252529_.m_252977_(10.0F * sin), 0.0F, 0.0F, -0.2F);
                }

                float rotate = Mth.m_14179_(startProgress, 0.0F, (float) (Math.PI / 180.0));
                poseStack.m_272245_(com.mojang.math.Axis.f_252403_.m_252961_(rotate * 15.0F), -0.75F, 0.0F, 0.0F);
                int i = arm == HumanoidArm.RIGHT ? 1 : -1;
                poseStack.m_252880_(i * 0.56F, -0.52F + (player.m_6117_() ? 0.0F : equipProcess) * -0.6F, -0.72F);
                return true;
            } else {
                return false;
            }
        }

        private static float easeOutCubic(float progress) {
            float opposite = 1.0F - progress;
            return 1.0F - opposite * opposite * opposite;
        }
    }
}
