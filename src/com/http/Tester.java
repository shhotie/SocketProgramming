package com.http;

import java.net.ServerSocket;
import java.net.Socket;

public class Tester {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("Server started on port 8080");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Waiting for client ...");
                // You can call getRequest(socket) here to process incoming data
            }
        } catch (Exception e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}

