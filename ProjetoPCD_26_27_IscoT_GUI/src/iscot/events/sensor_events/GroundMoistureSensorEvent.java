package iscot.events.sensor_events;

import iscot.enums.Areas;
import iscot.enums.Category;

public class GroundMoistureSensorEvent extends SensorEvent{
    public GroundMoistureSensorEvent(Areas area, double humidity) {
        super(area, humidity);
    }

    public Category getCategory() { return  Category.GROUND_MOISTURE; }

    @Override
    public String toString() {
        return super.toString() + " - Humidade do Chão: " + getValue() + " %";
    }
}
