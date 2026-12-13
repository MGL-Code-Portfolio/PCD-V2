
package iscot.client.actuators;

import javax.swing.JComponent;

import iscot.enums.Areas;
import iscot.client.gui.IrrigationIcon;
import iscot.enums.Category;
import iscot.events.high_level.AreaIrrigationOrderEvent;
import iscot.events.high_level.HighLevelOrderEvent;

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

    @Override
    protected void handleOrder(HighLevelOrderEvent order) {
        if(order instanceof AreaIrrigationOrderEvent irrigation) {
            irrigator.setAtiva(irrigation.getIsOn());

            if(irrigation.getIsOn()) {
                addToHistory("Rega ligada");
            } else {
                addToHistory("Rega desligada");
            }

        }
    }
}
