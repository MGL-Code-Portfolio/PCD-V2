package iscot.client.sensors;

import iscot.client.gui.SensorControl;
import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.events.sensor_events.LightSensorEvent;
import iscot.events.sensor_events.SensorEvent;

import java.util.List;

public class LightSensor extends Sensor {

    public LightSensor(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
    }

    public List<Category> getCategories() {
        return List.of(Category.LIGHT);
    }

    protected SensorEvent createSensorEvent(double value) {
        return new LightSensorEvent(getArea(), value);
    }

    @Override
    protected void onValueChanged(double value) {
        super.onValueChanged(value);
    }

    protected void createGUI() {
        super.createGUI("Luz", "☀", "lux",
                0, 2000, 10, 30);
    }
}
