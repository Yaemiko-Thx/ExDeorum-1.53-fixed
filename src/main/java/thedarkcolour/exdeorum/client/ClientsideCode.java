package thedarkcolour.exdeorum.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.RecipeManager;
import org.jetbrains.annotations.Nullable;

public class ClientsideCode {
    @Nullable
    public static Player getLocalPlayer() {
        return Minecraft.m_91087_().f_91074_;
    }

    @Nullable
    public static RecipeManager getRecipeManager() {
        ClientPacketListener connection = Minecraft.m_91087_().m_91403_();
        return connection != null ? connection.m_105141_() : null;
    }
}
