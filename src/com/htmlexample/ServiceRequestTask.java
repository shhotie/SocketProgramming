package com.htmlexample;

import java.net.Socket;

public class ServiceRequestTask implements Runnable {
    private final Socket sock;
    private final RequestHandler handler = new RequestHandler();

    public ServiceRequestTask(Socket sock) {
        this.sock = sock;
    }

    @Override
    public void run() {
        handler.handleRequest(sock);
    }
}
