package com.http;

import java.io.InputStream;
import java.net.Socket;

class SocketClient {
    public static String getRequest(Socket socket) throws Exception {
        InputStream inputStream = socket.getInputStream();
        byte[] requestBytes = new byte[1024];
        StringBuilder requestString = new StringBuilder();

        int in = inputStream.read(requestBytes);
        if (in != -1) {
            requestString.append(new String(requestBytes, 0, in));
        }

        // Check for multipart form data and read additional bytes if needed
        if (requestString.toString().contains("multipart/form-data")) {
            while (in != -1) {
                in = inputStream.read(requestBytes);
                if (in != -1) {
                    requestString.append(new String(requestBytes, 0, in));
                }
            }
        }

        return requestString.toString();
    }
}

