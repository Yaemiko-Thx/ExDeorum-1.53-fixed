package thedarkcolour.exdeorum.network;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.network.PacketDistributor;
import thedarkcolour.exdeorum.blockentity.EBlockEntity;

public class VisualUpdateTracker {
    private static final Map<LevelChunk, Set<BlockPos>> UPDATES = new WeakHashMap<>();

    public static void sendVisualUpdate(EBlockEntity blockEntity) {
        Level level = blockEntity.m_58904_();
        if (level != null && !level.f_46443_) {
            LevelChunk dimension = level.m_46745_(blockEntity.m_58899_());
            Set<BlockPos> updatesList;
            if (!UPDATES.containsKey(dimension)) {
                UPDATES.put(dimension, updatesList = new HashSet<>());
            } else {
                updatesList = UPDATES.get(dimension);
            }

            updatesList.add(blockEntity.m_58899_());
        }
    }

    public static void syncVisualUpdates() {
        for (Entry<LevelChunk, Set<BlockPos>> entry : UPDATES.entrySet()) {
            Set<BlockPos> pendingUpdates = entry.getValue();

            for (BlockPos updatePos : pendingUpdates) {
                LevelChunk chunk = entry.getKey();
                if (chunk.m_7702_(updatePos) instanceof EBlockEntity blockEntity) {
                    NetworkHandler.CHANNEL.send(PacketDistributor.TRACKING_CHUNK.with(entry::getKey), new VisualUpdateMessage(updatePos, blockEntity, null));
                }
            }

            pendingUpdates.clear();
        }
    }
}
