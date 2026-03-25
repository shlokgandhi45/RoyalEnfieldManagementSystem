package com.re.bikemanagement.models;

public class GT650 extends Bike {

    public GT650() {
        super("Continental GT 650", 320000);
    }

    @Override
    public void displayDetails() {
        System.out.println("Royal Enfield Continental GT 650");
        super.displayDetails();
    }
}