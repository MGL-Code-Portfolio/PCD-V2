package iscot.server;

import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.enums.Type;
import iscot.events.RegistrationEvent;
import iscot.events.high_level.HighLevelOrderEvent;
import iscot.events.sensor_events.SensorEvent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ClientHandler implements Runnable {
    private final Server server;
    private final Socket socket;
    private ObjectInputStream in;
    private ObjectOutputStream out;

    private String deviceId;
    private Type type;
    private Areas area;
    private final List<Topic> subscribedTopics = new ArrayList<>();

    public ClientHandler(Server server, Socket socket) {
        this.server = server;
        this.socket = socket;
    }

    @Override
    public void run(){
        try (socket){
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();

            in = new ObjectInputStream(socket.getInputStream());

            if(!(in.readObject() instanceof RegistrationEvent registration)) {
                return;
            }

            type = registration.getType();
            area = registration.getArea();
            deviceId = server.newDeviceId();
            sendObject(deviceId);
            System.out.println("Registado " + this);

            subscribe(registration.getCategories());

            while(true) {
                Object obj = in.readObject();
                if(obj instanceof SensorEvent se) {
                    server.getTopic(Server.topicKey(se.getCategory(), Type.SENSOR, se.getArea())).publish(se);
                } else if (obj instanceof HighLevelOrderEvent hoe) {
                    server.getTopic(Server.topicKey(hoe.getCategory(), Type.DECIDER, hoe.getArea())).publish(hoe);
                }
            }

        } catch (Exception e) {
            System.out.println("Cliente desligado: " + this + ", " + e.getMessage());
        } finally {
            for(Topic topic : subscribedTopics){
                topic.unsubscribe(this);
            }
        }
    }

    private void subscribe(List<Category> categories) {
        Type source = switch (type) {
            case DECIDER -> Type.SENSOR;
            case ACTUATOR -> Type.DECIDER;
            default -> null;
        };

        if(source == null) {
            return;
        }

        for (Category category : categories) {
            Topic topic = server.getTopic(Server.topicKey(category, source, area));
            topic.subscribe(this);
            subscribedTopics.add(topic);
        }
    }

    public synchronized void sendObject(Object obj) throws IOException {
        out.writeObject(obj);
        out.flush();
        out.reset();
    }

    @Override
    public String toString(){
        return "ClientHandler: " + type + ", " + area + ", de id " + deviceId;
    }
}
