package com.re.bikemanagement.model;

public class CruiserBike extends Bike {
    public CruiserBike(String id, String name, double price, String imageUrl, String description, int cc) {
        super(id, name, "Cruiser", price, imageUrl, description, cc);
    }

    @Override
    public String getBikeCategory() {
        return "Cruiser";
    }
}
