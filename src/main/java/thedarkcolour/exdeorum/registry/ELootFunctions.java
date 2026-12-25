package thedarkcolour.exdeorum.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import thedarkcolour.exdeorum.loot.MachineLootFunction;

public class ELootFunctions {
    public static final DeferredRegister<LootItemFunctionType> LOOT_FUNCTIONS = DeferredRegister.create(Registries.f_257015_, "exdeorum");
    public static final RegistryObject<LootItemFunctionType> MACHINE = LOOT_FUNCTIONS.register(
        "machine", () -> new LootItemFunctionType(new MachineLootFunction.LootSerializer())
    );
}
