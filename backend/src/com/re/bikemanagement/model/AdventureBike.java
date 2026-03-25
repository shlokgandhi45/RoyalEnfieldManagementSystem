package com.re.bikemanagement.model;

public class AdventureBike extends Bike {
    public AdventureBike(String id, String name, double price, String imageUrl, String description, int cc) {
        super(id, name, "Adventure", price, imageUrl, description, cc);
    }

    @Override
    public String getBikeCategory() {
        return "Adventure";
    }
}
