package com.tcp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

/**
 * Simple TCP Client Example
 */
public class Client {

    public static void main(String[] args) {
        try (Socket socket = new Socket("127.0.0.1", 9999)) {
            System.out.println("Connected to server...");

            // 1. Get input and output streams
            InputStream input = socket.getInputStream();
            OutputStream output = socket.getOutputStream();

            // 2. Send message to the server
            String message = "Hello from Client!";
            output.write(message.getBytes());
            output.flush();
            System.out.println("Message sent to server: " + message);

            // 3. Receive response from server
            byte[] buffer = new byte[1024];
            int bytesRead = input.read(buffer);
            if (bytesRead != -1) {
                String response = new String(buffer, 0, bytesRead).trim();
                System.out.println("Received from server: " + response);
            }

            // 4. Close connection (auto-closed by try-with-resources)
            System.out.println("Connection closed.");

        } catch (UnknownHostException e) {
            System.err.println("Unknown host: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("I/O Error: " + e.getMessage());
        }
    }
}
