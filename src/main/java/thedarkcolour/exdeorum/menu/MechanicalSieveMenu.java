package thedarkcolour.exdeorum.menu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thedarkcolour.exdeorum.blockentity.MechanicalSieveBlockEntity;
import thedarkcolour.exdeorum.registry.EMenus;

public class MechanicalSieveMenu extends AbstractMachineMenu<MechanicalSieveBlockEntity> {
    private static final ResourceLocation EMPTY_SLOT_MESH = new ResourceLocation("exdeorum", "item/empty_slot_mesh");
    private static final int NUM_SLOTS = 22;

    public MechanicalSieveMenu(int containerId, Inventory playerInventory, FriendlyByteBuf data) {
        this(containerId, playerInventory, readPayload(playerInventory, data));
    }

    public MechanicalSieveMenu(int containerId, Inventory playerInventory, MechanicalSieveBlockEntity sieve) {
        super((MenuType<?>)EMenus.MECHANICAL_SIEVE.get(), containerId, playerInventory, sieve);
        this.m_38897_(sieve.inventory.createSlot(0, 26, 30));
        this.m_38897_(sieve.inventory.createSlot(1, 26, 53).setBackground(InventoryMenu.f_39692_, EMPTY_SLOT_MESH));

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 5; c++) {
                this.m_38897_(sieve.inventory.createSlot(2 + r * 5 + c, 80 + c * 18, 15 + r * 18));
            }
        }

        this.addPlayerSlots(playerInventory, 91);
    }

    public ItemStack m_7648_(Player player, int clickedSlot) {
        ItemStack stack = ItemStack.f_41583_;
        Slot slot = (Slot)this.f_38839_.get(clickedSlot);
        if (slot.m_6657_()) {
            ItemStack clickedStack = slot.m_7993_();
            stack = clickedStack.m_41777_();
            if (clickedSlot > 1 && clickedSlot < 22) {
                if (!this.m_38903_(clickedStack, 22, 58, true)) {
                    return ItemStack.f_41583_;
                }
            } else if (clickedSlot < 2) {
                if (!this.m_38903_(clickedStack, 22, 58, false)) {
                    return ItemStack.f_41583_;
                }
            } else if (this.machine.getLogic().isValidInput(clickedStack)) {
                if (!this.m_38903_(clickedStack, 0, 1, false)) {
                    return ItemStack.f_41583_;
                }
            } else if (this.machine.getLogic().isValidMesh(clickedStack)) {
                if (!this.m_38903_(clickedStack, 1, 2, false)) {
                    return ItemStack.f_41583_;
                }
            } else if (clickedSlot < 49) {
                if (!this.m_38903_(clickedStack, 49, 58, false)) {
                    return ItemStack.f_41583_;
                }
            } else if (clickedSlot < 58 && !this.m_38903_(clickedStack, 22, 49, false)) {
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
}
