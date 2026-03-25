package com.re.bikemanagement.models;

public class Bike {
    public String model;
    protected double price;
    protected boolean isAvailable;

    public Bike(String model, double price) {
        this.model = model;
        this.price = price;
        this.isAvailable = true;
    }

    public void displayDetails() {
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Available: " + isAvailable);
    }

    public void bookBike() {
        isAvailable = false;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getModel() {
    return model;
}
}