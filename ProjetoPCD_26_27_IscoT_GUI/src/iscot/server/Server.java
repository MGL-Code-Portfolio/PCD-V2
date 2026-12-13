package iscot.server;

import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.enums.Type;
import iscot.events.Event;
import iscot.events.high_level.HighLevelOrderEvent;
import iscot.events.sensor_events.SensorEvent;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Server {
    private static final int PORT = 12345;

    private final Map<String, Topic> topics = new HashMap<>();
    private int nextDeviceId = 1;

    public Server() {
        for (Category cat : Category.values()) {
            for (Type type : List.of(Type.SENSOR, Type.DECIDER)) {
                for (Areas area : Areas.values()) {
                    String key = topicKey(cat, type, area);
                    topics.put(key, new Topic(key));
                }
            }
        }
    }

    public static String topicKey(Category cat, Type type, Areas area) {
        return cat + "/" + type + "/" + area;
    }

    public Topic getTopic(String key) {
        return topics.get(key);
    }

    public Topic getTopicFor(Event event) {
        Category category;
        if(event instanceof SensorEvent sensorEvent) {
            category = sensorEvent.getCategory();
        } else if (event instanceof HighLevelOrderEvent orderEvent) {
            category = orderEvent.getCategory();
        } else {
            throw new IllegalArgumentException("Invalid event type" + event);
        }
        return getTopic(topicKey(category, event.getType(), event.getArea()));
    }

    public synchronized String newDeviceId() {
        return String.valueOf(nextDeviceId++);
    }

    public void startServing() throws IOException {
        for (Topic topic : topics.values()) {
            topic.start();
        }

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor IscoT inicializado na porta " + PORT);
            while (true) {
                Socket socket = serverSocket.accept();
                ClientHandler handler = new ClientHandler(this, socket);

                Thread thread = new Thread(handler);
                thread.start();
            }
        }
    }

    public static void main(String[] args) {
        try {
            new Server().startServing();
        } catch (IOException e) {
            System.err.println("Erro ao inicializar o servidor.");
        }
    }
}

