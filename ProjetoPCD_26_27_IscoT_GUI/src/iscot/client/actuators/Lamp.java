
package iscot.client.actuators;

import javax.swing.JComponent;

import iscot.client.gui.LightIcon;
import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.events.high_level.AreaLightingOrderEvent;
import iscot.events.high_level.HighLevelOrderEvent;

import java.util.List;

public class Lamp extends Actuator {
    private LightIcon lamp;

    public Lamp(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
    }

    public List<Category> getCategories() {
        return List.of(Category.LIGHT);
    }

    @Override
    protected JComponent createComponent() {
        lamp = new LightIcon();
        return lamp;
    }

    @Override
    protected String getActuatorName() {
        return "Lâmpada";
    }

    @Override
    protected void handleOrder(HighLevelOrderEvent order) {
        if (order instanceof AreaLightingOrderEvent lighting) {
            lamp.setLigada(lighting.getIsOn());

            if(lighting.getIsOn()) {
                addToHistory("Lâmpada ligada");
            } else {
                addToHistory("Lâmpada desligada");
            }
        }
    }
}
