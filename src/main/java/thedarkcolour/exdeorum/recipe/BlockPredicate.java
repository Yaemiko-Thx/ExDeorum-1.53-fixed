package thedarkcolour.exdeorum.recipe;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public sealed interface BlockPredicate
    extends Predicate<BlockState>
    permits BlockPredicate.BlockStatePredicate,
    BlockPredicate.TagPredicate,
    BlockPredicate.SingleBlockPredicate {
    byte SINGLE_BLOCK = 0;
    byte BLOCK_STATE = 1;
    byte BLOCK_TAG = 2;

    JsonObject toJson();

    void toNetwork(FriendlyByteBuf var1);

    Stream<BlockState> possibleStates();

    static BlockPredicate singleBlock(Block block) {
        return new BlockPredicate.SingleBlockPredicate(block);
    }

    static BlockPredicate blockState(Block block, StatePropertiesPredicate properties) {
        return new BlockPredicate.BlockStatePredicate(block, properties);
    }

    static BlockPredicate blockTag(TagKey<Block> tag) {
        return new BlockPredicate.TagPredicate(tag);
    }

    @Nullable
    static BlockPredicate fromJson(@Nullable JsonObject json) {
        if (json == null) {
            return null;
        } else if (json.has("block")) {
            Block block = (Block)BuiltInRegistries.f_256975_.m_7745_(new ResourceLocation(json.get("block").getAsString()));
            if (block == Blocks.f_50016_) {
                return null;
            } else {
                return (BlockPredicate)(json.has("state")
                    ? new BlockPredicate.BlockStatePredicate(block, StatePropertiesPredicate.m_67679_(json.get("state")))
                    : new BlockPredicate.SingleBlockPredicate(block));
            }
        } else {
            return json.has("block_tag")
                ? new BlockPredicate.TagPredicate(TagKey.m_203882_(Registries.f_256747_, new ResourceLocation(json.get("block_tag").getAsString())))
                : null;
        }
    }

    @Nullable
    static BlockPredicate fromNetwork(FriendlyByteBuf buffer) {
        return (BlockPredicate)(switch (buffer.readByte()) {
            case 0 -> new BlockPredicate.SingleBlockPredicate((Block)buffer.m_236816_(BuiltInRegistries.f_256975_));
            case 1 -> new BlockPredicate.BlockStatePredicate(
                (Block)buffer.m_236816_(BuiltInRegistries.f_256975_), StatePropertiesPredicate.m_67679_(JsonParser.parseString(buffer.m_130277_()))
            );
            case 2 -> new BlockPredicate.TagPredicate(TagKey.m_203882_(Registries.f_256747_, buffer.m_130281_()));
            default -> null;
        });
    }

    public record BlockStatePredicate(Block block, StatePropertiesPredicate properties) implements BlockPredicate {
        @Override
        public JsonObject toJson() {
            JsonObject json = new JsonObject();
            json.addProperty("block", BuiltInRegistries.f_256975_.m_7981_(this.block).toString());
            json.add("state", this.properties.m_67666_());
            return json;
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer) {
            buffer.writeByte(1);
            buffer.m_236818_(BuiltInRegistries.f_256975_, this.block);
            buffer.m_130070_(this.properties.m_67666_().toString());
        }

        public boolean test(BlockState state) {
            return state.m_60713_(this.block) && this.properties.m_67667_(state);
        }

        @Override
        public Stream<BlockState> possibleStates() {
            return this.block.m_49965_().m_61056_().stream().filter(this.properties::m_67667_);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            } else if (o != null && this.getClass() == o.getClass()) {
                BlockPredicate.BlockStatePredicate that = (BlockPredicate.BlockStatePredicate)o;
                return Objects.equals(this.block, that.block) && Objects.equals(this.properties.m_67666_(), that.properties.m_67666_());
            } else {
                return false;
            }
        }
    }

    public record SingleBlockPredicate(Block block) implements BlockPredicate {
        @Override
        public JsonObject toJson() {
            JsonObject json = new JsonObject();
            json.addProperty("block", BuiltInRegistries.f_256975_.m_7981_(this.block).toString());
            return json;
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer) {
            buffer.writeByte(0);
            buffer.m_236818_(BuiltInRegistries.f_256975_, this.block);
        }

        public boolean test(BlockState state) {
            return state.m_60713_(this.block);
        }

        @Override
        public Stream<BlockState> possibleStates() {
            return this.block.m_49965_().m_61056_().stream();
        }
    }

    public record TagPredicate(TagKey<Block> tag) implements BlockPredicate {
        @Override
        public JsonObject toJson() {
            JsonObject json = new JsonObject();
            json.addProperty("block_tag", this.tag.f_203868_().toString());
            return json;
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer) {
            buffer.writeByte(2);
            buffer.m_130085_(this.tag.f_203868_());
        }

        public boolean test(BlockState state) {
            return state.m_204336_(this.tag);
        }

        @Override
        public Stream<BlockState> possibleStates() {
            return StreamSupport.<Holder>stream(BuiltInRegistries.f_256975_.m_206058_(this.tag).spliterator(), false)
                .filter(holder -> holder.m_203656_(this.tag))
                .flatMap(holder -> ((Block)holder.get()).m_49965_().m_61056_().stream());
        }
    }
}
