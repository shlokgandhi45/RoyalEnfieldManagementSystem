package com.re.bikemanagement.model;

public abstract class Bike {
    private String id;
    private String name;
    private String type;
    private double price;
    private boolean booked;
    private String imageUrl;
    private String description;
    private int cc;

    public Bike(String id, String name, String type, double price, String imageUrl, String description, int cc) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.booked = false;
        this.imageUrl = imageUrl;
        this.description = description;
        this.cc = cc;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
    public String getImageUrl() { return imageUrl; }
    public String getDescription() { return description; }
    public int getCc() { return cc; }

    public abstract String getBikeCategory();

    public String toJson() {
        return String.format(
            "{\"id\":\"%s\",\"name\":\"%s\",\"type\":\"%s\",\"price\":%.2f,\"booked\":%b,\"imageUrl\":\"%s\",\"description\":\"%s\",\"cc\":%d,\"category\":\"%s\"}",
            id, name, type, price, booked, imageUrl, description, cc, getBikeCategory()
        );
    }
}
