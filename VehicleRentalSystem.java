import java.util.ArrayList;
import java.util.Scanner;

// Base Vehicle class
class Vehicle {
    private String brand;
    private String model;
    private double rentPerHour;
    private double rentPerDay;

    public Vehicle(String brand, String model, double rentPerHour, double rentPerDay) {
        this.brand = brand;
        this.model = model;
        this.rentPerHour = rentPerHour;
        this.rentPerDay = rentPerDay;
    }

    public double calculateRent(int hours, int days) {
        return (hours * rentPerHour) + (days * rentPerDay);
    }

    public void displayDetails() {
        System.out.println("Vehicle: " + brand + " " + model);
        System.out.println("Hourly Rate: ₹" + rentPerHour + " | Daily Rate: ₹" + rentPerDay);
    }
}

// Car class
class Car extends Vehicle {
    public Car(String brand, String model) {
        super(brand, model, 20, 100); // Fixed rates for car
    }
}

// Bike class
class Bike extends Vehicle {
    public Bike(String brand, String model) {
        super(brand, model, 5, 50); // Fixed rates for bike
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> rentList = new ArrayList<>();

        System.out.println("🚗 Welcome to Vehicle Rental System 🚲");

        String choice = null;
        do {
            System.out.print("\nEnter vehicle type (Car/Bike): ");
            String type = sc.nextLine();

            System.out.print("Enter brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter model: ");
            String model = sc.nextLine();

            Vehicle vehicle;
            if (type.equalsIgnoreCase("Car")) {
                vehicle = new Car(brand, model);
            } else if (type.equalsIgnoreCase("Bike")) {
                vehicle = new Bike(brand, model);
            } else {
                System.out.println("Invalid vehicle type! Please choose Car or Bike.");
                continue; // restart loop
            }

            vehicle.displayDetails();

            System.out.print("Enter number of hours: ");
            int hours = sc.nextInt();

            System.out.print("Enter number of days: ");
            int days = sc.nextInt();

            double rent = vehicle.calculateRent(hours, days);
            rentList.add(rent);
            System.out.println("Rent for this vehicle: ₹" + rent);

            sc.nextLine(); // consume newline
            System.out.print("\nDo you want to rent another vehicle? (yes/no): ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        // Final Bill
        double total = 0;
        for (double rent : rentList) {
            total += rent;
        }
        System.out.println("\n💰 Final Total Rent: ₹" + total);
        System.out.println("✅ Thank you for using our rental service!");

        sc.close();
    }
}
