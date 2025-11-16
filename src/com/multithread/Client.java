package com.multithread;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws UnknownHostException, IOException {
        System.out.println("Connecting to the server...");
        Socket sock = new Socket("127.0.0.1", 9999);
        System.out.println("Connected to the server...");

        System.out.println("Enter Product Name: ");
        Scanner sc = new Scanner(System.in);
        String product = sc.nextLine();

        InputStream in = sock.getInputStream();
        OutputStream out = sock.getOutputStream();

        System.out.println("Sending product information...");
        out.write(product.getBytes());
        out.flush();

        byte[] response = new byte[100];
        int bytesRead = in.read(response);

        if (bytesRead == -1) {
            System.out.println("No response received from server.");
            sock.close();
            return;
        }

        String strResponse = new String(response, 0, bytesRead).trim();
        System.out.println("Obtained response is: " + strResponse);

        sock.close();
    }
}
