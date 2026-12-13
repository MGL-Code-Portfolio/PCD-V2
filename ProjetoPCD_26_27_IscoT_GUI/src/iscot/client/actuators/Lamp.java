
package iscot.client.actuators;

import javax.swing.JComponent;

import iscot.client.gui.LightIcon;
import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.events.Event;
import iscot.events.high_level.AreaLightingOrderEvent;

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

    //Isto permite que a mesma Lamp consiga receber diferentes objetos, mas apenas reaja aos eventos
    // de iluminação destinados à sua área.
    @Override
    protected void handleEvent(Event event) {
        if (event instanceof AreaLightingOrderEvent order
                && order.getArea() == getArea()) {

            javax.swing.SwingUtilities.invokeLater(() -> {
                if (lamp != null) {
                    lamp.setLigada(order.getIsOn());
                    lamp.repaint();
                }
            });
        }
    }
}
