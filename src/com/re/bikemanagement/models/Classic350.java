package com.re.bikemanagement.models;

public class Classic350 extends Bike {

    public Classic350() {
        super("Classic 350", 200000);
    }

    @Override
    public void displayDetails() {
        System.out.println("Royal Enfield Classic 350");
        super.displayDetails();
    }
}