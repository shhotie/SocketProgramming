package com.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server {
    public static void main(String[] args) throws IOException {
        DatagramSocket dgSocket = new DatagramSocket(8989);

        // Wait for a packet from the client
        byte[] buffer = new byte[1000];
        DatagramPacket dgPacket = new DatagramPacket(buffer, buffer.length);

        // Receive the packet
        dgSocket.receive(dgPacket);

        // Display received data
        System.out.println("Received: " + new String(dgPacket.getData(), 0, dgPacket.getLength()).trim());

        // Display sender's IP and port
        System.out.println("Obtained from IP: " + dgPacket.getAddress());
        System.out.println("Obtained from port: " + dgPacket.getPort());

        // Close the socket
        dgSocket.close();
    }
}

