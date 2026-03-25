package com.re.bikemanagement.service;

import com.re.bikemanagement.model.*;
import com.re.bikemanagement.exception.*;
import com.re.bikemanagement.filehandler.FileManager;
import com.re.bikemanagement.thread.BookingProcessor;

import java.util.*;

public class BookingService {

    private static final String BOOKINGS_FILE = "data/bookings.json";
    private final BikeService bikeService;
    private final List<Booking> bookings = new ArrayList<>();

    public BookingService(BikeService bikeService) {
        this.bikeService = bikeService;
        loadBookingsFromFile();
    }

    private void loadBookingsFromFile() {
        try {
            String json = FileManager.readFromFile(BOOKINGS_FILE);
            if (json == null || json.trim().equals("[]") || json.trim().isEmpty()) return;
            // Bookings are already persisted and will be re-read from file; we don't
            // need to reconstruct objects for display — getAllBookingsJson reads directly from file.
        } catch (Exception e) {
            System.err.println("[BookingService] Could not load bookings: " + e.getMessage());
        }
    }

    public Booking createBooking(String bikeId, String customerName, String customerEmail, String customerPhone)
            throws BikeNotFoundException, BikeAlreadyBookedException {

        Bike bike = bikeService.getBikeById(bikeId);
        bikeService.markBikeAsBooked(bikeId);

        String bookingId = "BK" + System.currentTimeMillis();
        Booking booking = new Booking(bookingId, bikeId, bike.getName(),
                customerName, customerEmail, customerPhone, bike.getPrice());

        synchronized (bookings) {
            bookings.add(booking);
        }

        // Async file write via thread
        Thread processor = new Thread(new BookingProcessor(booking, BOOKINGS_FILE));
        processor.setDaemon(true);
        processor.start();

        return booking;
    }

    public synchronized String getAllBookingsJson() {
        // Read directly from file to ensure consistency with async writes
        String fromFile = FileManager.readFromFile(BOOKINGS_FILE).trim();
        if (fromFile.equals("[]") || fromFile.isEmpty()) {
            // Fallback to in-memory list
            StringBuilder sb = new StringBuilder("[");
            synchronized (bookings) {
                for (int i = 0; i < bookings.size(); i++) {
                    sb.append(bookings.get(i).toJson());
                    if (i < bookings.size() - 1) sb.append(",");
                }
            }
            sb.append("]");
            return sb.toString();
        }
        return fromFile;
    }
}
