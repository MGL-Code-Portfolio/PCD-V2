package iscot.events.sensor_events;

import iscot.enums.Areas;
import iscot.enums.Category;

public class HumiditySensorEvent extends SensorEvent {
    public HumiditySensorEvent(Areas area, double humidity) {
        super(area, humidity);
    }

    public Category getCategory() { return  Category.HUMIDITY; }

    @Override
    public String toString() {
        return super.toString() + " - Humidade: " + getValue() + " %";
    }
}
