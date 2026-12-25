package thedarkcolour.exdeorum.registry;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import thedarkcolour.exdeorum.block.EndCakeBlock;
import thedarkcolour.exdeorum.block.InfestedLeavesBlock;
import thedarkcolour.exdeorum.block.MechanicalHammerBlock;
import thedarkcolour.exdeorum.block.MechanicalSieveBlock;
import thedarkcolour.exdeorum.block.UnfiredCrucibleBlock;
import thedarkcolour.exdeorum.block.WitchWaterBlock;

public class EBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, "exdeorum");
    public static final RegistryObject<Block> DUST = BLOCKS.register(
        "dust", () -> new FallingBlock(Properties.m_284310_().m_284180_(MapColor.f_283761_).m_60918_(SoundType.f_56746_).m_60978_(0.4F))
    );
    public static final RegistryObject<Block> CRUSHED_NETHERRACK = BLOCKS.register(
        "crushed_netherrack", () -> new FallingBlock(Properties.m_284310_().m_284180_(MapColor.f_283820_).m_60918_(SoundType.f_56746_).m_60978_(0.6F))
    );
    public static final RegistryObject<Block> CRUSHED_END_STONE = BLOCKS.register(
        "crushed_end_stone", () -> new FallingBlock(Properties.m_284310_().m_284180_(MapColor.f_283761_).m_60918_(SoundType.f_56746_).m_60978_(0.6F))
    );
    public static final RegistryObject<Block> CRUSHED_DEEPSLATE = BLOCKS.register(
        "crushed_deepslate", () -> new FallingBlock(Properties.m_284310_().m_284268_(DyeColor.GRAY).m_60918_(SoundType.f_56746_).m_60978_(0.8F))
    );
    public static final RegistryObject<Block> CRUSHED_BLACKSTONE = BLOCKS.register(
        "crushed_blackstone", () -> new FallingBlock(Properties.m_284310_().m_284268_(DyeColor.BLACK).m_60918_(SoundType.f_56746_).m_60978_(0.6F))
    );
    public static final RegistryObject<MechanicalSieveBlock> MECHANICAL_SIEVE = BLOCKS.register(
        "mechanical_sieve", () -> new MechanicalSieveBlock(Properties.m_284310_().m_284180_(MapColor.f_283906_).m_60999_().m_60913_(5.0F, 1200.0F))
    );
    public static final RegistryObject<MechanicalHammerBlock> MECHANICAL_HAMMER = BLOCKS.register(
        "mechanical_hammer", () -> new MechanicalHammerBlock(Properties.m_284310_().m_284180_(MapColor.f_283906_).m_60999_().m_60913_(5.0F, 1200.0F))
    );
    public static final RegistryObject<UnfiredCrucibleBlock> UNFIRED_PORCELAIN_CRUCIBLE = BLOCKS.register(
        "unfired_porcelain_crucible", () -> new UnfiredCrucibleBlock(Properties.m_284310_().m_60978_(2.0F))
    );
    public static final RegistryObject<InfestedLeavesBlock> INFESTED_LEAVES = BLOCKS.register(
        "infested_leaves", () -> new InfestedLeavesBlock(Properties.m_60926_(Blocks.f_50050_))
    );
    public static final RegistryObject<LiquidBlock> WITCH_WATER = BLOCKS.register(
        "witch_water", () -> new WitchWaterBlock(EFluids.WITCH_WATER, Properties.m_60926_(Blocks.f_49990_).m_284180_(MapColor.f_283889_))
    );
    public static final RegistryObject<EndCakeBlock> END_CAKE = BLOCKS.register(
        "end_cake",
        () -> new EndCakeBlock(
            Properties.m_284310_()
                .m_222994_()
                .m_284180_(MapColor.f_283927_)
                .m_280606_()
                .m_60978_(0.5F)
                .m_60918_(SoundType.f_56745_)
                .m_278166_(PushReaction.BLOCK)
        )
    );

    static {
        ECompressedBlocks.register();
    }
}
