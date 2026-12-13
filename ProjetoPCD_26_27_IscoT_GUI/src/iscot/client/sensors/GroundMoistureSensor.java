package iscot.client.sensors;

import iscot.client.gui.SensorControl;
import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.events.sensor_events.GroundMoistureSensorEvent;
import iscot.events.sensor_events.SensorEvent;

import java.util.List;

public class GroundMoistureSensor extends Sensor {

    public GroundMoistureSensor(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
    }

    public List<Category> getCategories() {
        return List.of(Category.GROUND_MOISTURE);
    }

    protected SensorEvent createSensorEvent(double value) {
        return new GroundMoistureSensorEvent(getArea(), value);
    }

    @Override
    protected void onValueChanged(double humidity) {
        super.onValueChanged(humidity);
    }

    @Override
    protected void createGUI() {
        super.createGUI("Humidade do solo", "\uD83C\uDF31", "%",
                0, 2000, 10, 30);
    }
}
