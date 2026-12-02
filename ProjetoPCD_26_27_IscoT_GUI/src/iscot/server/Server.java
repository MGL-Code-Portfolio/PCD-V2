package iscot.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class Server {

    public static void main(String[] args) {

        int port = 12345;

        try (ServerSocket server = new ServerSocket(port)) {

            System.out.println("Servidor IscoT inicializado na porta " + port);

            while (true) {

                Socket socket = server.accept();

                System.out.println("Novo clinte ligado");

                ClientHandler handler = new ClientHandler(socket);

                Thread thread = new Thread(handler);
                thread.start();
            }

        } catch (IOException e) {
            e.printStackTrace();

        }
    }
}

