package thedarkcolour.exdeorum.client.ter;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import thedarkcolour.exdeorum.blockentity.EBlockEntity;
import thedarkcolour.exdeorum.blockentity.logic.SieveLogic;
import thedarkcolour.exdeorum.client.RenderFace;
import thedarkcolour.exdeorum.client.RenderUtil;

public class SieveRenderer<T extends EBlockEntity & SieveLogic.Owner> implements BlockEntityRenderer<T> {
    public static final Map<Item, TextureAtlasSprite> MESH_TEXTURES = new HashMap<>();
    private final float meshHeight;
    private final float contentsMinY;
    private final float contentsMaxY;

    public SieveRenderer(float meshHeight, float contentsMaxY) {
        this.meshHeight = meshHeight;
        this.contentsMinY = meshHeight * 16.0F + 1.0F;
        this.contentsMaxY = contentsMaxY;
    }

    public void render(T sieve, float partialTicks, PoseStack stack, MultiBufferSource buffers, int light, int overlay) {
        SieveLogic logic = sieve.getLogic();
        ItemStack contents = logic.getContents();
        if (!contents.m_41619_() && contents.m_41720_() instanceof BlockItem blockItem) {
            Block block = blockItem.m_40614_();
            float percentage = logic.getProgress();
            RenderFace face = RenderUtil.getTopFace(block);
            if (this.shouldContentsRender3d(sieve)) {
                face.renderCuboid(
                    buffers,
                    stack,
                    this.contentsMinY / 16.0F,
                    Mth.m_14179_(percentage, this.contentsMaxY, this.contentsMinY) / 16.0F,
                    255,
                    255,
                    255,
                    light,
                    1.0F
                );
            } else {
                face.renderFlatSpriteLerp(buffers, stack, percentage, 255, 255, 255, light, 1.0F, this.contentsMaxY, this.contentsMinY);
            }
        }

        ItemStack mesh = logic.getMesh();
        if (!mesh.m_41619_()) {
            VertexConsumer builder = buffers.m_6299_(RenderType.m_110457_());
            Item meshItem = mesh.m_41720_();
            TextureAtlasSprite meshSprite;
            if (MESH_TEXTURES.containsKey(meshItem)) {
                meshSprite = MESH_TEXTURES.get(meshItem);
            } else {
                ResourceLocation registryName = BuiltInRegistries.f_257033_.m_7981_(meshItem);
                ResourceLocation textureLoc = registryName.m_246208_("item/mesh/");
                meshSprite = RenderUtil.blockAtlas.m_118316_(textureLoc);
                MESH_TEXTURES.put(meshItem, meshSprite);
            }

            RenderUtil.renderFlatSprite(builder, stack, this.meshHeight, 255, 255, 255, meshSprite, light, 1.0F);
            if (mesh.m_41790_()) {
                RenderUtil.renderFlatSprite(buffers.m_6299_(RenderType.m_110490_()), stack, this.meshHeight, 255, 255, 255, meshSprite, light, 1.0F);
            }
        }
    }

    protected boolean shouldContentsRender3d(T sieve) {
        return false;
    }
}
