package server;

import common.Constants;

import java.io.*;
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

            String message =
                    reader.readLine();

            System.out.println("\nClient : " + message);

            writer.println("Hello Client! Message received successfully.");

            reader.close();
            writer.close();
            clientSocket.close();
            serverSocket.close();

        }

        catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}