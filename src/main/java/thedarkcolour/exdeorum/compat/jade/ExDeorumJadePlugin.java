package thedarkcolour.exdeorum.compat.jade;

import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;
import thedarkcolour.exdeorum.block.AbstractCrucibleBlock;
import thedarkcolour.exdeorum.block.BarrelBlock;
import thedarkcolour.exdeorum.block.InfestedLeavesBlock;
import thedarkcolour.exdeorum.block.SieveBlock;

@WailaPlugin
public class ExDeorumJadePlugin implements IWailaPlugin {
    static final ResourceLocation INFESTED_LEAVES = new ResourceLocation("exdeorum", "infested_leaves");
    static final ResourceLocation BARREL = new ResourceLocation("exdeorum", "barrel");
    static final ResourceLocation SIEVE = new ResourceLocation("exdeorum", "sieve");
    static final ResourceLocation CRUCIBLE = new ResourceLocation("exdeorum", "crucible");

    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(InfestedLeavesComponentProvider.INSTANCE, InfestedLeavesBlock.class);
        registration.registerBlockComponent(BarrelComponentProvider.INSTANCE, BarrelBlock.class);
        registration.registerBlockComponent(SieveComponentProvider.INSTANCE, SieveBlock.class);
        registration.registerBlockComponent(CrucibleComponentProvider.INSTANCE, AbstractCrucibleBlock.class);
    }
}
