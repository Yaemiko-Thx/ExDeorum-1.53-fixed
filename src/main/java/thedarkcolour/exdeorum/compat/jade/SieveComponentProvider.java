package thedarkcolour.exdeorum.compat.jade;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElement;
import snownee.jade.api.ui.IElementHelper;
import thedarkcolour.exdeorum.blockentity.logic.SieveLogic;

enum SieveComponentProvider implements IBlockComponentProvider {
    INSTANCE;

    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        if (accessor.getBlockEntity() instanceof SieveLogic.Owner sieve) {
            SieveLogic logic = sieve.getLogic();
            if (!logic.getContents().m_41619_()) {
                tooltip.add(Component.m_237113_("Progress: ").m_130946_(Math.round(1000.0F * logic.getProgress()) / 10 + "%"));
            }

            if (accessor.getPlayer().m_6144_()) {
                ItemStack mesh = logic.getMesh();
                IElement element = IElementHelper.get().item(mesh);
                tooltip.add(element);
                tooltip.append(IElementHelper.get().text(Component.m_237115_(mesh.m_41778_())).translate(new Vec2(2.0F, 6.0F)));
                if (mesh.m_41793_()) {
                    ObjectArrayList<Component> list = new ObjectArrayList();
                    ItemStack.m_41709_(list, mesh.m_41785_());
                    ObjectListIterator var9 = list.iterator();

                    while (var9.hasNext()) {
                        Component component = (Component)var9.next();
                        tooltip.add(component);
                    }
                }
            }
        }
    }

    public ResourceLocation getUid() {
        return ExDeorumJadePlugin.SIEVE;
    }
}
