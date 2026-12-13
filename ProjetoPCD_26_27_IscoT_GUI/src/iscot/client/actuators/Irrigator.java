
package iscot.client.actuators;

import javax.swing.JComponent;

import iscot.enums.Areas;
import iscot.client.gui.IrrigationIcon;
import iscot.enums.Category;

import java.util.List;

public class Irrigator extends Actuator {
    private IrrigationIcon irrigator;

    public Irrigator(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
    }

    public List<Category> getCategories() {
        return List.of(Category.GROUND_MOISTURE);
    }

    @Override
    protected JComponent createComponent() {
        irrigator = new IrrigationIcon();
        return irrigator;
    }

    @Override
    protected String getActuatorName() {
        return "Irrigador";
    }
}
