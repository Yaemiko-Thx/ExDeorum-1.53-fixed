package thedarkcolour.exdeorum.network;

import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent.Context;

public class VoidWorldMessage {
    public static void encode(VoidWorldMessage msg, FriendlyByteBuf packet) {
    }

    public static VoidWorldMessage decode(FriendlyByteBuf packet) {
        return new VoidWorldMessage();
    }

    public static void handle(VoidWorldMessage msg, Supplier<Context> ctxSupplier) {
        NetworkHandler.handle(ctxSupplier, ctx -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ClientMessageHandler::disableVoidFogRendering));
    }
}
