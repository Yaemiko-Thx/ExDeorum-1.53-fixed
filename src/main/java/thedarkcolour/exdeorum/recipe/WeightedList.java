package thedarkcolour.exdeorum.recipe;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.Nullable;

public class WeightedList<T> {
    private final int totalWeight;
    private final Object[] values;
    private final int[] weights;

    private WeightedList(int totalWeight, Object[] values, int[] weights) {
        Preconditions.checkArgument(values.length == weights.length, "Values and weights arrays are different sizes");
        this.totalWeight = totalWeight;
        this.values = values;
        this.weights = weights;
    }

    public boolean isEmpty() {
        return this.values.length == 0;
    }

    public T getRandom(RandomSource rand) {
        int chosenIndex = rand.m_188503_(this.totalWeight);

        for (int i = 0; i < this.values.length; i++) {
            chosenIndex -= this.weights[i];
            if (chosenIndex < 0) {
                return (T)this.values[i];
            }
        }

        throw new IllegalStateException("Could not get random element");
    }

    public void toNetwork(FriendlyByteBuf buffer, BiConsumer<FriendlyByteBuf, T> valueWriter) {
        buffer.m_130130_(this.values.length);

        for (int i = 0; i < this.values.length; i++) {
            valueWriter.accept(buffer, (T)this.values[i]);
            buffer.m_130130_(this.weights[i]);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            WeightedList<?> that = (WeightedList<?>)o;
            return Arrays.equals(this.values, that.values) && Arrays.equals(this.weights, that.weights);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        int result = Arrays.hashCode(this.values);
        return 31 * result + Arrays.hashCode(this.weights);
    }

    public static <T> WeightedList.Builder<T> builder() {
        return new WeightedList.Builder<>();
    }

    public static <T> WeightedList<T> fromNetwork(FriendlyByteBuf buffer, Function<FriendlyByteBuf, T> valueReader) {
        int size = buffer.m_130242_();
        Object[] values = new Object[size];
        int[] weights = new int[size];
        int totalWeight = 0;

        for (int i = 0; i < size; i++) {
            values[i] = Objects.requireNonNull(valueReader.apply(buffer), "Failed to read weighted list value from network");
            totalWeight += weights[i] = buffer.m_130242_();
        }

        return new WeightedList<>(totalWeight, values, weights);
    }

    public JsonArray toJson(Function<T, JsonElement> serializer) {
        JsonArray array = new JsonArray();

        for (int i = 0; i < this.values.length; i++) {
            JsonElement value = serializer.apply((T)this.values[i]);
            int weight = this.weights[i];
            JsonObject json = new JsonObject();
            json.add("value", value);
            json.addProperty("weight", weight);
            array.add(json);
        }

        return array;
    }

    @Nullable
    public static <T> WeightedList<T> fromJson(JsonArray array, Function<JsonElement, T> deserializer) {
        WeightedList.Builder<T> list = builder();

        for (JsonElement element : array) {
            if (!(element instanceof JsonObject obj)) {
                throw new JsonSyntaxException("Invalid weighted list entry");
            }

            int weight = GsonHelper.m_13927_(obj, "weight");
            T value = deserializer.apply(obj.get("value"));
            if (value == null) {
                return null;
            }

            list.add(weight, value);
        }

        return list.build();
    }

    public static class Builder<T> {
        private final ArrayList<T> values = new ArrayList<>();
        private final IntArrayList weights = new IntArrayList();
        private int totalWeight;

        public WeightedList.Builder<T> add(int weight, T element) {
            this.totalWeight += weight;
            this.values.add(element);
            this.weights.add(weight);
            return this;
        }

        public WeightedList<T> build() {
            return new WeightedList<>(this.totalWeight, this.values.toArray(), this.weights.toArray(new int[0]));
        }
    }
}
