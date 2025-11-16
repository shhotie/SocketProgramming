package com.htmlexample;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

public class ResourceLoader {

    // Relative folder path (no leading slash)
    private static final String RESOURCE_FOLDER_BASE = "D:\\Workspace\\JavaWorkspace\\SocketProgramming\\resources";

    public InputStream getResource(String uri) {
        try {
            // Remove leading slash from URI
            if (uri.startsWith("/")) uri = uri.substring(1);

            // Build file path
            File file = new File(RESOURCE_FOLDER_BASE, uri);
            System.out.println("Looking for file at: " + file.getAbsolutePath());

            if (!file.exists()) {
                System.out.println("File does not exist!");
                return null;
            }

            if (file.isDirectory()) {
                System.out.println("File is a directory!");
                return null;
            }

            System.out.println("File found, loading...");
            return new FileInputStream(file);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
