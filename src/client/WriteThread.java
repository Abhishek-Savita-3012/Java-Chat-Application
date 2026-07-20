package client;

import java.io.PrintWriter;
import java.util.Scanner;

public class WriteThread extends Thread {

    // Sends messages to the server
    private final PrintWriter writer;

    // Reads input from the keyboard
    private final Scanner scanner;

    public WriteThread(PrintWriter writer) {

        this.writer = writer;
        this.scanner = new Scanner(System.in);

    }

    @Override
    public void run() {

        try {

            while (true) {

                String message = scanner.nextLine();

                writer.println(message);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

            }

        }

        finally {

            scanner.close();

        }

    }

}