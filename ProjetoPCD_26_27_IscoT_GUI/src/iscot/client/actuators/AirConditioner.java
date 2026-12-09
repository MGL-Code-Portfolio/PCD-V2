
package iscot.client.actuators;

import javax.swing.JComponent;

import iscot.client.gui.ACIcon;
import iscot.enums.Areas;

public class AirConditioner extends Actuator {
    private ACIcon airConditioner;

    public AirConditioner(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area);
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
