package com.re.bikemanagement.exception;

public class BikeAlreadyBookedException extends Exception {
    public BikeAlreadyBookedException(String bikeName) {
        super("Bike is already booked: " + bikeName);
    }
}
