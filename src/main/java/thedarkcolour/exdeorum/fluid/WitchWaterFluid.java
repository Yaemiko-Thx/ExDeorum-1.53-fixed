package thedarkcolour.exdeorum.fluid;

import java.util.function.Consumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid.Properties;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import thedarkcolour.exdeorum.registry.EBlocks;
import thedarkcolour.exdeorum.registry.EFluids;
import thedarkcolour.exdeorum.registry.EItems;

public class WitchWaterFluid extends FluidType {
    private static final ResourceLocation STILL_TEXTURE = new ResourceLocation("exdeorum", "block/witch_water_still");
    private static final ResourceLocation FLOWING_TEXTURE = new ResourceLocation("exdeorum", "block/witch_water_flowing");
    private static final ResourceLocation OVERLAY_TEXTURE = new ResourceLocation("block/water_overlay");

    public static Properties properties() {
        return new Properties(EFluids.WITCH_WATER_TYPE, EFluids.WITCH_WATER, EFluids.WITCH_WATER_FLOWING)
            .block(EBlocks.WITCH_WATER)
            .bucket(EItems.WITCH_WATER_BUCKET);
    }

    public WitchWaterFluid() {
        super(
            net.minecraftforge.fluids.FluidType.Properties.create()
                .fallDistanceModifier(0.0F)
                .canExtinguish(true)
                .supportsBoating(true)
                .sound(SoundActions.BUCKET_FILL, SoundEvents.f_11781_)
                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.f_11778_)
                .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.f_11937_)
        );
    }

    public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
        consumer.accept(
            new IClientFluidTypeExtensions() {
                private static final Vector3f FOG_COLOR = new Vector3f(0.1254902F, 0.047058824F, 0.2509804F);

                public ResourceLocation getStillTexture() {
                    return WitchWaterFluid.STILL_TEXTURE;
                }

                public ResourceLocation getFlowingTexture() {
                    return WitchWaterFluid.FLOWING_TEXTURE;
                }

                public ResourceLocation getOverlayTexture() {
                    return WitchWaterFluid.OVERLAY_TEXTURE;
                }

                @NotNull
                public Vector3f modifyFogColor(
                    Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector3f fluidFogColor
                ) {
                    return FOG_COLOR;
                }

                public int getTintColor() {
                    return -1;
                }
            }
        );
    }
}
