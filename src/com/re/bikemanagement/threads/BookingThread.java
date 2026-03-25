package com.re.bikemanagement.threads;

import com.re.bikemanagement.models.*;
import com.re.bikemanagement.services.*;

public class BookingThread extends Thread {
    private Bike bike;
    private Customer customer;
    private BookingService service;

    public BookingThread(Bike bike, Customer customer, BookingService service) {
        this.bike = bike;
        this.customer = customer;
        this.service = service;
    }

    public void run() {
        try {
            service.book(bike, customer);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}