package thedarkcolour.exdeorum.block;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.blockentity.AbstractMachineBlockEntity;
import thedarkcolour.exdeorum.blockentity.MechanicalSieveBlockEntity;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.registry.EBlockEntities;

public class MechanicalSieveBlock extends EBlock {
    private static final VoxelShape SHAPE = Shapes.m_83124_(
        m_49796_(0.0, 8.0, 0.0, 16.0, 16.0, 16.0),
        new VoxelShape[]{
            m_49796_(1.0, 0.0, 1.0, 3.0, 8.0, 3.0),
            m_49796_(1.0, 0.0, 13.0, 3.0, 8.0, 15.0),
            m_49796_(13.0, 0.0, 1.0, 15.0, 8.0, 3.0),
            m_49796_(13.0, 0.0, 13.0, 15.0, 8.0, 15.0)
        }
    );

    public MechanicalSieveBlock(Properties properties) {
        super(properties, EBlockEntities.MECHANICAL_SIEVE);
    }

    public VoxelShape m_5940_(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> m_142354_(Level level, BlockState pState, BlockEntityType<T> type) {
        return type == EBlockEntities.MECHANICAL_SIEVE.get() && !level.f_46443_ ? new AbstractMachineBlockEntity.ServerTicker() : null;
    }

    public void m_5871_(ItemStack stack, @Nullable BlockGetter level, List<Component> tooltip, TooltipFlag flag) {
        CompoundTag nbt = BlockItem.m_186336_(stack);
        if (nbt != null) {
            CompoundTag inventoryNbt = nbt.m_128469_("inventory");
            ItemStackHandler inventory = new ItemStackHandler();
            inventory.deserializeNBT(inventoryNbt);
            ItemStack mesh = inventory.getStackInSlot(1);
            if (!mesh.m_41619_()) {
                tooltip.add(
                    Component.m_237115_("item.exdeorum.mechanical_sieve.mesh_label")
                        .m_130940_(ChatFormatting.GRAY)
                        .m_7220_(Component.m_237115_(mesh.m_41778_()))
                );
            }

            int energy = nbt.m_128451_("energy");
            tooltip.add(
                Component.m_237115_("gui.exdeorum.energy_label")
                    .m_130940_(ChatFormatting.GRAY)
                    .m_7220_(
                        Component.m_237110_("item.exdeorum.watering_can_fluid_display", new Object[]{energy, EConfig.SERVER.mechanicalSieveEnergyStorage.get()})
                    )
                    .m_130946_(" FE")
            );
        }
    }

    public void m_5707_(Level level, BlockPos pos, BlockState pState, Player player) {
        if (!level.f_46443_
            && player.m_7500_()
            && level.m_46469_().m_46207_(GameRules.f_46136_)
            && level.m_7702_(pos) instanceof MechanicalSieveBlockEntity sieve
            && !sieve.getLogic().getMesh().m_41619_()) {
            ItemStack stack = new ItemStack(this);
            BlockItem.m_186338_(stack, (BlockEntityType)EBlockEntities.MECHANICAL_SIEVE.get(), sieve.m_187482_());
            ItemEntity itemEntity = new ItemEntity(level, pos.m_123341_() + 0.5, pos.m_123342_() + 0.5, pos.m_123343_() + 0.5, stack);
            itemEntity.m_32060_();
            level.m_7967_(itemEntity);
        }

        super.m_5707_(level, pos, pState, player);
    }

    public void m_6807_(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        if (!oldState.m_60713_(state.m_60734_()) && level.m_7702_(pos) instanceof MechanicalSieveBlockEntity sieve) {
            sieve.checkPoweredState(level, pos);
        }
    }

    public void m_6861_(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        if (level.m_7702_(pos) instanceof MechanicalSieveBlockEntity sieve) {
            sieve.checkPoweredState(level, pos);
        }
    }

    public boolean m_7357_(BlockState state, BlockGetter level, BlockPos pos, PathComputationType type) {
        return false;
    }
}
