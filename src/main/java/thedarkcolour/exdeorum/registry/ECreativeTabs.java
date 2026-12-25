package thedarkcolour.exdeorum.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab.Builder;
import net.minecraft.world.item.CreativeModeTab.Row;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ECreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.f_279569_, "exdeorum");
    public static final RegistryObject<CreativeModeTab> MAIN = CREATIVE_TABS.register("main", () -> {
        Builder builder = new Builder(Row.TOP, 0);
        mainTab(builder);
        return builder.m_257652_();
    });

    private static void mainTab(Builder builder) {
        builder.m_257737_(() -> new ItemStack((ItemLike)EItems.CROOK.get()));
        builder.m_257941_(Component.m_237115_("itemGroup.exdeorum.main"));
        builder.withTabsBefore(new ResourceKey[]{CreativeModeTabs.f_256731_});
        builder.m_257501_((enabledFeatures, output) -> EItems.addItemsToMainTab(output));
    }
}
