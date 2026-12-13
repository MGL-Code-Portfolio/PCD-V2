package iscot.server;

import iscot.events.Event;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Topic {
    private static final int WAIT_PERIOD = 5000;

    private final TopicKey key;
    private final Queue<Event> queue = new LinkedList<>();
    private final List<ClientHandler> subscribers = new LinkedList<>();

    public Topic(TopicKey key) {
        this.key = key;
    }

    public void start() {
        new Thread(this::sendNotificationToAllSubscribers, "Topic " + key).start();
    }

    public synchronized void publish(Event e) {
        queue.add(e);
        notifyAll();
    }

    public synchronized void subscribe(ClientHandler client) {
        subscribers.add(client);
    }

    public synchronized void unsubscribe(ClientHandler client) {
        subscribers.remove(client);
    }

    private synchronized Event waitForHead() throws InterruptedException {
        while(queue.isEmpty()) {
            wait();
        }
        return queue.peek();
    }

    private synchronized List<ClientHandler> getSubscribers() {
        return new ArrayList<>(subscribers);
    }

    private synchronized void removeHead() {
        queue.remove();
    }

    private void sendNotificationToAllSubscribers() {
        try {
            while(true) {
                Event event = waitForHead();
                List<ClientHandler> subscribers = getSubscribers();

                ModifiedCountdownLatch latch = new ModifiedCountdownLatch(subscribers.size());
                for (ClientHandler subscriber : subscribers) {
                    new Thread(() -> {
                        try {
                            subscriber.sendObject(event);
                            latch.countdown();
                        } catch (IOException e) {
                            unsubscribe(subscriber);
                        }
                    }).start();
                }

                System.out.println("Espera pela remoção do evento " + event);
                latch.await(WAIT_PERIOD);

                removeHead();
                System.out.println("Removido: " + event);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
