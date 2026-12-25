package thedarkcolour.exdeorum.blockentity;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thedarkcolour.exdeorum.menu.AbstractMachineMenu;
import thedarkcolour.exdeorum.registry.EMenus;
import thedarkcolour.exdeorum.tag.EItemTags;

public class MechanicalHammerMenu extends AbstractMachineMenu<MechanicalHammerBlockEntity> {
    private static final ResourceLocation EMPTY_SLOT_HAMMER = new ResourceLocation("exdeorum", "item/empty_slot_hammer");
    private static final int NUM_SLOTS = 3;

    public MechanicalHammerMenu(int containerId, Inventory playerInventory, FriendlyByteBuf data) {
        this(containerId, playerInventory, readPayload(playerInventory, data));
    }

    public MechanicalHammerMenu(int containerId, Inventory playerInventory, MechanicalHammerBlockEntity machine) {
        super((MenuType<?>)EMenus.MECHANICAL_HAMMER.get(), containerId, playerInventory, machine);
        this.m_38897_(machine.inventory.createSlot(0, 32, 35));
        this.m_38897_(machine.inventory.createSlot(1, 56, 35).setBackground(InventoryMenu.f_39692_, EMPTY_SLOT_HAMMER));
        this.m_38897_(machine.inventory.createSlot(2, 116, 35));
        this.addPlayerSlots(playerInventory, 84);
        this.m_38895_(new MechanicalHammerMenu.ProgressDataSlot());
    }

    public ItemStack m_7648_(Player player, int clickedSlot) {
        ItemStack stack = ItemStack.f_41583_;
        Slot slot = (Slot)this.f_38839_.get(clickedSlot);
        if (slot.m_6657_()) {
            ItemStack clickedStack = slot.m_7993_();
            stack = clickedStack.m_41777_();
            if (clickedSlot > 1 && clickedSlot < 3) {
                if (!this.m_38903_(clickedStack, 3, 39, true)) {
                    return ItemStack.f_41583_;
                }
            } else if (clickedSlot < 2) {
                if (!this.m_38903_(clickedStack, 3, 39, false)) {
                    return ItemStack.f_41583_;
                }
            } else if (MechanicalHammerBlockEntity.isValidInput(clickedStack)) {
                if (!this.m_38903_(clickedStack, 0, 1, false)) {
                    return ItemStack.f_41583_;
                }
            } else if (clickedStack.m_204117_(EItemTags.HAMMERS)) {
                if (!this.m_38903_(clickedStack, 1, 2, false)) {
                    return ItemStack.f_41583_;
                }
            } else if (clickedSlot < 30) {
                if (!this.m_38903_(clickedStack, 30, 39, false)) {
                    return ItemStack.f_41583_;
                }
            } else if (clickedSlot < 39 && !this.m_38903_(clickedStack, 3, 30, false)) {
                return ItemStack.f_41583_;
            }

            if (clickedStack.m_41619_()) {
                slot.m_5852_(ItemStack.f_41583_);
            }

            slot.m_6654_();
            if (clickedStack.m_41613_() == stack.m_41613_()) {
                return ItemStack.f_41583_;
            }

            slot.m_142406_(player, clickedStack);
            this.m_38946_();
        }

        return stack;
    }

    private class ProgressDataSlot extends DataSlot {
        public int m_6501_() {
            return MechanicalHammerMenu.this.machine.getGuiProgress();
        }

        public void m_6422_(int value) {
            MechanicalHammerMenu.this.machine.setGuiProgress(value);
        }
    }
}
