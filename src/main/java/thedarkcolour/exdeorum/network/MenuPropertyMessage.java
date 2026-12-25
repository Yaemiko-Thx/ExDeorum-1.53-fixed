package thedarkcolour.exdeorum.network;

import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent.Context;

public record MenuPropertyMessage(int containerId, int index, int value) {
    public static void encode(MenuPropertyMessage msg, FriendlyByteBuf buffer) {
        buffer.writeByte(msg.containerId);
        buffer.writeShort(msg.index);
        buffer.m_130130_(msg.value);
    }

    public static MenuPropertyMessage decode(FriendlyByteBuf buffer) {
        return new MenuPropertyMessage(buffer.readByte(), buffer.readShort(), buffer.m_130242_());
    }

    public static void handle(MenuPropertyMessage msg, Supplier<Context> ctxSupplier) {
        NetworkHandler.handle(ctxSupplier, ctx -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientMessageHandler.handleMenuProperty(msg)));
    }
}
