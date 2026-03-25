package com.re.bikemanagement.models;

public class Guerrilla450 extends Bike {

    public Guerrilla450() {
        super("Guerrilla 450", 260000);
    }

    @Override
    public void displayDetails() {
        System.out.println("Royal Enfield Guerrilla 450");
        super.displayDetails();
    }
}