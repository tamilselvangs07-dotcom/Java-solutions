class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle is being created");
    }
}

class Car extends Vehicle {
    int seats;
    boolean hasAC;

    Car() {
        // The Vehicle constructor runs first
        System.out.println("Car is being created");
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (hasAC) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    void showDetails() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("Has AC: " + hasAC);
    }
}

public class Main {
    public static void main(String[] args) {
        // Fully specified car
        Car car1 = new Car();
        car1.registrationNumber = "KA01AB1234";
        car1.brand = "Toyota";
        car1.rentPerDay = 2000;
        car1.seats = 5;
        car1.hasAC = true;

        // Placeholder car
        Car car2 = new Car();

        // Copy car1's details for another branch
        Car car3 = new Car();
        car3.registrationNumber = car1.registrationNumber;
        car3.brand = car1.brand;
        car3.rentPerDay = car1.rentPerDay;
        car3.seats = car1.seats;
        car3.hasAC = car1.hasAC;

        System.out.println("\nCopied car details:");
        car3.showDetails();

        System.out.println("\nRent for 3 days: " + car1.calculateRent(3));
    }
}