package com.re.bikemanagement.services;

import com.re.bikemanagement.models.*;
import com.re.bikemanagement.exceptions.*;

public class BookingServiceImpl implements BookingService {

    @Override
    public void book(Bike bike, Customer customer) throws BikeNotAvailableException {
        if (!bike.isAvailable()) {
            throw new BikeNotAvailableException("Bike is already booked!");
        }

        bike.bookBike();
        System.out.println("Bike booked successfully!");
        customer.displayCustomer();
    }
}