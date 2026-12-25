package thedarkcolour.exdeorum.compat.kubejs;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.latvian.mods.kubejs.item.InputItem;
import dev.latvian.mods.kubejs.item.OutputItem;
import dev.latvian.mods.kubejs.recipe.ItemMatch;
import dev.latvian.mods.kubejs.recipe.RecipeJS;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.ReplacementMatch;
import dev.latvian.mods.kubejs.recipe.component.ComponentRole;
import dev.latvian.mods.kubejs.recipe.component.ItemComponents;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

public interface SieveRecipeSchema {
    RecipeComponent<OutputItem> OUTPUT_ITEM_ONLY = new RecipeComponent<OutputItem>() {
        public String componentType() {
            return "output_item_only";
        }

        public ComponentRole role() {
            return ComponentRole.OUTPUT;
        }

        public Class<?> componentClass() {
            return OutputItem.class;
        }

        public boolean hasPriority(RecipeJS recipe, Object from) {
            return recipe.outputItemHasPriority(from);
        }

        public JsonElement write(RecipeJS recipe, OutputItem value) {
            return new JsonPrimitive(ForgeRegistries.ITEMS.getKey(value.item.m_41720_()).toString());
        }

        public OutputItem read(RecipeJS recipe, Object from) {
            return from instanceof JsonPrimitive primitive && primitive.isString()
                ? OutputItem.of(new ItemStack((ItemLike)ForgeRegistries.ITEMS.getValue(new ResourceLocation(primitive.getAsString()))))
                : OutputItem.of(from);
        }

        public boolean isOutput(RecipeJS recipe, OutputItem value, ReplacementMatch match) {
            return match instanceof ItemMatch m && !value.isEmpty() && m.contains(value.item);
        }

        public String checkEmpty(RecipeKey<OutputItem> key, OutputItem value) {
            return value.isEmpty() ? "ItemStack '" + key.name + "' can't be empty" : "";
        }
    };
    RecipeKey<OutputItem> RESULT = OUTPUT_ITEM_ONLY.key("result");
    RecipeKey<InputItem> INGREDIENT = ItemComponents.INPUT.key("ingredient");
    RecipeSchema SCHEMA = new RecipeSchema(new RecipeKey[]{RESULT, INGREDIENT}).uniqueOutputId(RESULT);
}
