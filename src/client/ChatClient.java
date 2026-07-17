package client;

import common.Constants;

import java.io.IOException;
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

            System.out.println("Connected Successfully!");

            Scanner scanner =
                    new Scanner(System.in);

            PrintWriter writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            System.out.print("Enter Message : ");

            String message =
                    scanner.nextLine();

            writer.println(message);

            writer.close();
            scanner.close();
            socket.close();

        }

        catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}