package thedarkcolour.exdeorum.blockentity;

import java.util.function.Function;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.EnergyStorage;
import net.minecraftforge.network.NetworkHooks;
import thedarkcolour.exdeorum.blockentity.helper.EnergyHelper;
import thedarkcolour.exdeorum.blockentity.helper.ItemHelper;

public abstract class AbstractMachineBlockEntity<M extends AbstractMachineBlockEntity<M>> extends EBlockEntity implements MenuProvider {
    public final ItemHelper inventory;
    public final EnergyHelper energy;
    protected int redstoneMode;
    protected boolean hasRedstonePower;
    private final LazyOptional<ItemHelper> capabilityInventory;
    private final LazyOptional<EnergyStorage> capabilityEnergy;

    public AbstractMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Function<M, ItemHelper> inventory, int maxEnergy) {
        super(type, pos, state);
        this.inventory = inventory.apply((M)this);
        this.energy = new EnergyHelper(maxEnergy);
        this.capabilityInventory = LazyOptional.of(() -> this.inventory);
        this.capabilityEnergy = LazyOptional.of(() -> this.energy);
    }

    protected void m_183515_(CompoundTag nbt) {
        super.m_183515_(nbt);
        nbt.m_128365_("inventory", this.inventory.serializeNBT());
        nbt.m_128405_("energy", this.energy.getEnergyStored());
        nbt.m_128405_("redstoneMode", this.redstoneMode);
    }

    public void m_142466_(CompoundTag nbt) {
        super.m_142466_(nbt);
        this.inventory.deserializeNBT(nbt.m_128469_("inventory"));
        this.energy.setStoredEnergy(nbt.m_128451_("energy"));
        this.redstoneMode = Mth.m_14045_(nbt.m_128451_("redstoneMode"), 0, 2);
    }

    public void onLoad() {
        this.checkPoweredState(this.f_58857_, this.f_58858_);
    }

    public void checkPoweredState(Level level, BlockPos pos) {
        this.hasRedstonePower = level.m_276867_(pos);
    }

    public void setRedstoneMode(int redstoneMode) {
        this.redstoneMode = redstoneMode;
    }

    public int getRedstoneMode() {
        return this.redstoneMode;
    }

    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ENERGY) {
            return this.capabilityEnergy.cast();
        } else {
            return cap == ForgeCapabilities.ITEM_HANDLER ? this.capabilityInventory.cast() : super.getCapability(cap, side);
        }
    }

    public void invalidateCaps() {
        super.invalidateCaps();
        this.capabilityEnergy.invalidate();
        this.capabilityInventory.invalidate();
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player instanceof ServerPlayer serverPlayer) {
            NetworkHooks.openScreen(serverPlayer, this, buffer -> {
                buffer.m_130064_(this.m_58899_());
                buffer.writeByte(this.redstoneMode);
            });
            return InteractionResult.CONSUME;
        } else {
            return InteractionResult.SUCCESS;
        }
    }

    public boolean stillValid(Player player) {
        return this.f_58857_.m_7702_(this.f_58858_) != this
            ? false
            : player.m_20275_(this.f_58858_.m_123341_() + 0.5, this.f_58858_.m_123342_() + 0.5, this.f_58858_.m_123343_() + 0.5) <= 64.0;
    }

    protected abstract boolean isRunning();

    protected abstract void tryStartRunning();

    protected abstract void runMachineTick();

    protected abstract int getEnergyConsumption();

    protected void noEnergyTick() {
    }

    public static class ServerTicker<M extends AbstractMachineBlockEntity<M>> implements BlockEntityTicker<M> {
        public void tick(Level level, BlockPos pos, BlockState state, M machine) {
            if (machine.redstoneMode == 0 || machine.redstoneMode == 1 != machine.hasRedstonePower) {
                int energyConsumption = machine.getEnergyConsumption();
                if (machine.energy.getEnergyStored() >= energyConsumption) {
                    if (!machine.isRunning()) {
                        machine.tryStartRunning();
                    }

                    if (machine.isRunning()) {
                        machine.energy.extractEnergy(energyConsumption, false);
                        machine.runMachineTick();
                    }
                } else {
                    machine.noEnergyTick();
                }
            }
        }
    }
}
