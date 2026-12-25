package thedarkcolour.exdeorum.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootPool.Builder;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import thedarkcolour.exdeorum.loot.MachineLootFunction;
import thedarkcolour.exdeorum.registry.EBlocks;
import thedarkcolour.modkit.MKUtils;

class BlockLoot extends BlockLootSubProvider {
    private final List<Block> added = new ArrayList<>();

    protected BlockLoot() {
        super(Set.of(), FeatureFlags.f_244332_);
    }

    protected void m_245660_() {
        MKUtils.forModRegistry(Registries.f_256747_, "exdeorum", (id, block) -> {
            if (block.m_60589_() != BuiltInLootTables.f_78712_) {
                this.m_245724_(block);
            }
        });
        this.m_247577_((Block)EBlocks.INFESTED_LEAVES.get(), m_246386_().m_79161_(LootPool.m_79043_().m_165133_(ConstantValue.m_165692_(1.0F))));
        this.machineDrop((Block)EBlocks.MECHANICAL_HAMMER.get());
        this.machineDrop((Block)EBlocks.MECHANICAL_SIEVE.get());
    }

    private void machineDrop(Block machine) {
        this.m_247577_(
            machine,
            LootTable.m_79147_()
                .m_79161_(
                    (Builder)this.m_247733_(
                        machine,
                        LootPool.m_79043_()
                            .m_165133_(ConstantValue.m_165692_(1.0F))
                            .m_79076_(LootItem.m_79579_(machine).m_79078_(MachineLootFunction.machineLoot()))
                    )
                )
        );
    }

    protected Iterable<Block> getKnownBlocks() {
        return this.added;
    }

    protected void m_247577_(Block block, net.minecraft.world.level.storage.loot.LootTable.Builder builder) {
        super.m_247577_(block, builder);
        this.added.add(block);
    }
}
