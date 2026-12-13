package iscot.client.sensors;

import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.events.sensor_events.SensorEvent;
import iscot.events.sensor_events.TemperatureSensorEvent;

import java.util.List;

public class TemperatureSensor extends Sensor {

    public TemperatureSensor(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
    }

    @Override
    public List<Category> getCategories() {
        return List.of(Category.TEMPERATURE);
    }

    @Override
    protected SensorEvent createSensorEvent(double value) {
        return new TemperatureSensorEvent(getArea(), value);
    }

    @Override
    protected void createGUI() {
        super.createGUI("Temperatura", "\uD83C\uDF21", "ºC",
                0, 40, 0.5, 20);
    }
}
