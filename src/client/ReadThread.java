package client;

import java.io.BufferedReader;
import java.io.IOException;

public class ReadThread extends Thread {

    // Reads messages sent by the server
    private final BufferedReader reader;

    public ReadThread(BufferedReader reader) {

        this.reader = reader;

    }

    @Override
    public void run() {

        try {

            String message;

            // Keep listening for messages from the server
            while ((message = reader.readLine()) != null) {

                System.out.println(message);

            }

        }

        catch (IOException e) {

            System.out.println(
                    "Disconnected from server."
            );

        }

    }

}