package iscot.server;

import iscot.events.Event;
import iscot.events.RegistrationEvent;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.UUID;


public class ClientHandler implements Runnable{

    private final Socket socket;

    public ClientHandler(Socket socket){
        this.socket = socket;
    }

    @Override
    public void run(){

        try (Socket connection = socket){

            ObjectOutputStream out = new ObjectOutputStream(connection.getOutputStream());

            out.flush();

            ObjectInputStream in = new ObjectInputStream(connection.getInputStream());

            Object obj = in.readObject();

            if (!(obj instanceof RegistrationEvent)) {

                out.writeObject("ERROR: Registo inválido");
                out.flush();

                return;
            }

            RegistrationEvent registration =
                    (RegistrationEvent) obj;

            if (registration.getArea() == null
                    || registration.getType() == null) {

                out.writeObject("ERROR: Registo inválido");
                out.flush();

                return;
            }

            String deviceId =
                    UUID.randomUUID().toString();

            System.out.println(
                    "Novo dispositivo registado!");

            System.out.println(registration);
            System.out.println("ID: " + deviceId);

            out.writeObject(deviceId);
            out.flush();

            // FASE 5 - Receber eventos
            while (true) {

                Object message = in.readObject();

                if (message instanceof Event) {

                    Event event = (Event) message;

                    System.out.println(
                            "Evento recebido do cliente " +
                                    deviceId + ": " + event);

                    // Teste temporário:
                    // devolver o evento ao mesmo cliente
                    out.writeObject(event);
                    out.flush();

                    System.out.println(
                            "Evento devolvido ao cliente " +
                                    deviceId);

                } else {

                    System.out.println(
                            "Mensagem desconhecida recebida.");
                }
            }

        } catch (EOFException e) {

            System.out.println("Cliente desligado.");

        } catch (IOException | ClassNotFoundException e) {

            System.err.println(
                    "Erro na ligação: " +
                            e.getMessage());
        }
    }
}
