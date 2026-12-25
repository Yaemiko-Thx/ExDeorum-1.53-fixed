package thedarkcolour.exdeorum.compat.kubejs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.recipe.schema.RegisterRecipeSchemasEvent;
import dev.latvian.mods.kubejs.script.BindingsEvent;
import dev.latvian.mods.kubejs.script.ScriptType;
import dev.latvian.mods.kubejs.util.ClassFilter;

public class ExDeorumKubeJsPlugin extends KubeJSPlugin {
    public void registerBindings(BindingsEvent event) {
        event.add("exdeorum", new ExDeorumKubeJsBindings());
    }

    public void registerRecipeSchemas(RegisterRecipeSchemasEvent event) {
        event.namespace("exdeorum").register("sieve", SieveRecipeSchema.SCHEMA);
    }

    public void registerClasses(ScriptType type, ClassFilter filter) {
        super.registerClasses(type, filter);
    }
}
