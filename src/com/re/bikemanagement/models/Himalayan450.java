package com.re.bikemanagement.models;

public class Himalayan450 extends Bike {

    public Himalayan450() {
        super("Himalayan 450", 280000);
    }

    @Override
    public void displayDetails() {
        System.out.println("Royal Enfield Himalayan 450");
        super.displayDetails();
    }
}