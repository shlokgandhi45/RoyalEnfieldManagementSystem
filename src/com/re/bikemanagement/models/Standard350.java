package com.re.bikemanagement.models;

public class Standard350 extends Bike {

    public Standard350() {
        super("Standard 350", 190000);
    }

    @Override
    public void displayDetails() {
        System.out.println("Royal Enfield Standard 350");
        super.displayDetails();
    }
}