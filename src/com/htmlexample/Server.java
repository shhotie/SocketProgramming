package com.htmlexample;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(8000);
        ExecutorService executor = Executors.newFixedThreadPool(5);

        System.out.println("Server started on port 8000");

        while (true) {
            System.out.println("Waiting for client...");
            Socket socket = serverSocket.accept();
            System.out.println("Client submitted from: " + socket.getInetAddress());

            executor.submit(new ServiceRequestTask(socket));
        }
    }
}
