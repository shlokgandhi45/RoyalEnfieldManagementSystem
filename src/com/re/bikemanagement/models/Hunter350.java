package com.re.bikemanagement.models;

public class Hunter350 extends Bike {

    public Hunter350() {
        super("Hunter 350", 180000);
    }

    @Override
    public void displayDetails() {
        System.out.println("Royal Enfield Hunter 350");
        super.displayDetails();
    }
}