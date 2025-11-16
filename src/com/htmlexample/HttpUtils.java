package com.htmlexample;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class HttpUtils {
    // Reads the raw HTTP request from the client socket.
    // Stops reading when it encounters a blank line (end of headers).

    public static String getRequest(Socket sock) throws IOException {
        InputStream in = sock.getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        StringBuilder requestBuilder = new StringBuilder();
        String line;
        // Read the request line and headers
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            requestBuilder.append(line).append("\r\n");
        }

        return requestBuilder.toString();
    }


    //Extracts the requested URI from the HTTP request line.
//Example: "GET /index.html HTTP/1.1" "/index.html"
    public static String getRequestUri(String request) {
        if (request == null || request.isEmpty()) {
            return "/";
        }
        String[] lines = request.split("\r\n");
        if (lines.length == 0) {
            return "/";
        }
        String[] parts = lines[0].split(" ");
        if (parts.length >= 2) {
            return parts[1];
        }
        return "/";
    }
}

