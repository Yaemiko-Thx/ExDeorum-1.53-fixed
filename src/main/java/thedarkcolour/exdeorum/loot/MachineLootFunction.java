package thedarkcolour.exdeorum.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction.Builder;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction.Serializer;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import thedarkcolour.exdeorum.registry.ELootFunctions;

public class MachineLootFunction extends LootItemConditionalFunction {
    protected MachineLootFunction(LootItemCondition[] conditions) {
        super(conditions);
    }

    protected ItemStack m_7372_(ItemStack stack, LootContext ctx) {
        BlockEntity blockEntity = (BlockEntity)ctx.m_78953_(LootContextParams.f_81462_);
        if (blockEntity != null) {
            blockEntity.m_187476_(stack);
        }

        return stack;
    }

    public LootItemFunctionType m_7162_() {
        return (LootItemFunctionType)ELootFunctions.MACHINE.get();
    }

    public static Builder<?> machineLoot() {
        return LootItemConditionalFunction.m_80683_(MachineLootFunction::new);
    }

    public static class LootSerializer extends Serializer<MachineLootFunction> {
        public MachineLootFunction deserialize(JsonObject json, JsonDeserializationContext ctx, LootItemCondition[] conditions) {
            return new MachineLootFunction(conditions);
        }
    }
}
