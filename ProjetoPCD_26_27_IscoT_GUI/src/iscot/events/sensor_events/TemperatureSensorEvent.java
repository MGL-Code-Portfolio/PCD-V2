package iscot.events.sensor_events;

import iscot.enums.Areas;
import iscot.enums.Category;

public class TemperatureSensorEvent extends SensorEvent {
    public TemperatureSensorEvent(Areas area, double temperature) {
        super(area, temperature);
    }

    public Category getCategory() { return  Category.TEMPERATURE; }

    @Override
    public String toString() {
        return super.toString() + " - Temperatura: " + getValue() + " ºC";
    }
}
