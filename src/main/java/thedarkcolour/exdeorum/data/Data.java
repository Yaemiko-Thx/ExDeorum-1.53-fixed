package thedarkcolour.exdeorum.data;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.data.loading.DatagenModLoader;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import thedarkcolour.exdeorum.data.recipe.Recipes;
import thedarkcolour.modkit.data.DataHelper;

@EventBusSubscriber(
    bus = Bus.MOD
)
public class Data {
    @SubscribeEvent
    public static void generateData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        CompletableFuture<Provider> lookup = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();
        DataHelper dataHelper = new DataHelper("exdeorum", event);
        dataHelper.createEnglish(true, English::addTranslations);
        dataHelper.createBlockModels(BlockModels::addBlockModels);
        dataHelper.createItemModels(true, true, false, ItemModels::addItemModels);
        dataHelper.createRecipes(Recipes::addRecipes);
        dataHelper.createTags(Registries.f_256747_, ModTags::createBlockTags);
        dataHelper.createTags(Registries.f_256913_, ModTags::createItemTags);
        dataHelper.createTags(Registries.f_256808_, ModTags::createFluidTags);
        dataHelper.createTags(Registries.f_256998_, ModTags::createStructureSetTags);
        dataHelper.createTags(Registries.f_256729_, ModTags::createWorldPresetTags);
        gen.addProvider(true, new LootTables(output));
        gen.addProvider(true, new Advancements(output, lookup, helper));
        gen.addProvider(true, new Sounds(output, helper));
    }

    static {
        if (DatagenModLoader.isRunningDataGen()) {
            ModCompatData.registerModData();
        }
    }
}
