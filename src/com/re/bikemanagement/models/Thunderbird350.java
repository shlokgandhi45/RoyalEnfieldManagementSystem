package com.re.bikemanagement.models;

public class Thunderbird350 extends Bike {

    public Thunderbird350() {
        super("Thunderbird 350", 210000);
    }

    @Override
    public void displayDetails() {
        System.out.println("Royal Enfield Thunderbird 350");
        super.displayDetails();
    }
}