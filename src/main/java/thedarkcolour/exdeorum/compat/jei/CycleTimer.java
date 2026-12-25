package thedarkcolour.exdeorum.compat.jei;

import java.util.List;
import net.minecraft.client.gui.screens.Screen;

public class CycleTimer {
    private static final int CYCLE_TIME = 1000;
    private long startTime;
    private long drawTime;
    private long pausedDuration = 0L;

    public CycleTimer(int offset) {
        long time = System.currentTimeMillis();
        this.startTime = time - offset * 1000L;
        this.drawTime = time;
    }

    public <T> T getCycledItem(List<T> list) {
        long index = (this.drawTime - this.startTime) / 1000L % list.size();
        return list.get(Math.toIntExact(index));
    }

    public void onDraw() {
        if (!Screen.m_96638_()) {
            if (this.pausedDuration > 0L) {
                this.startTime = this.startTime + this.pausedDuration;
                this.pausedDuration = 0L;
            }

            this.drawTime = System.currentTimeMillis();
        } else {
            this.pausedDuration = System.currentTimeMillis() - this.drawTime;
        }
    }
}
