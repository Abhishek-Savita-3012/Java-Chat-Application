package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClientHandler extends Thread {

    // Thread-safe counter for assigning unique client IDs
    private static final AtomicInteger clientCounter = new AtomicInteger(1);

    // Thread-safe list of connected clients
    private static final CopyOnWriteArrayList<ClientHandler> clients =
            new CopyOnWriteArrayList<>();

    // Time format for chat messages
    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm:ss");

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
            writer.println("[SERVER] Enter your username:");

            username = reader.readLine();

            if (username == null || username.trim().isEmpty()) {
                username = "Client-" + clientId;
            }

            // Add this client to the connected clients list
            clients.add(this);

            System.out.println(
                    "[INFO] "
                            + username
                            + " connected from "
                            + socket.getInetAddress()
            );

            writer.println();
            writer.println("=========================================");
            writer.println("        JAVA CHAT APPLICATION");
            writer.println("=========================================");
            writer.println();
            writer.println("Welcome, " + username);
            writer.println();
            writer.println("You are now connected to the server.");
            writer.println();
            writer.println("Commands:");
            writer.println("-----------------------------------------");
            writer.println("Type any message and press Enter to chat.");
            writer.println("Type 'exit' to disconnect.");
            writer.println("-----------------------------------------");
            writer.println();
            writer.println("Enjoy chatting!");
            writer.println("=========================================");
            writer.println();

            // Notify everyone
            broadcast("[SERVER]" + username + " joined the chat.");

            while (true) {

                String message = reader.readLine();

                if (message == null) {
                    break;
                }

                if (message.equalsIgnoreCase("exit")) {

                    writer.println("[SERVER] Disconnecting...");

                    break;

                }

                System.out.println(
                        "[MESSAGE] "
                                + username
                                + " : "
                                + message
                );

                String time = LocalTime.now().format(TIME_FORMAT);

                broadcast(
                        "[" + time + "] "
                                + username
                                + " : "
                                + message
                );

            }

        }

        catch (IOException e) {

            System.out.println(
                    "[ERROR] Connection lost with "
                            + username
                            + "."
            );

        }

        finally {

            clients.remove(this);

            if (username != null) {

                broadcast("[SERVER]" + username + " left the chat.");

                System.out.println(
                        "[INFO] "
                                + username
                                + " disconnected."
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
                        "[ERROR] Failed to close resources: "
                                + e.getMessage()
                );

            }

        }

    }

}