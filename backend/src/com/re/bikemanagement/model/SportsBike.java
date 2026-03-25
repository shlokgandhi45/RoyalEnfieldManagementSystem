package com.re.bikemanagement.model;

public class SportsBike extends Bike {
    public SportsBike(String id, String name, double price, String imageUrl, String description, int cc) {
        super(id, name, "Sports", price, imageUrl, description, cc);
    }

    @Override
    public String getBikeCategory() {
        return "High Performance Sports";
    }
}
