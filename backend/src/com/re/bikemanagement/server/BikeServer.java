package com.re.bikemanagement.server;

import com.sun.net.httpserver.*;
import com.re.bikemanagement.handler.BikeHandler;
import com.re.bikemanagement.handler.BookingHandler;
import com.re.bikemanagement.service.BikeService;
import com.re.bikemanagement.service.BookingService;

import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

public class BikeServer {

    public static void start() throws Exception {
        BikeService bikeService = new BikeService();
        BookingService bookingService = new BookingService(bikeService);

        HttpServer server = HttpServer.create(new InetSocketAddress(9090), 0);
        server.createContext("/bikes", new BikeHandler(bikeService));
        server.createContext("/book", new BookingHandler(bookingService));
        server.createContext("/bookings", new BookingHandler(bookingService));
        server.setExecutor(Executors.newFixedThreadPool(4));
        server.start();
        System.out.println("=================================================");
        System.out.println("  Royal Enfield Bike Management Server Started");
        System.out.println("  Running at: http://localhost:9090");
        System.out.println("  Endpoints:");
        System.out.println("    GET  http://localhost:9090/bikes");
        System.out.println("    POST http://localhost:9090/book");
        System.out.println("    GET  http://localhost:9090/bookings");
        System.out.println("=================================================");
    }
}
