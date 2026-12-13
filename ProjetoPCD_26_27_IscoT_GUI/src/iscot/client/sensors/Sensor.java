package iscot.client.sensors;

import iscot.client.Client;
import iscot.client.gui.SensorControl;
import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.events.sensor_events.SensorEvent;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public abstract class Sensor extends Client {

    protected Sensor(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area, Type.SENSOR);
    }

    protected abstract SensorEvent createSensorEvent(double value);

    protected void onValueChanged(double value) {
        SensorEvent event = createSensorEvent(value);
        System.out.println(event);

        try {
            sendEvent(event);
        } catch (IOException e) {
            System.err.println("Error ao enviar leitura para o server: " + e.getMessage());
        }
    }

    protected void createGUI(String name, String icon, String unit,
                                      double min, double max, double step, double initial) {
        SensorControl sensorControl = new SensorControl(icon, name + " - " + getArea(), unit,
                min, max, step, initial,
                this::onValueChanged);

        JFrame window = new JFrame(name + " em " + getArea());
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        window.setContentPane(sensorControl);
        window.pack();
        window.setVisible(true);
    }
}
