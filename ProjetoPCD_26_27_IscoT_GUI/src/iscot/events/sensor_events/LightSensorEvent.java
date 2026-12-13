package iscot.events.sensor_events;

import iscot.enums.Areas;
import iscot.enums.Category;

public class LightSensorEvent extends SensorEvent {
    public LightSensorEvent(Areas area, double luminosity) {
        super(area, luminosity);
    }

    public Category getCategory() { return  Category.LIGHT; }

    @Override
    public String toString() {
        return super.toString() + " - Luz: " + getValue() + " lux";
    }
}
