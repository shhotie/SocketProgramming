package com.singlethreadproblem;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws UnknownHostException, IOException {
        // 1. Connect to the server on localhost:9999
        System.out.println("Connecting to the server...");
        Socket sock = new Socket("127.0.0.1", 9999);
        System.out.println("Connected to the server");

        // 2. Prepare product info
        System.out.println("Enter Product name : ");
        Scanner sc = new Scanner(System.in);
        String product = sc.nextLine();

        // 3. Get input and output streams
        InputStream in = sock.getInputStream();
        OutputStream out = sock.getOutputStream();

        System.out.println("Sending product information");
        out.write(product.getBytes());
        out.flush();

        // 4. Receive response from server
        byte[] response = new byte[100];
        int bytesRead = in.read(response);

        if (bytesRead == -1) {
            System.out.println("No response received from server");
            sock.close();
            return;
        }

        String strResponse = new String(response, 0, bytesRead).trim();
        System.out.println("Obtained response is: " + strResponse);

        // 5. Close socket
        sock.close();
    }
}
