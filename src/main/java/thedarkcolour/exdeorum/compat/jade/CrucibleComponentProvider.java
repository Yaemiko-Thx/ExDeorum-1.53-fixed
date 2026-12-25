package thedarkcolour.exdeorum.compat.jade;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import thedarkcolour.exdeorum.blockentity.AbstractCrucibleBlockEntity;

enum CrucibleComponentProvider implements IBlockComponentProvider {
    INSTANCE;

    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        if (accessor.getBlockEntity() instanceof AbstractCrucibleBlockEntity crucible) {
            tooltip.add(Component.m_237113_("Rate: " + crucible.getMeltingRate() + "x"));
        }
    }

    public ResourceLocation getUid() {
        return ExDeorumJadePlugin.CRUCIBLE;
    }
}
