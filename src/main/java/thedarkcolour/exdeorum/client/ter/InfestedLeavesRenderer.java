package thedarkcolour.exdeorum.client.ter;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import thedarkcolour.exdeorum.blockentity.InfestedLeavesBlockEntity;
import thedarkcolour.exdeorum.client.RenderUtil;
import thedarkcolour.exdeorum.config.EConfig;

public class InfestedLeavesRenderer implements BlockEntityRenderer<InfestedLeavesBlockEntity> {
    public void render(InfestedLeavesBlockEntity te, float partialTicks, PoseStack stack, MultiBufferSource buffer, int light, int unused) {
        if (!(Boolean)EConfig.CLIENT.useFastInfestedLeaves.get() && !RenderUtil.IRIS_ACCESS.areShadersEnabled()) {
            Minecraft mc = Minecraft.m_91087_();
            BlockState state = te.getMimic();
            if (state == null) {
                state = Blocks.f_50050_.m_49966_();
            }

            Level level = te.m_58904_();
            if (level != null) {
                int progress = Math.min((int)(te.getProgress() * 16000.0F), 16000);
                BakedModel model = mc.m_91289_().m_110910_(state);
                BlockPos pos = te.m_58899_();
                mc.m_91289_()
                    .m_110937_()
                    .tesselateBlock(
                        level,
                        model,
                        state,
                        pos,
                        stack,
                        buffer.m_6299_(RenderUtil.TINTED_CUTOUT_MIPPED),
                        false,
                        level.f_46441_,
                        state.m_60726_(pos),
                        progress,
                        ModelData.EMPTY,
                        null
                    );
            }
        }
    }
}
