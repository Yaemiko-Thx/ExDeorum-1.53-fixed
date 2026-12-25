package thedarkcolour.exdeorum.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class WideWateringCanItem extends WateringCanItem {
    public WideWateringCanItem(boolean usableInMachines, Properties properties) {
        super(usableInMachines, properties);
    }

    @Override
    protected void tryWatering(ServerLevel level, BlockPos pos, BlockState state) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (level.f_46441_.m_188503_(3) != 0) {
                    BlockPos newPos = pos.m_7918_(i, 0, j);
                    BlockState newState = state;
                    if (newPos != pos) {
                        newState = level.m_8055_(newPos);
                    }

                    super.tryWatering(level, newPos, newState);
                }
            }
        }
    }

    @Override
    protected void waterParticles(Level level, BlockPos pos, BlockState state) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                BlockPos newPos = pos.m_7918_(i, 0, j);
                BlockState newState = state;
                if (newPos != pos) {
                    newState = level.m_8055_(newPos);
                }

                super.waterParticles(level, newPos, newState);
            }
        }
    }
}
