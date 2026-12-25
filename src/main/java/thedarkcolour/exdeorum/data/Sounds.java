package thedarkcolour.exdeorum.data;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.SoundDefinition;
import net.minecraftforge.common.data.SoundDefinitionsProvider;
import thedarkcolour.exdeorum.registry.ESounds;

class Sounds extends SoundDefinitionsProvider {
    protected Sounds(PackOutput output, ExistingFileHelper helper) {
        super(output, "exdeorum", helper);
    }

    public void registerSounds() {
        this.add(ESounds.BARREL_ADD_COMPOST.getId(), withVariations("subtitles.exdeorum.barrel.add_compost", "block/composter/fill", 4));
        this.add(ESounds.BARREL_COMPOST.getId(), withVariations("subtitles.exdeorum.barrel.compost_finish", "block/composter/ready", 4));
        this.add(ESounds.BARREL_MIXING.getId(), withVariations("subtitles.exdeorum.barrel.mixing_finish", "exdeorum:block/barrel/mix", 3));
        this.add(ESounds.BARREL_FLUID_TRANSFORM.getId(), withVariations("subtitles.exdeorum.barrel.fluid_transform", "block/brewing_stand/brew", 2));
        this.add(ESounds.SILK_WORM_DROP.getId(), withVariations("subtitles.exdeorum.silk_worm.drop", "block/honeyblock/break", 5));
        this.add(ESounds.SILK_WORM_INFEST.getId(), withVariations("subtitles.exdeorum.silk_worm.infest", "block/honeyblock/break", 5));
        this.add(ESounds.SILK_WORM_EAT.getId(), withVariations("subtitles.exdeorum.silk_worm.eat", "block/roots/break", 6));
        this.add(ESounds.GRASS_SEEDS_PLACE.getId(), withVariations("subtitles.exdeorum.grass_seeds.place", "block/rooted_dirt/break", 4));
        this.add(ESounds.SCULK_CORE_ACTIVATE.getId(), withVariations("subtitles.exdeorum.sculk_core.activate", "block/sculk_shrieker/shriek", 5));
        this.add(ESounds.WATERING_CAN_USE.getId(), withVariations("subtitles.exdeorum.watering_can.use", "ambient/weather/rain", 8));
        this.add(ESounds.WATERING_CAN_STOP.getId(), withVariations("subtitles.exdeorum.watering_can.stop", "item/bucket/fill", 3));
    }

    private static SoundDefinition withVariations(String subtitleKey, String baseSoundPath, int variations) {
        SoundDefinition definition = definition().subtitle(subtitleKey);

        for (int i = 1; i <= variations; i++) {
            definition.with(sound(baseSoundPath + i));
        }

        return definition;
    }
}
