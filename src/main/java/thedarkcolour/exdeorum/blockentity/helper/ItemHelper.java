package thedarkcolour.exdeorum.blockentity.helper;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;
import org.jetbrains.annotations.NotNull;

public class ItemHelper extends ItemStackHandler {
    public ItemHelper(int size) {
        super(size);
    }

    public boolean canMachineExtract(int slot) {
        return true;
    }

    @NotNull
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        return this.canMachineExtract(slot) ? this.takeOutItem(slot, amount, simulate) : ItemStack.f_41583_;
    }

    public ItemStack takeOutItem(int slot, int amount, boolean simulate) {
        return super.extractItem(slot, amount, simulate);
    }

    public ItemHelper.Slot createSlot(int index, int x, int y) {
        return new ItemHelper.Slot(index, x, y);
    }

    public class Slot extends SlotItemHandler {
        public Slot(int index, int x, int y) {
            super(ItemHelper.this, index, x, y);
        }

        @NotNull
        public ItemStack m_6201_(int amount) {
            return ItemHelper.this.takeOutItem(this.m_150661_(), amount, false);
        }

        public boolean m_8010_(Player playerIn) {
            return !ItemHelper.this.takeOutItem(this.m_150661_(), 1, true).m_41619_();
        }
    }
}
