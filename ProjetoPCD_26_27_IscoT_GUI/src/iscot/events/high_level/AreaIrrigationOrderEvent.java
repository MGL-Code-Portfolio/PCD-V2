package iscot.events.high_level;

import iscot.enums.Areas;
import iscot.enums.Category;

public class AreaIrrigationOrderEvent extends HighLevelOrderEvent {
    private boolean isOn;

    public AreaIrrigationOrderEvent(Areas area, boolean isOn) {
        super(area);
        this.isOn = isOn;
    }

    public boolean getIsOn() { return isOn; }

    public Category getCategory() { return Category.GROUND_MOISTURE; }

    @Override
    public String toString() {
        return super.toString() + " - Ordem: " + (isOn ? "ligar" : "desligar") + " irrigação";
    }
}
