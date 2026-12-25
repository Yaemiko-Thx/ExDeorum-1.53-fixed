package thedarkcolour.exdeorum.client.ter;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;
import thedarkcolour.exdeorum.blockentity.AbstractCrucibleBlockEntity;
import thedarkcolour.exdeorum.client.RenderFace;
import thedarkcolour.exdeorum.client.RenderUtil;

public class CrucibleRenderer implements BlockEntityRenderer<AbstractCrucibleBlockEntity> {
    public void render(AbstractCrucibleBlockEntity crucible, float partialTicks, PoseStack stack, MultiBufferSource buffers, int light, int overlay) {
        crucible.getCapability(ForgeCapabilities.FLUID_HANDLER).ifPresent(tank -> {
            Level level = crucible.m_58904_();
            if (level != null) {
                FluidStack fluidStack = tank.getFluidInTank(0);
                float solids = crucible.getSolids() / 1000.0F;
                float liquid = (float)fluidStack.getAmount() / tank.getTankCapacity(0);
                if (solids != 0.0F || liquid != 0.0F) {
                    BlockPos pos = crucible.m_58899_();
                    if (liquid != 0.0F) {
                        Fluid fluid = fluidStack.getFluid();
                        int color = RenderUtil.getFluidColor(fluid, level, pos);
                        float y = Mth.m_14179_(liquid, 0.25F, 0.875F);
                        int r = color >> 16 & 0xFF;
                        int g = color >> 8 & 0xFF;
                        int b = color & 0xFF;
                        if (crucible.transparent) {
                            RenderUtil.renderFluidCuboid(buffers, stack, level, pos, 0.25F, y, 2.0F, light, r, g, b, fluid);
                        } else {
                            RenderUtil.renderFlatFluidSprite(buffers, stack, level, pos, y, 2.0F, light, r, g, b, fluid);
                        }
                    }

                    if (solids != 0.0F) {
                        Block lastMelted = crucible.getLastMelted();
                        if (lastMelted == null) {
                            lastMelted = crucible.getDefaultMeltBlock();
                        }

                        RenderFace face = RenderUtil.getTopFaceOrDefault(lastMelted, crucible.getDefaultMeltBlock());
                        int color = Minecraft.m_91087_().m_91298_().m_92577_(lastMelted.m_49966_(), level, pos, 0);
                        if (color == -1) {
                            color = 16777215;
                        }

                        face.renderFlatSpriteLerp(buffers, stack, solids, color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, light, 2.0F, 4.0F, 14.0F);
                    }
                }
            }
        });
    }
}
