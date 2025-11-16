package com.multithread;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ServiceThread extends Thread {
    // Thread responsible to service client request using the supplied socket
    Socket sock;
    QuoteService quoteService = new QuoteService();

    // Constructor to initialize socket
    public ServiceThread(Socket sock) {
        this.sock = sock;
    }

    public void run() {
        try {
            InputStream in = sock.getInputStream();
            OutputStream out = sock.getOutputStream();

            System.out.println("Waiting for product information from the client.");

            byte[] request = new byte[100];
            int bytesRead = in.read(request);

            if (bytesRead == -1) {
                System.out.println("No data received from client.");
                sock.close();
                return;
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

