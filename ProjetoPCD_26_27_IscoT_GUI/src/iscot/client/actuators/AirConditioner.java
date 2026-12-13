
package iscot.client.actuators;

import javax.swing.JComponent;

import iscot.client.gui.ACIcon;
import iscot.enums.Areas;
import iscot.enums.Category;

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
}
