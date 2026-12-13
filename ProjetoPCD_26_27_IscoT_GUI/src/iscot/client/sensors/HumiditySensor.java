package iscot.client.sensors;

import java.util.List;

import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.events.sensor_events.HumiditySensorEvent;
import iscot.events.sensor_events.SensorEvent;

public class HumiditySensor extends Sensor {

	public HumiditySensor(String serverAddress, int serverPort, Areas area) {
		super(serverAddress, serverPort, area);
	}

	@Override
	public List<Category> getCategories() {
		return List.of(Category.HUMIDITY);
	}

	@Override
	protected SensorEvent createSensorEvent(double value) {
		return new HumiditySensorEvent(getArea(), value);
	}

	@Override
	protected void createGUI() {
		super.createGUI("Humidade", "\uD83D\uDCA7", "%",
				0, 100, 1, 50);
	}
}
