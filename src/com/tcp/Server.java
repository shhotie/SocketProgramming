package com.tcp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Simple TCP Server Example
 */
public class Server {

    public static void main(String[] args) {
        // Use try-with-resources to ensure resources are closed automatically
        try (ServerSocket serverSocket = new ServerSocket(9999)) {
            System.out.println("Server started. Waiting for client connection on port 9999...");

            // 1. Wait for client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected: " + socket.getInetAddress());

            // 2. Get input and output streams
            InputStream input = socket.getInputStream();
            OutputStream output = socket.getOutputStream();

            // 3. Read data from client
            byte[] buffer = new byte[1024];
            int bytesRead = input.read(buffer);
            if (bytesRead != -1) {
                String message = new String(buffer, 0, bytesRead).trim();
                System.out.println("Received from client: " + message);
            }

            // 4. Send a reply to client
            String response = "Hello from Server!";
            output.write(response.getBytes());
            System.out.println("Response sent to client.");

            // 5. Close client socket
            socket.close();
            System.out.println("Client connection closed.");

        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
