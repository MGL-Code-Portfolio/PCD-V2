
package iscot.client.actuators;

import javax.swing.JComponent;

import iscot.enums.Areas;
import iscot.client.gui.VentilatorIcon;
import iscot.enums.Category;
import iscot.events.high_level.AreaVentilationOrderEvent;
import iscot.events.high_level.HighLevelOrderEvent;

import java.util.List;

public class Ventilator extends Actuator {
	private VentilatorIcon ventilator;

	public Ventilator(String serverAddress, int serverPort, Areas area) {
		super(serverAddress, serverPort, area);
	}

	public List<Category> getCategories() {
		return List.of(Category.HUMIDITY);
	}

	@Override
	protected JComponent createComponent() {
		ventilator = new VentilatorIcon();
		return ventilator;
	}

	@Override
	protected String getActuatorName() {
		return "Ventilador";
	}

	@Override
	protected void handleOrder(HighLevelOrderEvent order) {
		if (order instanceof AreaVentilationOrderEvent ventilation) {
			ventilator.setLigado(ventilation.getIsOn());

			if(ventilation.getIsOn()) {
				addToHistory("Ventilador ligado");
			} else {
				addToHistory("Ventilador desligado");
			}
		}
	}
}
