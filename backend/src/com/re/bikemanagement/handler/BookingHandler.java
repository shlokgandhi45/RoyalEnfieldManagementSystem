package com.re.bikemanagement.handler;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.re.bikemanagement.model.Booking;
import com.re.bikemanagement.service.BookingService;
import com.re.bikemanagement.exception.BikeNotFoundException;
import com.re.bikemanagement.exception.BikeAlreadyBookedException;

import java.io.IOException;
import java.io.InputStream;

public class BookingHandler implements HttpHandler {

    private final BookingService bookingService;

    public BookingHandler(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (CORSHandler.handlePreflight(exchange)) return;

        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        if ("GET".equalsIgnoreCase(method) && path.startsWith("/bookings")) {
            String json = bookingService.getAllBookingsJson();
            CORSHandler.sendResponse(exchange, 200, json);

        } else if ("POST".equalsIgnoreCase(method) && path.startsWith("/book")) {
            handleBooking(exchange);

        } else {
            CORSHandler.sendResponse(exchange, 405, "{\"error\":\"Method Not Allowed\"}");
        }
    }

    private void handleBooking(HttpExchange exchange) throws IOException {
        try {
            InputStream is = exchange.getRequestBody();
            String body = new String(is.readAllBytes(), "UTF-8");

            String bikeId = extractJsonString(body, "bikeId");
            String customerName = extractJsonString(body, "customerName");
            String customerEmail = extractJsonString(body, "customerEmail");
            String customerPhone = extractJsonString(body, "customerPhone");

            if (bikeId == null || bikeId.isEmpty() ||
                customerName == null || customerName.isEmpty() ||
                customerEmail == null || customerEmail.isEmpty() ||
                customerPhone == null || customerPhone.isEmpty()) {
                CORSHandler.sendResponse(exchange, 400,
                    "{\"error\":\"All fields are required: bikeId, customerName, customerEmail, customerPhone\"}");
                return;
            }

            Booking booking = bookingService.createBooking(bikeId, customerName, customerEmail, customerPhone);
            CORSHandler.sendResponse(exchange, 200, booking.toJson());

        } catch (BikeNotFoundException e) {
            CORSHandler.sendResponse(exchange, 404, "{\"error\":\"" + escapeJson(e.getMessage()) + "\"}");
        } catch (BikeAlreadyBookedException e) {
            CORSHandler.sendResponse(exchange, 409, "{\"error\":\"" + escapeJson(e.getMessage()) + "\"}");
        } catch (Exception e) {
            CORSHandler.sendResponse(exchange, 500, "{\"error\":\"Internal server error: " + escapeJson(e.getMessage()) + "\"}");
        }
    }

    private String extractJsonString(String json, String key) {
        String search = "\"" + key + "\"";
        int keyIdx = json.indexOf(search);
        if (keyIdx < 0) return null;
        int colonIdx = json.indexOf(':', keyIdx + search.length());
        if (colonIdx < 0) return null;
        int quoteStart = json.indexOf('"', colonIdx + 1);
        if (quoteStart < 0) return null;
        int quoteEnd = json.indexOf('"', quoteStart + 1);
        if (quoteEnd < 0) return null;
        return json.substring(quoteStart + 1, quoteEnd);
    }

    private String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
