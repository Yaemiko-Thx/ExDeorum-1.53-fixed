package thedarkcolour.exdeorum.network;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent.Context;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.blockentity.EBlockEntity;

class VisualUpdateMessage {
    final BlockEntityType<?> blockEntityType;
    final BlockPos pos;
    @Nullable
    private final EBlockEntity blockEntity;
    @Nullable
    final FriendlyByteBuf payload;

    public VisualUpdateMessage(BlockPos pos, @Nullable EBlockEntity blockEntity, @Nullable FriendlyByteBuf payload) {
        this.pos = pos;
        this.blockEntity = blockEntity;
        this.payload = payload;
        if (payload == null) {
            this.blockEntityType = blockEntity.m_58903_();
        } else {
            this.blockEntityType = (BlockEntityType<?>)payload.m_236816_(BuiltInRegistries.f_257049_);
        }
    }

    public static void encode(VisualUpdateMessage msg, FriendlyByteBuf buffer) {
        buffer.m_130064_(msg.pos);
        buffer.m_236818_(BuiltInRegistries.f_257049_, msg.blockEntityType);
        msg.blockEntity.writeVisualData(buffer);
    }

    public static VisualUpdateMessage decode(FriendlyByteBuf buffer) {
        return new VisualUpdateMessage(buffer.m_130135_(), null, buffer);
    }

    public static void handle(VisualUpdateMessage msg, Supplier<Context> ctxSupplier) {
        NetworkHandler.handle(ctxSupplier, ctx -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientMessageHandler.handleVisualUpdate(msg)));
    }
}
