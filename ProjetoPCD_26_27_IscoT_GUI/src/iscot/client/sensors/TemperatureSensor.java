package iscot.client.sensors;

import iscot.client.gui.SensorControl;
import iscot.enums.Areas;
import iscot.events.sensor_events.SensorEvent;
import iscot.events.sensor_events.TemperatureSensorEvent;

public class TemperatureSensor extends Sensor {

    public TemperatureSensor(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
    }

    protected SensorEvent createSensorEvent(double value) {
        return new TemperatureSensorEvent(getArea(), value);
    }

    @Override
    protected void onValueChanged(double temperature) {
        super.onValueChanged(temperature);
    }

    @Override
    protected void createGUI() {
        createSensorWindow("Temperatura", "\uD83C\uDF21", "ºC",
                0, 2000, 10, 30);
    }
}
