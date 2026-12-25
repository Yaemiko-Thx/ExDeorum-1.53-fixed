package thedarkcolour.exdeorum.network;

import java.util.function.Supplier;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent.Context;

public class PlayerDataMessage {
    public void handle(Supplier<Context> ctxSupplier) {
        NetworkHandler.handle(ctxSupplier, ctx -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ClientMessageHandler::reloadClientRecipeCache));
    }
}
