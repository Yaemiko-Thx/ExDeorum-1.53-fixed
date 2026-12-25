package thedarkcolour.exdeorum.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.providers.number.LootNumberProviderType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import thedarkcolour.exdeorum.loot.SummationGenerator;

public class ENumberProviders {
    public static final DeferredRegister<LootNumberProviderType> NUMBER_PROVIDERS = DeferredRegister.create(Registries.f_256829_, "exdeorum");
    public static final RegistryObject<LootNumberProviderType> SUMMATION = NUMBER_PROVIDERS.register(
        "summation", () -> new LootNumberProviderType(new SummationGenerator.Serializer())
    );
}
