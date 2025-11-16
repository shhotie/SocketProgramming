package com.multithread;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serSocket = new ServerSocket(9999);
        System.out.println("Started listening on port 9999");

        while (true) {
            System.out.println("Waiting for client...");
            Socket sock = serSocket.accept();

            // Create a new thread and assign it to socket to service a client
            System.out.println("Starting a thread which will service the client");
            new ServiceThread(sock).start();
        }
    }
}

