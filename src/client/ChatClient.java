package client;

import common.Constants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("       JAVA CHAT CLIENT");
        System.out.println("=================================");

        try {

            Socket socket =
                    new Socket(
                            Constants.SERVER_ADDRESS,
                            Constants.PORT
                    );

            System.out.println("Connected Successfully!\n");

            Scanner scanner =
                    new Scanner(System.in);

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

                System.out.print("You : ");

                String message = scanner.nextLine();

                writer.println(message);

                String response = reader.readLine();

                System.out.println(response);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

            }

            reader.close();
            writer.close();
            scanner.close();
            socket.close();

            System.out.println("Disconnected from server.");

        }

        catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}