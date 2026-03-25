package com.re.bikemanagement.model;

public class ClassicBike extends Bike {
    public ClassicBike(String id, String name, double price, String imageUrl, String description, int cc) {
        super(id, name, "Classic", price, imageUrl, description, cc);
    }

    @Override
    public String getBikeCategory() {
        return "Heritage Classic";
    }
}
