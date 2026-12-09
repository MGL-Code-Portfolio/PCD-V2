package iscot.client.sensors;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import iscot.client.gui.SensorControl;
import iscot.enums.Areas;
import iscot.events.sensor_events.GroundMoistureSensorEvent;
import iscot.events.sensor_events.HumiditySensorEvent;
import iscot.events.sensor_events.SensorEvent;

public class HumiditySensor extends Sensor {

	public HumiditySensor(String serverAddress, int serverPort, Areas area) {
		super(serverAddress, serverPort, area);
	}

	protected SensorEvent createSensorEvent(double value) {
		return new HumiditySensorEvent(getArea(), value);
	}

	@Override
	protected void onValueChanged(double humidity) {
		super.onValueChanged(humidity);
	}

	@Override
	protected void createGUI() {
		createSensorWindow("Humidade", "\uD83D\uDCA7", "%",
				0, 2000, 10, 30);
	}
}
