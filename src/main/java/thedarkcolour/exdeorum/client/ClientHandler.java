package thedarkcolour.exdeorum.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState.WorldTypeEntry;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Unit;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.client.event.RegisterShadersEvent;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent.Clone;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent.LoggingOut;
import net.minecraftforge.client.event.EntityRenderersEvent.RegisterRenderers;
import net.minecraftforge.client.event.ModelEvent.RegisterAdditional;
import net.minecraftforge.client.event.ScreenEvent.Opening;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TagsUpdatedEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.event.config.ModConfigEvent.Reloading;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import thedarkcolour.exdeorum.ExDeorum;
import thedarkcolour.exdeorum.asm.ASMHooks;
import thedarkcolour.exdeorum.client.screen.MechanicalHammerScreen;
import thedarkcolour.exdeorum.client.screen.MechanicalSieveScreen;
import thedarkcolour.exdeorum.client.ter.BarrelRenderer;
import thedarkcolour.exdeorum.client.ter.CompressedSieveRenderer;
import thedarkcolour.exdeorum.client.ter.CrucibleRenderer;
import thedarkcolour.exdeorum.client.ter.InfestedLeavesRenderer;
import thedarkcolour.exdeorum.client.ter.SieveRenderer;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.network.ClientMessageHandler;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.registry.EBlockEntities;
import thedarkcolour.exdeorum.registry.EFluids;
import thedarkcolour.exdeorum.registry.EMenus;

public class ClientHandler {
    public static final ResourceLocation OAK_BARREL_COMPOSTING = new ResourceLocation("exdeorum", "item/oak_barrel_composting");
    public static boolean needsRecipeCacheRefresh;
    public static Holder<WorldPreset> originalDefaultWorldPreset;

    public static void register() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        IEventBus fmlBus = MinecraftForge.EVENT_BUS;
        modBus.addListener(ClientHandler::clientSetup);
        modBus.addListener(ClientHandler::registerRenderers);
        modBus.addListener(ClientHandler::registerShaders);
        modBus.addListener(ClientHandler::addClientReloadListeners);
        modBus.addListener(ClientHandler::onConfigChanged);
        fmlBus.addListener(ClientHandler::onPlayerRespawn);
        fmlBus.addListener(ClientHandler::onPlayerLogout);
        fmlBus.addListener(ClientHandler::onScreenOpen);
        fmlBus.addListener(ClientHandler::onTagsUpdated);
        if (ModList.get().isLoaded("jei") || ModList.get().isLoaded("emi")) {
            modBus.addListener(ClientHandler::registerAdditionalModels);
        }
    }

    private static void onTagsUpdated(TagsUpdatedEvent event) {
        if (needsRecipeCacheRefresh && Minecraft.m_91087_().m_91403_() != null) {
            RecipeUtil.reload(Minecraft.m_91087_().m_91403_().m_105141_());
            needsRecipeCacheRefresh = false;
        }
    }

    private static void addClientReloadListeners(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener(
            (prepBarrier, resourceManager, prepProfiler, reloadProfiler, backgroundExecutor, gameExecutor) -> prepBarrier.m_6769_(Unit.INSTANCE)
                .thenRunAsync(RenderUtil::reload, gameExecutor)
        );
    }

    private static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            setRenderLayers();
            MenuScreens.m_96206_((MenuType)EMenus.MECHANICAL_SIEVE.get(), MechanicalSieveScreen::new);
            MenuScreens.m_96206_((MenuType)EMenus.MECHANICAL_HAMMER.get(), MechanicalHammerScreen::new);
        });
    }

    private static void setRenderLayers() {
        ItemBlockRenderTypes.setRenderLayer((Fluid)EFluids.WITCH_WATER.get(), RenderType.m_110466_());
        ItemBlockRenderTypes.setRenderLayer((Fluid)EFluids.WITCH_WATER_FLOWING.get(), RenderType.m_110466_());
    }

    private static void onPlayerRespawn(Clone event) {
        if (ClientMessageHandler.isInVoidWorld) {
            ClientMessageHandler.disableVoidFogRendering();
        }
    }

    private static void onPlayerLogout(LoggingOut event) {
        ClientMessageHandler.isInVoidWorld = false;
        needsRecipeCacheRefresh = false;
    }

    private static void onConfigChanged(Reloading event) {
        if (event.getConfig().getSpec() == EConfig.CLIENT_SPEC) {
            RenderSystem.recordRenderCall(() -> Minecraft.m_91087_().f_91060_.m_109818_());
        }
    }

    private static void registerRenderers(RegisterRenderers event) {
        event.registerBlockEntityRenderer((BlockEntityType)EBlockEntities.INFESTED_LEAVES.get(), ctx -> new InfestedLeavesRenderer());
        event.registerBlockEntityRenderer((BlockEntityType)EBlockEntities.BARREL.get(), BarrelRenderer::new);
        event.registerBlockEntityRenderer((BlockEntityType)EBlockEntities.LAVA_CRUCIBLE.get(), ctx -> new CrucibleRenderer());
        event.registerBlockEntityRenderer((BlockEntityType)EBlockEntities.WATER_CRUCIBLE.get(), ctx -> new CrucibleRenderer());
        event.registerBlockEntityRenderer((BlockEntityType)EBlockEntities.SIEVE.get(), ctx -> new SieveRenderer(0.75F, 15.0F));
        event.registerBlockEntityRenderer((BlockEntityType)EBlockEntities.MECHANICAL_SIEVE.get(), ctx -> new SieveRenderer(0.75F, 15.0F));
        event.registerBlockEntityRenderer((BlockEntityType)EBlockEntities.COMPRESSED_SIEVE.get(), ctx -> new CompressedSieveRenderer(0.5625F, 16.0F));
    }

    private static void registerShaders(RegisterShadersEvent event) {
        try {
            event.registerShader(
                new ShaderInstance(
                    event.getResourceProvider(), new ResourceLocation("exdeorum", "rendertype_tinted_cutout_mipped"), DefaultVertexFormat.f_85812_
                ),
                instance -> RenderUtil.renderTypeTintedCutoutMippedShader = instance
            );
        } catch (IOException var2) {
            ExDeorum.LOGGER.error("Unable to load tinted shader", var2);
        }
    }

    private static void onScreenOpen(Opening event) {
        if (event.getNewScreen() instanceof CreateWorldScreen screen && (Boolean)EConfig.COMMON.setVoidWorldAsDefault.get()) {
            WorldCreationUiState uiState = screen.m_267748_();
            Holder<WorldPreset> originalPreset = uiState.m_267828_().f_267398_();
            if (originalPreset != null) {
                if (originalDefaultWorldPreset == null) {
                    originalDefaultWorldPreset = originalPreset;
                }

                if (originalDefaultWorldPreset.m_203543_().equals(originalPreset.m_203543_())) {
                    Reference<WorldPreset> voidWorldPreset = (Reference<WorldPreset>)uiState.m_267573_()
                        .m_246480_()
                        .m_175515_(Registries.f_256729_)
                        .m_203636_(ASMHooks.overrideDefaultWorldPreset())
                        .orElse(null);
                    uiState.m_267576_(new WorldTypeEntry(voidWorldPreset));
                }
            }
        }
    }

    private static void registerAdditionalModels(RegisterAdditional event) {
        event.register(new ResourceLocation("exdeorum", "block/oak_barrel_composting"));
        event.register(OAK_BARREL_COMPOSTING);
    }
}
