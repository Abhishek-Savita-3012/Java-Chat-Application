package server;

import common.Constants;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      JAVA CHAT SERVER");
        System.out.println("=================================");

        try {

            ServerSocket serverSocket =
                    new ServerSocket(Constants.PORT);

            System.out.println("Server started successfully.");
            System.out.println("Listening on port " + Constants.PORT);

            while (true) {

                System.out.println("\nWaiting for new client...");

                Socket clientSocket =
                        serverSocket.accept();

                // Create a new thread for the connected client
                ClientHandler handler =
                        new ClientHandler(clientSocket);

                // Start the client thread
                handler.start();

            }

        } catch (IOException e) {

            System.out.println("Server Error: " + e.getMessage());

        }

    }

}