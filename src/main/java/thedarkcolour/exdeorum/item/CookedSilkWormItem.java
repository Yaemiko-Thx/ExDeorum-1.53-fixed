package thedarkcolour.exdeorum.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import thedarkcolour.exdeorum.registry.ESounds;

public class CookedSilkWormItem extends Item {
    public CookedSilkWormItem(Properties properties) {
        super(properties);
    }

    public SoundEvent m_6061_() {
        return (SoundEvent)ESounds.SILK_WORM_EAT.get();
    }
}
