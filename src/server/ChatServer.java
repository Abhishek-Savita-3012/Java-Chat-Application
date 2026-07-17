package server;

import common.Constants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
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

            String message =
                    reader.readLine();

            System.out.println("\nMessage Received:");
            System.out.println(message);

            reader.close();
            clientSocket.close();
            serverSocket.close();

        }

        catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}