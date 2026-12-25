package thedarkcolour.exdeorum.compat.jade;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.fluid.JadeFluidObject;
import snownee.jade.api.ui.IElementHelper;
import thedarkcolour.exdeorum.blockentity.BarrelBlockEntity;

enum BarrelComponentProvider implements IBlockComponentProvider {
    INSTANCE;

    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig iPluginConfig) {
        if (accessor.getBlockEntity() instanceof BarrelBlockEntity barrel) {
            short volume = barrel.compost;
            if (volume == 1000 || barrel.isBrewing()) {
                int progress = (int)(barrel.progress * 100.0F);
                tooltip.add(Component.m_237113_("Progress: ").m_130946_(progress + "%"));
            } else if (volume > 0) {
                int volumePercent = (int)(volume / 10.0F);
                tooltip.add(Component.m_237113_("Volume: ").m_130946_(volumePercent + "%"));
            } else if (barrel.isBurning()) {
                int progress = 300 - (int)(barrel.progress * 300.0F);
                tooltip.add(Component.m_237113_("Burning! ").m_130946_(progress / 20 + "s"));
            }

            if (accessor.getPlayer().m_6144_()) {
                FluidStack fluid = barrel.getTank().getFluid();
                tooltip.add(IElementHelper.get().fluid(JadeFluidObject.of(fluid.getFluid(), fluid.getAmount())));
            }
        }
    }

    public ResourceLocation getUid() {
        return ExDeorumJadePlugin.BARREL;
    }
}
