package com.re.bikemanagement.handler;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.re.bikemanagement.service.BikeService;

import java.io.IOException;

public class BikeHandler implements HttpHandler {

    private final BikeService bikeService;

    public BikeHandler(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (CORSHandler.handlePreflight(exchange)) return;

        String method = exchange.getRequestMethod();

        if ("GET".equalsIgnoreCase(method)) {
            String json = bikeService.getAllBikesJson();
            CORSHandler.sendResponse(exchange, 200, json);
        } else {
            CORSHandler.sendResponse(exchange, 405, "{\"error\":\"Method Not Allowed\"}");
        }
    }
}
