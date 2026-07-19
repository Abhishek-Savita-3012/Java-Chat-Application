package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler extends Thread {

    // Counter to assign a unique ID to each client
    private static int clientCounter = 1;

    // Shared list of all connected clients
    private static final ArrayList<ClientHandler> clients = new ArrayList<>();

    private final Socket socket;
    private final int clientId;

    // Make writer an instance variable so broadcast() can use it
    private PrintWriter writer;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        this.clientId = clientCounter++;
    }

    // Send a message to every connected client
    private void broadcast(String message) {

        for (ClientHandler client : clients) {
            client.writer.println(message);
        }

    }

    @Override
    public void run() {

        System.out.println("Client-" + clientId + " connected.");

        clients.add(this);

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()
                            )
                    );

            writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            // Notify everyone that a new client joined
            broadcast("Client-" + clientId + " joined the chat.");

            while (true) {

                String message = reader.readLine();

                // Client closed connection unexpectedly
                if (message == null) {
                    break;
                }

                // Client wants to disconnect
                if (message.equalsIgnoreCase("exit")) {

                    writer.println("Goodbye! Disconnecting from server...");

                    break;

                }

                // Display message on server console
                System.out.println(
                        "[Client-" + clientId + "] : " + message
                );

                // Broadcast message to all connected clients
                broadcast(
                        "[Client-" + clientId + "] : " + message
                );

            }

            // Notify everyone before removing this client
            broadcast("Client-" + clientId + " left the chat.");

            clients.remove(this);

            reader.close();
            writer.close();
            socket.close();

            System.out.println(
                    "Client-" + clientId + " disconnected."
            );

        }

        catch (IOException e) {

            System.out.println(
                    "Error with Client-" + clientId +
                            ": " + e.getMessage()
            );

        }

    }

}