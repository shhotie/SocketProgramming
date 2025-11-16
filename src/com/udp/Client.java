package com.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {
    public static void main(String[] args) throws IOException {
        // Create a DatagramSocket (port is assigned automatically)
        DatagramSocket dgSocket = new DatagramSocket();

        // Message to send
        String message = "Hello from so and so";
        byte[] data = message.getBytes();

        // Create a DatagramPacket to send the message to server at port 8989
        DatagramPacket dgPacket = new DatagramPacket(data, data.length, InetAddress.getLocalHost(), 8989);

        // Send the packet
        dgSocket.send(dgPacket);

        // Close the socket
        dgSocket.close();
    }
}

