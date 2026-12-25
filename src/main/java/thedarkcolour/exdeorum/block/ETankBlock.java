package thedarkcolour.exdeorum.block;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import thedarkcolour.exdeorum.blockentity.ETankBlockEntity;
import thedarkcolour.exdeorum.registry.EFluids;

public abstract class ETankBlock extends EBlock {
    public ETankBlock(Properties properties, Supplier<? extends BlockEntityType<?>> blockEntityType) {
        super(properties, blockEntityType);
    }

    public void m_7892_(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!level.f_46443_ && level.m_7702_(pos) instanceof ETankBlockEntity blockEntity) {
            IFluidTank tank = blockEntity.getTank();
            FluidStack fluid = tank.getFluid();
            if (!fluid.isEmpty() && this.isEntityInFluid(level, pos, entity, (float)fluid.getAmount() / tank.getCapacity())) {
                entityInFluidLogic(level, entity, fluid);
            }
        }
    }

    protected abstract boolean isEntityInFluid(Level var1, BlockPos var2, Entity var3, float var4);

    public static void entityInFluidLogic(Level level, Entity entity, FluidStack fluid) {
        Fluid fluidType = fluid.getFluid();
        if (fluidType == Fluids.f_76195_) {
            entity.m_20093_();
        } else if (fluidType == EFluids.WITCH_WATER.get()) {
            WitchWaterBlock.witchWaterEntityEffects(level, entity);
        } else if (fluidType.getFluidType().canExtinguish(entity)) {
            entity.m_252836_();
        } else if (entity instanceof LivingEntity living && ForgeMod.MILK.isPresent() && fluidType == ForgeMod.MILK.get()) {
            living.curePotionEffects(new ItemStack(Items.f_42455_));
        }
    }
}
