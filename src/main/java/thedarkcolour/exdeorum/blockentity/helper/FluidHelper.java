package thedarkcolour.exdeorum.blockentity.helper;

import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;
import net.minecraftforge.fluids.capability.templates.FluidTank;

public class FluidHelper extends FluidTank {
    public FluidHelper(int capacity) {
        super(capacity);
    }

    public int fill(FluidStack resource, FluidAction action) {
        if (resource.isEmpty() || !this.isFluidValid(resource)) {
            return 0;
        } else if (action.simulate()) {
            if (this.fluid.isEmpty()) {
                return Math.min(this.capacity, resource.getAmount());
            } else {
                return !this.fluid.isFluidEqual(resource) ? 0 : Math.min(this.capacity - this.fluid.getAmount(), resource.getAmount());
            }
        } else if (this.fluid.isEmpty()) {
            int amount = Math.min(this.capacity, resource.getAmount());
            this.fluid = new FluidStack(resource, Math.min(this.capacity, amount));
            this.onContentsChanged();
            return amount;
        } else if (!this.fluid.isFluidEqual(resource)) {
            return 0;
        } else {
            int filled = this.capacity - this.fluid.getAmount();
            if (resource.getAmount() < filled) {
                this.fluid.grow(resource.getAmount());
                filled = resource.getAmount();
            } else {
                this.fluid.setAmount(this.capacity);
            }

            if (filled > 0) {
                this.onContentsChanged();
            }

            return filled;
        }
    }

    public FluidTank readFromNBT(CompoundTag nbt) {
        super.readFromNBT(nbt);
        if (!this.fluid.isEmpty()) {
            this.fluid.setAmount(Math.min(this.capacity, this.fluid.getAmount()));
        }

        return this;
    }
}
