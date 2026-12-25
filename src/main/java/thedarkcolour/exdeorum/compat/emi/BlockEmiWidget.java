package thedarkcolour.exdeorum.compat.emi;

import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.Bounds;
import dev.emi.emi.api.widget.SlotWidget;
import dev.emi.emi.api.widget.Widget;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import thedarkcolour.exdeorum.compat.ClientXeiUtil;
import thedarkcolour.exdeorum.compat.XeiUtil;

public class BlockEmiWidget extends Widget {
    private final List<BlockState> states;
    private final List<Component> extraDetails;
    private final int x;
    private final int y;
    private final float scale;
    private final Bounds bounds;

    public BlockEmiWidget(List<BlockState> states, List<Component> extraDetails, int x, int y, float scale) {
        this.states = states;
        this.extraDetails = extraDetails;
        this.x = x;
        this.y = y;
        this.scale = scale;
        int size = (int)(1.5F * scale);
        this.bounds = new Bounds(x - size / 2, y - size / 4, size, size);
    }

    public Bounds getBounds() {
        return this.bounds;
    }

    public void m_88315_(GuiGraphics draw, int mouseX, int mouseY, float delta) {
        draw.m_280168_().m_85836_();
        int index = (int)(System.currentTimeMillis() / 1000L % this.states.size());
        BlockState current = this.states.get(index);
        ClientXeiUtil.renderBlock(draw, current, this.x, this.y, 0.0F, this.scale);
        draw.m_280168_().m_85849_();
    }

    public List<ClientTooltipComponent> getTooltip(int mouseX, int mouseY) {
        int index = (int)(System.currentTimeMillis() / 1000L % this.states.size());
        BlockState current = this.states.get(index);
        List<Component> tooltip = XeiUtil.getBlockTooltip(this.extraDetails, current.m_60734_());
        return tooltip.stream().map(component -> ClientTooltipComponent.m_169948_(component.m_7532_())).toList();
    }

    public boolean mouseClicked(int mouseX, int mouseY, int button) {
        return slotCall(this.states, widget -> widget.mouseClicked(1, 1, button));
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return slotCall(this.states, widget -> widget.keyPressed(keyCode, scanCode, modifiers));
    }

    private static boolean slotCall(List<BlockState> states, Predicate<SlotWidget> call) {
        int index = (int)(System.currentTimeMillis() / 1000L % states.size());
        BlockState current = states.get(index);
        EmiStack stack = EmiStack.of(current.m_60734_());
        if (stack.isEmpty() && !current.m_60819_().m_76178_()) {
            stack = EmiUtil.fluid(current.m_60819_().m_76152_(), 1000);
        }

        if (stack.isEmpty()) {
            return false;
        } else {
            SlotWidget internal = new SlotWidget(stack, 0, 0);
            return call.test(internal);
        }
    }
}
