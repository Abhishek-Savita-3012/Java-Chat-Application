package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {

    // Counter to assign a unique ID to each client
    private static int clientCounter = 1;

    private final Socket socket;
    private final int clientId;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        this.clientId = clientCounter++;
    }

    @Override
    public void run() {

        System.out.println("Client-" + clientId + " connected.");

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()
                            )
                    );

            PrintWriter writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            while (true) {

                String message = reader.readLine();

                // Client closed the connection unexpectedly
                if (message == null) {
                    break;
                }

                // Client wants to disconnect
                if (message.equalsIgnoreCase("exit")) {

                    writer.println("Goodbye! Disconnecting from server...");

                    break;

                }

                // Display received message on the server console
                System.out.println(
                        "[Client-" + clientId + "] : " + message
                );

                // Send acknowledgement back to the client
                writer.println(
                        "[Server] Received from Client-" +
                                clientId + ": " + message
                );

            }

            reader.close();
            writer.close();
            socket.close();

            System.out.println("Client-" + clientId + " disconnected.");

        }

        catch (IOException e) {

            System.out.println(
                    "Error with Client-" + clientId + ": " + e.getMessage()
            );

        }

    }

}