package thedarkcolour.exdeorum.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public interface RenderFace {
    void renderFlatSpriteLerp(MultiBufferSource var1, PoseStack var2, float var3, int var4, int var5, int var6, int var7, float var8, float var9, float var10);

    boolean isMissingTexture();

    void renderCuboid(MultiBufferSource var1, PoseStack var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9);

    public record Composite(RenderFace.CompositeLayer[] layers, boolean isMissingTexture) implements RenderFace {
        public Composite(RenderFace.CompositeLayer[] layers) {
            this(layers, areAnyMissing(layers));
        }

        @Override
        public void renderFlatSpriteLerp(
            MultiBufferSource buffers, PoseStack stack, float percentage, int r, int g, int b, int light, float edge, float yStart, float yEnd
        ) {
            for (RenderFace.CompositeLayer layer : this.layers) {
                RenderUtil.renderFlatSpriteLerp(buffers.m_6299_(layer.renderType), stack, percentage, r, g, b, layer.sprite, light, edge, yStart, yEnd);
            }
        }

        @Override
        public void renderCuboid(MultiBufferSource buffers, PoseStack stack, float minY, float maxY, int r, int g, int b, int light, float edge) {
            for (RenderFace.CompositeLayer layer : this.layers) {
                RenderUtil.renderCuboid(buffers.m_6299_(layer.renderType), stack, minY, maxY, r, g, b, layer.sprite, light, edge);
            }
        }

        private static boolean areAnyMissing(RenderFace.CompositeLayer[] layers) {
            for (RenderFace.CompositeLayer layer : layers) {
                if (RenderUtil.isMissingTexture(layer.sprite)) {
                    return true;
                }
            }

            return false;
        }
    }

    public record CompositeLayer(RenderType renderType, TextureAtlasSprite sprite) {
    }

    public record Single(RenderType renderType, TextureAtlasSprite sprite, boolean isMissingTexture) implements RenderFace {
        public Single(RenderType renderType, TextureAtlasSprite sprite) {
            this(renderType, sprite, RenderUtil.isMissingTexture(sprite));
        }

        @Override
        public void renderFlatSpriteLerp(
            MultiBufferSource buffers, PoseStack stack, float percentage, int r, int g, int b, int light, float edge, float yStart, float yEnd
        ) {
            RenderUtil.renderFlatSpriteLerp(buffers.m_6299_(this.renderType), stack, percentage, r, g, b, this.sprite, light, edge, yStart, yEnd);
        }

        @Override
        public void renderCuboid(MultiBufferSource buffers, PoseStack stack, float minY, float maxY, int r, int g, int b, int light, float edge) {
            RenderUtil.renderCuboid(buffers.m_6299_(this.renderType), stack, minY, maxY, r, g, b, this.sprite, light, edge);
        }
    }
}
