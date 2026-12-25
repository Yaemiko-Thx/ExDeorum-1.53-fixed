package thedarkcolour.exdeorum.blockentity.helper;

import net.minecraftforge.energy.EnergyStorage;

public class EnergyHelper extends EnergyStorage {
    public EnergyHelper(int capacity) {
        super(capacity);
    }

    public void setStoredEnergy(int energy) {
        this.energy = energy;
    }
}
