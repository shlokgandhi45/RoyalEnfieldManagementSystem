package com.re.bikemanagement.thread;

import com.re.bikemanagement.model.Booking;
import com.re.bikemanagement.filehandler.FileManager;

public class BookingProcessor implements Runnable {
    private final Booking booking;
    private final String filePath;

    public BookingProcessor(Booking booking, String filePath) {
        this.booking = booking;
        this.filePath = filePath;
    }

    @Override
    public void run() {
        System.out.println("[Thread] Processing booking: " + booking.getBookingId());
        FileManager.appendBooking(filePath, booking.toJson());
        System.out.println("[Thread] Booking saved successfully: " + booking.getBookingId());
    }
}
