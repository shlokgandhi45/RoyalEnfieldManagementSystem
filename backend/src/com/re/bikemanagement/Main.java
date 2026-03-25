package com.re.bikemanagement;

import com.re.bikemanagement.server.BikeServer;

public class Main {
    public static void main(String[] args) {
        try {
            BikeServer.start();
        } catch (Exception e) {
            System.err.println("Server failed to start: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
