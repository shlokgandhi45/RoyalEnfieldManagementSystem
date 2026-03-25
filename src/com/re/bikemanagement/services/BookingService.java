package com.re.bikemanagement.services;

import com.re.bikemanagement.models.*;

public interface BookingService {
    void book(Bike bike, Customer customer) throws Exception;
}