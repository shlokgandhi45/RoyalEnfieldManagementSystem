package com.re.bikemanagement.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    private String bookingId;
    private String bikeId;
    private String bikeName;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private String bookingDate;
    private double totalPrice;
    private String status;

    public Booking(String bookingId, String bikeId, String bikeName, String customerName,
                   String customerEmail, String customerPhone, double totalPrice) {
        this.bookingId = bookingId;
        this.bikeId = bikeId;
        this.bikeName = bikeName;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.bookingDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.totalPrice = totalPrice;
        this.status = "CONFIRMED";
    }

    public String getBookingId() { return bookingId; }
    public String getBikeId() { return bikeId; }
    public String getBikeName() { return bikeName; }
    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public String getCustomerPhone() { return customerPhone; }
    public String getBookingDate() { return bookingDate; }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }

    public String toJson() {
        return String.format(
            "{\"bookingId\":\"%s\",\"bikeId\":\"%s\",\"bikeName\":\"%s\",\"customerName\":\"%s\",\"customerEmail\":\"%s\",\"customerPhone\":\"%s\",\"bookingDate\":\"%s\",\"totalPrice\":%.2f,\"status\":\"%s\"}",
            bookingId, bikeId, bikeName, customerName, customerEmail, customerPhone, bookingDate, totalPrice, status
        );
    }
}
