
package iscot.client.actuators;

import javax.swing.JComponent;

import iscot.client.gui.ACIcon;
import iscot.enums.AirConditioningMode;
import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.events.high_level.AreaTemperatureOrderEvent;
import iscot.events.high_level.HighLevelOrderEvent;

import java.util.List;

public class AirConditioner extends Actuator {
    private ACIcon airConditioner;

    public AirConditioner(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
    }

    public List<Category> getCategories() {
        return List.of(Category.TEMPERATURE, Category.HUMIDITY);
    }

    @Override
    protected JComponent createComponent() {
        airConditioner = new ACIcon();
        return airConditioner;
    }

    @Override
    protected String getActuatorName() {
        return "Ar Condicionado";
    }

    @Override
    protected void handleOrder(HighLevelOrderEvent order) {
        AirConditioningMode current = airConditioner.getModo();

        if(order instanceof AreaTemperatureOrderEvent temperature) {
            if(temperature.getMode() == AirConditioningMode.Desligado
                    && current == AirConditioningMode.Ventilação) {
                return;
            }
            if(temperature.getMode() != AirConditioningMode.Desligado) {
                airConditioner.setTemperatura(temperature.getTemperature());
            }

            airConditioner.setModo(temperature.getMode());
            addToHistory("Ar Condicionado: " + temperature.getMode());
        }
    }
}
