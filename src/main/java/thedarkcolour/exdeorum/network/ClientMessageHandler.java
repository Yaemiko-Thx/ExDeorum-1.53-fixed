package thedarkcolour.exdeorum.network;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import thedarkcolour.exdeorum.blockentity.EBlockEntity;
import thedarkcolour.exdeorum.client.ClientHandler;
import thedarkcolour.exdeorum.menu.AbstractMachineMenu;

public class ClientMessageHandler {
    public static boolean isInVoidWorld;

    public static void disableVoidFogRendering() {
        isInVoidWorld = true;
        ClientLevel level = Minecraft.m_91087_().f_91073_;
        if (level != null) {
            level.f_104563_.f_104832_ = true;
        }
    }

    public static void reloadClientRecipeCache() {
        ClientHandler.needsRecipeCacheRefresh = true;
    }

    public static void handleVisualUpdate(VisualUpdateMessage msg) {
        ClientLevel level = Minecraft.m_91087_().f_91073_;
        if (level != null && level.m_7702_(msg.pos) instanceof EBlockEntity blockEntity) {
            blockEntity.readVisualData(msg.payload);
        }
    }

    public static void handleMenuProperty(MenuPropertyMessage msg) {
        Player player = Minecraft.m_91087_().f_91074_;
        if (player != null && player.f_36096_ instanceof AbstractMachineMenu menu && menu.f_38840_ == msg.containerId()) {
            menu.setClientProperty(msg.index(), msg.value());
        }
    }
}
