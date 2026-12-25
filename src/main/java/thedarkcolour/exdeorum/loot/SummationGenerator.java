package thedarkcolour.exdeorum.loot;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.providers.number.LootNumberProviderType;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import thedarkcolour.exdeorum.registry.ENumberProviders;

public record SummationGenerator(NumberProvider[] providers) implements NumberProvider {
    public float m_142688_(LootContext context) {
        float sum = 0.0F;

        for (NumberProvider provider : this.providers) {
            sum += provider.m_142688_(context);
        }

        return sum;
    }

    public LootNumberProviderType m_142587_() {
        return (LootNumberProviderType)ENumberProviders.SUMMATION.get();
    }

    public static class Serializer implements net.minecraft.world.level.storage.loot.Serializer<SummationGenerator> {
        public void serialize(JsonObject json, SummationGenerator value, JsonSerializationContext ctx) {
            JsonArray array = new JsonArray();

            for (NumberProvider provider : value.providers) {
                array.add(ctx.serialize(provider, NumberProvider.class));
            }

            json.add("values", array);
        }

        public SummationGenerator deserialize(JsonObject json, JsonDeserializationContext ctx) {
            JsonArray valuesJson = GsonHelper.m_13933_(json, "values");
            NumberProvider[] providers = new NumberProvider[valuesJson.size()];
            int i = 0;

            for (JsonElement valueJson : valuesJson) {
                providers[i++] = (NumberProvider)ctx.deserialize(valueJson, NumberProvider.class);
            }

            return new SummationGenerator(providers);
        }
    }
}
