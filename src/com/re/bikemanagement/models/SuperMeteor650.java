package com.re.bikemanagement.models;

public class SuperMeteor650 extends Bike {

    public SuperMeteor650() {
        super("Super Meteor 650", 350000);
    }

    @Override
    public void displayDetails() {
        System.out.println("Royal Enfield Super Meteor 650");
        super.displayDetails();
    }
}