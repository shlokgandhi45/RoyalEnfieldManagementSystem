package com.re.bikemanagement.exception;

public class BikeNotFoundException extends Exception {
    public BikeNotFoundException(String bikeId) {
        super("Bike not found with ID: " + bikeId);
    }
}
