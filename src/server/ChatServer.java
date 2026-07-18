package server;

import common.Constants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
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

            System.out.println("Server started.");
            System.out.println("Listening on port " + Constants.PORT);
            System.out.println("Waiting for client...\n");

            Socket clientSocket =
                    serverSocket.accept();

            System.out.println("Client Connected!");
            System.out.println(clientSocket.getInetAddress());

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    clientSocket.getInputStream()
                            )
                    );

            PrintWriter writer =
                    new PrintWriter(
                            clientSocket.getOutputStream(),
                            true
                    );

            while (true) {

                String message = reader.readLine();

                if (message == null) {
                    break;
                }

                if (message.equalsIgnoreCase("exit")) {

                    System.out.println("Client disconnected.");

                    writer.println("Goodbye!");

                    break;

                }

                System.out.println("Client : " + message);

                writer.println("Server received: " + message);

            }

            reader.close();
            writer.close();
            clientSocket.close();
            serverSocket.close();

            System.out.println("Server stopped.");

        }

        catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}