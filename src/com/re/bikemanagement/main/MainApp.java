package com.re.bikemanagement.main;

import java.util.*;
import com.re.bikemanagement.models.*;
import com.re.bikemanagement.services.*;
import com.re.bikemanagement.threads.*;

public class MainApp {

    static List<Bike> bikes = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static BookingService service = new BookingServiceImpl();

    public static void main(String[] args) {

        // Add bikes
        
        bikes.add(new Classic350());
        bikes.add(new Hunter350());
        bikes.add(new Standard350());
        bikes.add(new Thunderbird350());
        bikes.add(new Guerrilla450());
        bikes.add(new Himalayan450());
        bikes.add(new GT650());
        bikes.add(new SuperMeteor650());

        
        while (true) {
            System.out.println("\n===== ROYAL ENFIELD BIKE SYSTEM =====");
            System.out.println("1. View Bikes");
            System.out.println("2. Book Bike");
            System.out.println("3. View Booking File");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewBikes();
                    break;
                case 2:
                    bookBike();
                    break;
                case 3:
                    FileService.readFile();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void viewBikes() {
        for (int i = 0; i < bikes.size(); i++) {
            System.out.println("\nBike ID: " + i);
            bikes.get(i).displayDetails();
        }
    }

    public static void bookBike() {
        System.out.print("Enter Bike ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // clear buffer

        if (id < 0 || id >= bikes.size()) {
            System.out.println("Invalid Bike ID!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(name, phone);

        // MULTITHREADING
        BookingThread t = new BookingThread(bikes.get(id), customer, service);
        t.start();

        // SAVE TO FILE
        FileService.saveToFile("Booked: " + name + " -> " + bikes.get(id).getModel());
    }
}