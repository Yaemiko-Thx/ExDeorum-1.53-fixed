package thedarkcolour.exdeorum.asm;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.world.level.levelgen.structure.Structure.GenerationContext;
import net.minecraftforge.fml.ModList;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.registry.EWorldPresets;
import thedarkcolour.exdeorum.voidworld.VoidChunkGenerator;

public final class ASMHooks {
    public static BlockPos adjustPos(BlockPos pos, GenerationContext context) {
        return context.f_226622_().getClass() == VoidChunkGenerator.class ? new BlockPos(pos.m_123341_(), 64, pos.m_123343_()) : pos;
    }

    public static BlockPos prePlaceEndPodium(BlockPos pos) {
        return pos.m_123342_() < 4 ? pos.m_6630_(32) : pos.m_7949_();
    }

    public static ResourceKey<WorldPreset> overrideDefaultWorldPreset() {
        if (ModList.get().isLoaded("skyblockbuilder")) {
            return ResourceKey.m_135785_(Registries.f_256729_, new ResourceLocation("skyblockbuilder", "skyblock"));
        } else {
            return EConfig.COMMON.setVoidWorldAsDefault.get() ? EWorldPresets.VOID_WORLD : WorldPresets.f_226437_;
        }
    }
}
