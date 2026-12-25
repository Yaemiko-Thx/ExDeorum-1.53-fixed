package thedarkcolour.exdeorum.compat.jade;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import thedarkcolour.exdeorum.blockentity.InfestedLeavesBlockEntity;

enum InfestedLeavesComponentProvider implements IBlockComponentProvider {
    INSTANCE;

    public void appendTooltip(ITooltip tooltip, BlockAccessor blockAccessor, IPluginConfig config) {
        if (blockAccessor.getBlockEntity() instanceof InfestedLeavesBlockEntity leaves) {
            int progress = (int)(leaves.getProgress() * 100.0F);
            if (progress == 100) {
                tooltip.add(Component.m_237115_("block.exdeorum.infested_leaves.fully_infested"));
            } else {
                tooltip.add(Component.m_237113_("Progress: ").m_7220_(Component.m_237113_(progress + "%")));
            }
        }
    }

    public ResourceLocation getUid() {
        return ExDeorumJadePlugin.INFESTED_LEAVES;
    }
}
