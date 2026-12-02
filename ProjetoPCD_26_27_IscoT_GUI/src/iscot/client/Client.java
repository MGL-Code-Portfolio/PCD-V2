package iscot.client;

import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.events.Event;
import iscot.events.RegistrationEvent;

import javax.swing.*;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketException;

import static java.lang.System.out;

public abstract class Client {
    private String serverAddress;
    private int serverPort;
    private Areas area;
    private Type type;
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private String deviceId;

    protected Client(String serverAddress, int serverPort, Areas area, Type type) {
        this.serverAddress = serverAddress;
        this.serverPort = serverPort;
        this.area = area;
        this.type = type;
    }

    public String getServerAddress() { return serverAddress; }
    public int getServerPort() { return serverPort; }
    public Areas getArea() { return area; }
    public Type getType() { return type; }
    public String getDeviceId(){ return deviceId;}

    protected abstract void createGUI();

    public void connect() throws IOException{

        socket = new Socket(serverAddress, serverPort);
        out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
        in = new ObjectInputStream(socket.getInputStream());
            System.out.println("ligado ao servidor " + serverAddress + ":" + serverPort);
    }


    public void register()
            throws IOException, ClassNotFoundException {

        RegistrationEvent event =
                new RegistrationEvent(area, type);

        out.writeObject(event);
        out.flush();

        Object response = in.readObject();

        if (response instanceof String id && !id.isBlank() && !id.startsWith("ERROR:")) {
            deviceId = id;

            System.out.println(
                    "Dispositivo registado com ID: " + deviceId
            );
        } else {
            throw new IOException(
                    "Resposta de registo inválida"
            );
        }
    }

    public synchronized void sendEvent(Event event)
            throws IOException {

        if (socket == null || socket.isClosed()
                || out == null || deviceId == null) {

            throw new IOException(
                    "Cliente não está ligado ou registado.");
        }

        out.writeObject(event);
        out.flush();

        System.out.println("Evento enviado: " + event);
    }


    private void receiveEvents() {

        try {
            while (!socket.isClosed()) {

                Object obj = in.readObject();

                if (obj instanceof Event event) {

                    System.out.println(
                            "Evento recebido: " + event);

                    handleEvent(event);

                } else {
                    System.out.println(
                            "Mensagem desconhecida: " + obj);
                }
            }

        } catch (EOFException | SocketException e) {

            System.out.println(
                    "Ligação ao servidor terminada.");

        } catch (IOException | ClassNotFoundException e) {

            System.err.println(
                    "Erro ao receber eventos: " +
                            e.getMessage());

        } finally {
            try {
                disconnect();
            } catch (IOException e) {
                System.err.println(
                        "Erro ao fechar ligação: " +
                                e.getMessage());
            }
        }
    }



    protected void handleEvent(Event event){

        System.out.println("A processar evento: " + event);
    }

    public void disconnect() throws IOException {

        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }


    public void start() {

        try {
            connect();

            register();

            SwingUtilities.invokeLater(this::createGUI);

            Thread receiver = new Thread(this::receiveEvents,"Receiver-" + deviceId);

            receiver.start();

        } catch (IOException | ClassNotFoundException e) {

            System.err.println("Erro ao iniciar cliente: " + e.getMessage());

            try {
                disconnect();
            } catch (IOException ex) {
                System.err.println("Erro ao fechar ligação: " + ex.getMessage());
            }
        }
    }
}
