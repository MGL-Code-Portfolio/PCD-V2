
package iscot.client.actuators;

import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

import iscot.client.Client;
import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.events.Event;
import iscot.events.high_level.HighLevelOrderEvent;

public abstract class Actuator extends Client {
    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final DefaultListModel<String> history = new DefaultListModel<>();

    protected Actuator(String serverAddress, int serverPort, Areas area) {
        super(serverAddress, serverPort, area, Type.ACTUATOR);
    }

    protected abstract JComponent createComponent();

    protected abstract String getActuatorName();

    protected abstract void handleOrder(HighLevelOrderEvent order);

    @Override
    protected void handleEvent(Event event) {
        if(event instanceof HighLevelOrderEvent order) {
            SwingUtilities.invokeLater(() -> handleOrder(order));
        }
    }

    protected void addToHistory(String action) {
        String line = action + " - " + LocalDateTime.now().format(DTF);
        history.addElement(line);
        System.out.println(line);
    }

    public void createGUI() {
        JScrollPane historyPanel = new JScrollPane(new JList<>(history));
        historyPanel.setPreferredSize(new Dimension(250, 120));

        JFrame window = new JFrame(getActuatorName() + " em " + getArea());
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        JComponent component = createComponent();
        panel.add(component, BorderLayout.CENTER);
        panel.add(historyPanel, BorderLayout.SOUTH);

        window.setContentPane(panel);
        window.pack();
        window.setVisible(true);
    }
}
