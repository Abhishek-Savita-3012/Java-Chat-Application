package client;

import common.Constants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("       JAVA CHAT CLIENT");
        System.out.println("=================================");

        try {

            // Connect to the chat server
            Socket socket = new Socket(
                    Constants.SERVER_ADDRESS,
                    Constants.PORT
            );

            System.out.println("✓ Connected to the server.\n");

            // Create input stream from server
            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()
                            )
                    );

            // Create output stream to server
            PrintWriter writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            // Create separate threads for reading and writing
            ReadThread readThread =
                    new ReadThread(reader);

            WriteThread writeThread =
                    new WriteThread(writer);

            // Start both threads
            readThread.start();
            writeThread.start();

            // Wait until both threads finish
            readThread.join();
            writeThread.join();

            // Close socket
            socket.close();

            System.out.println("\nDisconnected from server.");

        }

        catch (IOException e) {

            System.out.println(
                    "Connection Error: " + e.getMessage()
            );

        }

        catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Client interrupted."
            );

        }

    }

}