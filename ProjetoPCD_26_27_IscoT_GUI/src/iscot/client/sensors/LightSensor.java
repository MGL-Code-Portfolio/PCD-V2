package iscot.client.sensors;

import iscot.client.gui.SensorControl;
import iscot.enums.Areas;
import iscot.events.sensor_events.LightSensorEvent;
import iscot.events.sensor_events.SensorEvent;

public class LightSensor extends Sensor {

    public LightSensor(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
    }

    protected SensorEvent createSensorEvent(double value) {
        return new LightSensorEvent(getArea(), value);
    }

    @Override
    protected void onValueChanged(double value) {
        super.onValueChanged(value);
    }

    @Override
    protected void createGUI() {
        createSensorWindow("Luz", "☀", "lux",
                0, 2000, 10, 30);
    }
}
