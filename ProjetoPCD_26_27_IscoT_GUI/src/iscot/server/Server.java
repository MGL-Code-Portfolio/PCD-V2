package iscot.server;

import iscot.enums.Areas;
import iscot.enums.Category;
import iscot.enums.Type;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Server {
    private static final int PORT = 12345;

    private final Map<TopicKey, Topic> topics = new HashMap<>();
    private int nextDeviceId = 1;

    public Server() {
        for (Category cat : Category.values()) {
            for (Type type : List.of(Type.SENSOR, Type.DECIDER)) {
                for (Areas areas : Areas.values()) {
                    TopicKey key = new TopicKey(cat, type, areas);
                    topics.put(key, new Topic(key));
                }
            }
        }
    }

    public Topic getTopic(TopicKey key) {
        return topics.get(key);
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

