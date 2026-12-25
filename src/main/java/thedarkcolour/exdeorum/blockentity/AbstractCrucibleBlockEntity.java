package thedarkcolour.exdeorum.blockentity;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.Lazy;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.blockentity.helper.FluidHelper;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.material.AbstractCrucibleMaterial;
import thedarkcolour.exdeorum.recipe.crucible.CrucibleRecipe;
import thedarkcolour.exdeorum.registry.EBlockEntities;
import thedarkcolour.exdeorum.registry.EItems;

public abstract class AbstractCrucibleBlockEntity extends ETankBlockEntity {
    public static final Lazy<HashMap<Item, Block>> MELT_OVERRIDES = Lazy.concurrentOf(() -> {
        HashMap<Item, Block> map = new HashMap<>();
        addMeltOverrides(map);
        return map;
    });
    public static final int MAX_SOLIDS = 1000;
    public static final int MAX_FLUID_CAPACITY = 4000;
    private final AbstractCrucibleBlockEntity.ItemHandler item = new AbstractCrucibleBlockEntity.ItemHandler();
    private final AbstractCrucibleBlockEntity.FluidHandler tank = new AbstractCrucibleBlockEntity.FluidHandler();
    private final LazyOptional<IItemHandler> itemHandler = LazyOptional.of(() -> this.item);
    private final LazyOptional<IFluidHandler> fluidHandler = LazyOptional.of(() -> this.tank);
    @Nullable
    private Block lastMelted;
    @Nullable
    private Fluid fluid = null;
    private short solids;
    private boolean needsLightUpdate;
    public final boolean transparent;

    public AbstractCrucibleBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.transparent = AbstractCrucibleMaterial.TRANSPARENT_CRUCIBLES.contains(state.m_60734_());
    }

    @NotNull
    public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (!this.f_58859_) {
            if (cap == ForgeCapabilities.FLUID_HANDLER) {
                return this.fluidHandler.cast();
            }

            if (cap == ForgeCapabilities.ITEM_HANDLER) {
                return this.itemHandler.cast();
            }
        }

        return super.getCapability(cap, side);
    }

    public void invalidateCaps() {
        super.invalidateCaps();
        this.fluidHandler.invalidate();
        this.itemHandler.invalidate();
    }

    public void m_183515_(CompoundTag nbt) {
        super.m_183515_(nbt);
        nbt.m_128365_("Tank", this.tank.writeToNBT(new CompoundTag()));
        nbt.m_128359_("LastMelted", ForgeRegistries.BLOCKS.getKey(this.lastMelted).toString());
        nbt.m_128359_("Fluid", ForgeRegistries.FLUIDS.getKey(this.fluid).toString());
        nbt.m_128376_("Solids", this.solids);
    }

    public void m_142466_(CompoundTag nbt) {
        super.m_142466_(nbt);
        this.tank.readFromNBT(nbt.m_128469_("Tank"));
        this.lastMelted = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(nbt.m_128461_("LastMelted")));
        this.fluid = (Fluid)ForgeRegistries.FLUIDS.getValue(new ResourceLocation(nbt.m_128461_("Fluid")));
        this.solids = nbt.m_128448_("Solids");
        this.needsLightUpdate = true;
    }

    @Override
    public void writeVisualData(FriendlyByteBuf buffer) {
        buffer.m_236818_(BuiltInRegistries.f_257020_, this.tank.getFluid().getFluid());
        buffer.m_130130_(this.tank.getFluidAmount());
        buffer.m_236818_(BuiltInRegistries.f_256975_, this.lastMelted != null ? this.lastMelted : Blocks.f_50016_);
        buffer.writeShort(this.solids);
    }

    @Override
    public void readVisualData(FriendlyByteBuf buffer) {
        Fluid fluid = (Fluid)buffer.m_236816_(BuiltInRegistries.f_257020_);
        if (fluid == null) {
            this.tank.setFluid(FluidStack.EMPTY);
            buffer.m_130242_();
        } else {
            this.tank.setFluid(new FluidStack(fluid, buffer.m_130242_()));
        }

        Block lastMelted = (Block)buffer.m_236816_(BuiltInRegistries.f_256975_);
        this.lastMelted = lastMelted == Blocks.f_50016_ ? null : lastMelted;
        this.solids = buffer.readShort();
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack playerItem = player.m_21120_(hand);
        if (playerItem.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).isPresent()) {
            return FluidUtil.interactWithFluidHandler(player, hand, this.tank) ? InteractionResult.m_19078_(level.f_46443_) : InteractionResult.PASS;
        } else {
            if (!level.f_46443_) {
                if (playerItem.m_41720_() == Items.f_42590_
                    && this.m_58903_() == EBlockEntities.WATER_CRUCIBLE.get()
                    && (Boolean)EConfig.SERVER.allowWaterBottleTransfer.get()) {
                    FluidStack fluid = new FluidStack(Fluids.f_76193_, 250);
                    if (this.tank.drain(fluid, FluidAction.SIMULATE).getAmount() == 250) {
                        BarrelBlockEntity.extractWaterBottle(this.tank, level, player, playerItem, fluid);
                        this.markUpdated();
                    }
                } else if (this.canInsertItem(playerItem)) {
                    this.tryMelt(playerItem, player.m_150110_().f_35937_ ? stack -> {} : stack -> stack.m_41774_(1));
                }
            }

            return InteractionResult.m_19078_(level.f_46443_);
        }
    }

    @Nullable
    protected abstract CrucibleRecipe getRecipe(ItemStack var1);

    private void tryMelt(ItemStack item, Consumer<ItemStack> shrinkAction) {
        if (!item.m_41619_()) {
            Item meltItem = item.m_41720_();
            CrucibleRecipe recipe = this.getRecipe(item);
            if (recipe == null) {
                this.item.setStackInSlot(0, ItemStack.f_41583_);
            } else {
                FluidStack result = recipe.getResult();
                FluidStack contained = this.tank.getFluid();
                boolean hadPendingSolids = this.solids > 0;
                shrinkAction.accept(item);
                this.solids = (short)Math.min(this.solids + result.getAmount(), 1000);
                if (contained.isEmpty() && !hadPendingSolids) {
                    this.fluid = result.getFluid();
                    this.needsLightUpdate = true;
                }

                HashMap<Item, Block> melts = (HashMap<Item, Block>)MELT_OVERRIDES.get();
                if (melts.containsKey(meltItem)) {
                    this.lastMelted = melts.get(meltItem);
                } else if (meltItem.getClass() == BlockItem.class) {
                    this.lastMelted = ((BlockItem)meltItem).m_40614_();
                } else if (this.lastMelted == null) {
                    this.lastMelted = this.getDefaultMeltBlock();
                }

                this.markUpdated();
            }
        }
    }

    private boolean canInsertItem(ItemStack item) {
        if (item.m_41619_()) {
            return false;
        } else {
            CrucibleRecipe recipe = this.getRecipe(item);
            if (recipe == null) {
                return false;
            } else {
                FluidStack result = recipe.getResult();
                FluidStack contained = this.tank.getFluid();
                return (result.isFluidEqual(contained) || contained.isEmpty() && this.canAddToPendingFluid(result)) && result.getAmount() + this.solids <= 1000;
            }
        }
    }

    private boolean canAddToPendingFluid(FluidStack result) {
        return this.solids == 0 || this.fluid == null || result.getFluid() == this.fluid;
    }

    public abstract int getMeltingRate();

    public int getSolids() {
        return this.solids;
    }

    public FluidTank getTank() {
        return this.tank;
    }

    public abstract Block getDefaultMeltBlock();

    @Nullable
    public Block getLastMelted() {
        return this.lastMelted;
    }

    public void m_7651_() {
        this.itemHandler.invalidate();
        this.fluidHandler.invalidate();
        super.m_7651_();
    }

    private static void addMeltOverrides(HashMap<Item, Block> overrides) {
        overrides.put(Items.f_42799_, Blocks.f_50050_);
        overrides.put(Items.f_42800_, Blocks.f_50051_);
        overrides.put(Items.f_41827_, Blocks.f_50054_);
        overrides.put(Items.f_41826_, Blocks.f_50053_);
        overrides.put(Items.f_41828_, Blocks.f_50055_);
        overrides.put(Items.f_42801_, Blocks.f_50052_);
        overrides.put(Items.f_271375_, Blocks.f_271115_);
        overrides.put(Items.f_220175_, Blocks.f_220838_);
        overrides.put(Items.f_42780_, Blocks.f_50051_);
        overrides.put(Items.f_151079_, Blocks.f_152544_);
        overrides.put((Item)EItems.GRASS_SEEDS.get(), Blocks.f_50440_);
        overrides.put((Item)EItems.MYCELIUM_SPORES.get(), Blocks.f_50195_);
        overrides.put((Item)EItems.WARPED_NYLIUM_SPORES.get(), Blocks.f_50690_);
        overrides.put((Item)EItems.CRIMSON_NYLIUM_SPORES.get(), Blocks.f_50699_);

        for (Entry<ResourceKey<Block>, Block> sapling : ForgeRegistries.BLOCKS.getEntries()) {
            Item item = sapling.getValue().m_5456_();
            if (!overrides.containsKey(item)) {
                ResourceLocation key = sapling.getKey().m_135782_();
                if (key.m_135815_().endsWith("sapling")) {
                    try {
                        overrides.put(
                            item, (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(key.m_135827_(), key.m_135815_().replace("sapling", "leaves")))
                        );
                    } catch (Exception var6) {
                    }
                }
            }
        }
    }

    private class FluidHandler extends FluidHelper {
        public FluidHandler() {
            super(4000);
        }

        public boolean isFluidValid(FluidStack stack) {
            return false;
        }

        protected void onContentsChanged() {
            if (this.fluid.isEmpty() && AbstractCrucibleBlockEntity.this.solids == 0) {
                AbstractCrucibleBlockEntity.this.fluid = null;
            }

            AbstractCrucibleBlockEntity.this.needsLightUpdate = true;
            AbstractCrucibleBlockEntity.this.markUpdated();
        }
    }

    private class ItemHandler extends ItemStackHandler {
        protected void onContentsChanged(int slot) {
            AbstractCrucibleBlockEntity.this.tryMelt(this.getItem(), item -> this.setStackInSlot(0, ItemStack.f_41583_));
        }

        protected int getStackLimit(int slot, @NotNull ItemStack stack) {
            return 1;
        }

        public boolean isItemValid(int slot, @NotNull ItemStack stack) {
            return AbstractCrucibleBlockEntity.this.canInsertItem(stack);
        }

        public ItemStack getItem() {
            return (ItemStack)this.stacks.get(0);
        }
    }

    public static class Ticker implements BlockEntityTicker<AbstractCrucibleBlockEntity> {
        public void tick(Level level, BlockPos pos, BlockState state, AbstractCrucibleBlockEntity crucible) {
            if (crucible.needsLightUpdate) {
                level.m_5518_().m_7174_(crucible.f_58858_);
                crucible.needsLightUpdate = false;
            }

            if (!level.f_46443_) {
                AbstractCrucibleBlockEntity.FluidHandler tank = crucible.tank;
                if (level.m_46467_() % 10L == 0L) {
                    if (crucible.solids <= 0) {
                        return;
                    }

                    int meltingRate = crucible.getMeltingRate();
                    if (meltingRate <= 0) {
                        return;
                    }

                    short delta = (short)Math.min(crucible.solids, meltingRate);
                    if (tank.getSpace() >= delta) {
                        crucible.solids -= delta;
                        if (tank.isEmpty()) {
                            if (crucible.fluid != null) {
                                tank.setFluid(new FluidStack(crucible.fluid, delta));
                                crucible.needsLightUpdate = true;
                            }
                        } else {
                            tank.getFluid().grow(delta);
                        }

                        crucible.markUpdated();
                    }
                }

                if ((Boolean)EConfig.SERVER.cruciblesCollectRainWater.get()
                    && tank.getFluidAmount() < 4000
                    && crucible instanceof WaterCrucibleBlockEntity
                    && level.m_46758_(pos.m_7494_())) {
                    BarrelBlockEntity.fillRainWater(crucible, tank);
                }
            }
        }
    }
}
