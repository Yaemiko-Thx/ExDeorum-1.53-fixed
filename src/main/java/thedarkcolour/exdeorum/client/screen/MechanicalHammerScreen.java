package thedarkcolour.exdeorum.client.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.blockentity.MechanicalHammerMenu;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.menu.AbstractMachineMenu;

public class MechanicalHammerScreen extends AbstractContainerScreen<MechanicalHammerMenu> {
    private static final ResourceLocation BACKGROUND_TEXTURE = new ResourceLocation("exdeorum", "textures/gui/container/mechanical_hammer.png");
    public static final int RECIPE_CLICK_AREA_POS_X = 80;
    public static final int RECIPE_CLICK_AREA_POS_Y = 34;
    public static final int RECIPE_CLICK_AREA_WIDTH = 23;
    public static final int RECIPE_CLICK_AREA_HEIGHT = 16;
    @Nullable
    private RedstoneControlWidget redstoneControlWidget;

    public MechanicalHammerScreen(MechanicalHammerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.f_97726_ = 176;
        this.f_97727_ = 166;
    }

    protected void m_7856_() {
        super.m_7856_();
        this.redstoneControlWidget = new RedstoneControlWidget(
            (AbstractMachineMenu<?>)this.f_97732_, BACKGROUND_TEXTURE, this.f_97735_ + this.f_97726_, this.f_97736_ + 3
        );
        this.m_142416_(this.redstoneControlWidget);
    }

    @Nullable
    public RedstoneControlWidget getRedstoneControlWidget() {
        return this.redstoneControlWidget;
    }

    protected void m_7286_(GuiGraphics graphics, float pPartialTick, int pMouseX, int pMouseY) {
        int left = this.f_97735_;
        int top = this.f_97736_;
        graphics.m_280218_(BACKGROUND_TEXTURE, left, top, 0, 0, this.f_97726_, this.f_97727_);
        int energy = Mth.m_14143_(
            54.0F * ((float)((MechanicalHammerMenu)this.f_97732_).prevEnergy / ((Integer)EConfig.SERVER.mechanicalSieveEnergyStorage.get()).intValue())
        );
        graphics.m_280218_(BACKGROUND_TEXTURE, left + 10, top + 15 + 54 - energy, this.f_97726_, 70 - energy, 12, energy);
        int progress = Math.min(23, ((MechanicalHammerMenu)this.f_97732_).machine.getGuiProgress());
        graphics.m_280218_(BACKGROUND_TEXTURE, left + 80, top + 34, this.f_97726_, 0, progress, 16);
    }

    public void m_88315_(GuiGraphics graphics, int mx, int my, float pPartialTick) {
        this.m_280273_(graphics);
        super.m_88315_(graphics, mx, my, pPartialTick);
        this.m_280072_(graphics, mx, my);
        int rx = mx - this.f_97735_;
        int ry = my - this.f_97736_;
        if (9 <= rx && rx < 23 && 14 <= ry && ry < 70) {
            MutableComponent energyTooltip = Component.m_237115_("gui.exdeorum.energy_label")
                .m_7220_(
                    Component.m_237110_(
                        "item.exdeorum.watering_can_fluid_display",
                        new Object[]{((MechanicalHammerMenu)this.f_97732_).prevEnergy, EConfig.SERVER.mechanicalSieveEnergyStorage.get()}
                    )
                )
                .m_130946_(" FE");
            graphics.m_280557_(Minecraft.m_91087_().f_91062_, energyTooltip, mx, my);
        }
    }
}
