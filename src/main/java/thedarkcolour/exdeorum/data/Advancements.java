package thedarkcolour.exdeorum.data;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.Advancement.Builder;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.ImpossibleTrigger.TriggerInstance;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeAdvancementProvider;
import net.minecraftforge.common.data.ForgeAdvancementProvider.AdvancementGenerator;
import thedarkcolour.exdeorum.material.DefaultMaterials;
import thedarkcolour.exdeorum.registry.EItems;
import thedarkcolour.exdeorum.tag.EItemTags;

class Advancements extends ForgeAdvancementProvider {
    public Advancements(PackOutput output, CompletableFuture<Provider> registries, ExistingFileHelper existingFileHelper) {
        super(output, registries, existingFileHelper, List.of(new Advancements.CoreAchievements()));
    }

    private static ResourceLocation modLoc(String path) {
        return new ResourceLocation("exdeorum", path);
    }

    public static class CoreAchievements implements AdvancementGenerator {
        public void generate(Provider registries, Consumer<Advancement> saver, ExistingFileHelper helper) {
            Advancement root = Builder.m_138353_()
                .m_138371_(
                    Blocks.f_50746_,
                    Component.m_237115_("advancements.exdeorum.core.root.title"),
                    Component.m_237115_("advancements.exdeorum.core.root.description"),
                    Advancements.modLoc("textures/gui/advancements/backgrounds/void.png"),
                    FrameType.TASK,
                    true,
                    true,
                    false
                )
                .m_138386_("in_void_world", new TriggerInstance())
                .save(saver, Advancements.modLoc("core/root"), helper);
            Advancement crook = Builder.m_138353_()
                .m_138398_(root)
                .m_138371_(
                    (ItemLike)EItems.CROOK.get(),
                    Component.m_237115_("advancements.exdeorum.core.crook.title"),
                    Component.m_237115_("advancements.exdeorum.core.crook.description"),
                    null,
                    FrameType.TASK,
                    true,
                    true,
                    true
                )
                .m_138386_(
                    "craft_crook",
                    net.minecraft.advancements.critereon.InventoryChangeTrigger.TriggerInstance.m_43197_(
                        new ItemPredicate[]{net.minecraft.advancements.critereon.ItemPredicate.Builder.m_45068_().m_204145_(EItemTags.CROOKS).m_45077_()}
                    )
                )
                .save(saver, Advancements.modLoc("core/crook"), helper);
            Advancement barrel = Builder.m_138353_()
                .m_138398_(root)
                .m_138371_(
                    DefaultMaterials.OAK_BARREL.getItem(),
                    Component.m_237115_("advancements.exdeorum.core.barrel.title"),
                    Component.m_237115_("advancements.exdeorum.core.barrel.description"),
                    null,
                    FrameType.TASK,
                    true,
                    true,
                    true
                )
                .m_138386_(
                    "has_barrel",
                    net.minecraft.advancements.critereon.InventoryChangeTrigger.TriggerInstance.m_43197_(
                        new ItemPredicate[]{net.minecraft.advancements.critereon.ItemPredicate.Builder.m_45068_().m_204145_(EItemTags.BARRELS).m_45077_()}
                    )
                )
                .save(saver, Advancements.modLoc("core/barrel"), helper);
            Advancement silkWorm = Builder.m_138353_()
                .m_138398_(crook)
                .m_138371_(
                    (ItemLike)EItems.SILK_WORM.get(),
                    Component.m_237115_("advancements.exdeorum.core.silk_worm.title"),
                    Component.m_237115_("advancements.exdeorum.core.silk_worm.description"),
                    null,
                    FrameType.TASK,
                    true,
                    true,
                    false
                )
                .m_138386_(
                    "has_silk_worm",
                    net.minecraft.advancements.critereon.InventoryChangeTrigger.TriggerInstance.m_43197_(
                        new ItemPredicate[]{
                            net.minecraft.advancements.critereon.ItemPredicate.Builder.m_45068_()
                                .m_151445_(new ItemLike[]{(ItemLike)EItems.SILK_WORM.get()})
                                .m_45077_()
                        }
                    )
                )
                .save(saver, Advancements.modLoc("core/silk_worm"), helper);
            Advancement stringMesh = Builder.m_138353_()
                .m_138398_(silkWorm)
                .m_138371_(
                    (ItemLike)EItems.STRING_MESH.get(),
                    Component.m_237115_("advancements.exdeorum.core.string_mesh.title"),
                    Component.m_237115_("advancements.exdeorum.core.string_mesh.description"),
                    null,
                    FrameType.TASK,
                    true,
                    true,
                    false
                )
                .m_138386_(
                    "has_string_mesh",
                    net.minecraft.advancements.critereon.InventoryChangeTrigger.TriggerInstance.m_43197_(
                        new ItemPredicate[]{
                            net.minecraft.advancements.critereon.ItemPredicate.Builder.m_45068_()
                                .m_151445_(new ItemLike[]{(ItemLike)EItems.STRING_MESH.get()})
                                .m_45077_()
                        }
                    )
                )
                .save(saver, Advancements.modLoc("core/string_mesh"), helper);
        }
    }
}
