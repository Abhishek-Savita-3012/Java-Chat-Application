package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler extends Thread {

    // Counter to assign unique IDs
    private static int clientCounter = 1;

    // List of connected clients
    private static final ArrayList<ClientHandler> clients = new ArrayList<>();

    private final Socket socket;
    private final int clientId;

    private PrintWriter writer;
    private BufferedReader reader;

    // Username of the client
    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        this.clientId = clientCounter++;
    }

    // Broadcast message to all connected clients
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
                    new InputStreamReader(
                            socket.getInputStream()
                    )
            );

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );

            // Ask user for username
            writer.println("Enter your username:");

            username = reader.readLine();

            // Default username if blank
            if (username == null || username.trim().isEmpty()) {
                username = "Client-" + clientId;
            }

            // Add client AFTER initialization
            clients.add(this);

            System.out.println(username + " joined the server.");

            writer.println("Welcome " + username + "!");

            broadcast(username + " joined the chat.");

            while (true) {

                String message = reader.readLine();

                if (message == null) {
                    break;
                }

                if (message.equalsIgnoreCase("exit")) {

                    writer.println("Goodbye! Disconnecting from server...");

                    break;

                }

                System.out.println("[" + username + "] : " + message);

                broadcast(username + ": " + message);

            }

            // Remove before announcing departure
            clients.remove(this);

            broadcast(username + " left the chat.");

            reader.close();
            writer.close();
            socket.close();

            System.out.println(username + " disconnected.");

        }

        catch (IOException e) {

            System.out.println(
                    "Error with " + username + ": " + e.getMessage()
            );

        }

    }

}