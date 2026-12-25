package thedarkcolour.exdeorum.client.ter;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;
import thedarkcolour.exdeorum.ExDeorum;
import thedarkcolour.exdeorum.blockentity.BarrelBlockEntity;
import thedarkcolour.exdeorum.client.RenderUtil;
import thedarkcolour.exdeorum.config.EConfig;

public class BarrelRenderer implements BlockEntityRenderer<BarrelBlockEntity> {
    public static final ResourceLocation COMPOST_DIRT_TEXTURE = new ResourceLocation("exdeorum", "block/compost_dirt");
    private final BlockRenderDispatcher blockRenderer;
    private final ItemRenderer itemRenderer;

    public BarrelRenderer(Context ctx) {
        this.blockRenderer = ctx.m_173584_();
        this.itemRenderer = ctx.m_234447_();
    }

    public void render(BarrelBlockEntity barrel, float partialTicks, PoseStack stack, MultiBufferSource buffers, int light, int overlay) {
        ItemStack item = barrel.getItem();
        if (item.m_41720_() instanceof BlockItem blockItem) {
            Block block = blockItem.m_40614_();
            BlockState state = block.m_49966_();
            stack.m_85836_();
            stack.m_252880_(0.125F, 0.125F, 0.125F);
            stack.m_85841_(0.75F, 0.75F, 0.75F);
            this.blockRenderer.renderSingleBlock(state, stack, buffers, light, overlay, ModelData.EMPTY, null);
            stack.m_85849_();
        } else {
            stack.m_85836_();
            stack.m_85837_(0.5, 0.09375 + barrel.getTank().getFluidAmount() / 1000.0F * 13.0F / 16.0F, 0.5);
            stack.m_252781_(Axis.f_252529_.m_252961_((float) (Math.PI / 2)));
            this.itemRenderer.m_269128_(item, ItemDisplayContext.FIXED, light, OverlayTexture.f_118083_, stack, buffers, null, 0);
            stack.m_85849_();
        }

        barrel.getCapability(ForgeCapabilities.FLUID_HANDLER).ifPresent(tank -> {
            FluidStack fluidStack = tank.getFluidInTank(0);
            if (!fluidStack.isEmpty()) {
                Fluid fluid = fluidStack.getFluid();
                Level level = barrel.m_58904_();
                BlockPos pos = barrel.m_58899_();
                float percentage = fluidStack.getAmount() / 1000.0F;
                float y = Mth.m_14179_(percentage, 0.0625F, 0.875F);
                int inputFluidColor = RenderUtil.getFluidColor(fluid, level, pos);
                int rx = inputFluidColor >> 16 & 0xFF;
                int gx = inputFluidColor >> 8 & 0xFF;
                int bx = inputFluidColor & 0xFF;
                if (barrel.isBrewing()) {
                    float progress = barrel.progress;
                    rx = (int)Mth.m_14179_(progress, rx, barrel.r);
                    gx = (int)Mth.m_14179_(progress, gx, barrel.g);
                    bx = (int)Mth.m_14179_(progress, bx, barrel.b);
                }

                if (barrel.transparent) {
                    RenderUtil.renderFluidCuboid(buffers, stack, level, pos, 0.0625F, y, 2.0F, light, rx, gx, bx, fluid);
                } else {
                    RenderUtil.renderFlatFluidSprite(buffers, stack, level, pos, y, 2.0F, light, rx, gx, bx, fluid);
                }
            }
        });
        if (barrel.compost > 0) {
            TextureAtlasSprite sprite = (TextureAtlasSprite)Minecraft.m_91087_().m_91258_(InventoryMenu.f_39692_).apply(COMPOST_DIRT_TEXTURE);
            VertexConsumer builder = buffers.m_6299_(RenderType.m_110451_());
            float compostProgress = barrel.progress;
            int r;
            int g;
            int b;
            if (ExDeorum.IS_JUNE && (Boolean)EConfig.CLIENT.rainbowCompostDuringJune.get() && barrel.m_58904_() != null) {
                Color rainbow = RenderUtil.getRainbowColor(barrel.m_58904_().m_46467_(), partialTicks);
                r = rainbow.getRed();
                g = rainbow.getGreen();
                b = rainbow.getBlue();
            } else {
                r = barrel.r;
                g = barrel.g;
                b = barrel.b;
            }

            r = (int)Mth.m_14179_(compostProgress, r, 238.0F);
            g = (int)Mth.m_14179_(compostProgress, g, 169.0F);
            b = (int)Mth.m_14179_(compostProgress, b, 109.0F);
            RenderUtil.renderFlatSpriteLerp(builder, stack, barrel.compost / 1000.0F, r, g, b, sprite, light, 2.0F, 1.0F, 14.0F);
        }
    }
}
