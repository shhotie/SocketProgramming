package com.singlethreadproblem;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws IOException {
        QuoteService quoteService = new QuoteService();

        ServerSocket serSocket = new ServerSocket(9999);
        System.out.println("Started listening on port 9999");

        while (true) {
            System.out.println("Waiting for client...");

            Socket sock = serSocket.accept();
            InputStream in = sock.getInputStream();
            OutputStream out = sock.getOutputStream();

            System.out.println("Waiting for product information from the client.");

            byte[] request = new byte[100];
            int bytesRead = in.read(request);

            if (bytesRead == -1) {
                System.out.println("No data received from client.");
                sock.close();
                continue;
            }

            String product = new String(request, 0, bytesRead).trim();
            System.out.println("Received product name: " + product);

            String price = quoteService.getQuote(product);
            if (price == null) {
                price = "Invalid product";
            }

            out.write(price.getBytes());
            System.out.println("Response sent...");
            sock.close();
        }
    }
}
