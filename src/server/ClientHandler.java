package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class ClientHandler extends Thread {

    // Thread-safe counter for assigning unique client IDs
    private static final AtomicInteger clientCounter = new AtomicInteger(1);

    // Thread-safe list of connected clients
    private static final CopyOnWriteArrayList<ClientHandler> clients =
            new CopyOnWriteArrayList<>();

    private final Socket socket;
    private final int clientId;

    private BufferedReader reader;
    private PrintWriter writer;

    private String username;

    public ClientHandler(Socket socket) {

        this.socket = socket;
        this.clientId = clientCounter.getAndIncrement();

    }

    // Broadcast a message to every connected client
    private void broadcast(String message) {

        for (ClientHandler client : clients) {

            if (client.writer != null) {
                client.writer.println(message);
            }

        }

    }

    @Override
    public void run() {

        try {

            reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );

            // Ask client for username
            writer.println("Enter your username:");

            username = reader.readLine();

            if (username == null || username.trim().isEmpty()) {
                username = "Client-" + clientId;
            }

            // Add this client to the connected clients list
            clients.add(this);

            System.out.println(username + " joined the server.");

            writer.println("=================================");
            writer.println("Welcome " + username + "!");
            writer.println("Type 'exit' to leave the chat.");
            writer.println("=================================");

            // Notify everyone
            broadcast(username + " joined the chat.");

            while (true) {

                String message = reader.readLine();

                if (message == null) {
                    break;
                }

                if (message.equalsIgnoreCase("exit")) {

                    writer.println("Disconnecting...");

                    break;

                }

                System.out.println("[" + username + "] : " + message);

                broadcast(username + " : " + message);

            }

        }

        catch (IOException e) {

            System.out.println(
                    "Connection lost with " + username
            );

        }

        finally {

            clients.remove(this);

            if (username != null) {

                broadcast(username + " left the chat.");

                System.out.println(
                        username + " disconnected."
                );

            }

            try {

                if (reader != null)
                    reader.close();

                if (writer != null)
                    writer.close();

                if (socket != null && !socket.isClosed())
                    socket.close();

            }

            catch (IOException e) {

                System.out.println(
                        "Error closing resources: "
                                + e.getMessage()
                );

            }

        }

    }

}