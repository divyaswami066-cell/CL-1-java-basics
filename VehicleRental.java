class Vehicle {
    String vehicleNumber;
    String brand;
    double rentalPricePerDay;
    // Parent class constructor
    Vehicle(String vehicleNumber, String brand, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPricePerDay = rentalPricePerDay;}
        void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Price Per Day: Rs." + rentalPricePerDay);}
        double calculateRental(int days) {
        return rentalPricePerDay * days;
    }
}
class Car extends Vehicle {
    int numberOfSeats;

    Car(String vehicleNumber, String brand, double rentalPricePerDay,
        int numberOfSeats) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.numberOfSeats = numberOfSeats;
    }
    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 500;
    }
    @Override
    void displayDetails() {
        System.out.println("\n--- Car Details ---");
        super.displayDetails();
        System.out.println("Number of Seats: " + numberOfSeats);
    }
}

class Bike extends Vehicle {
    int engineCC;

    Bike(String vehicleNumber, String brand, double rentalPricePerDay,
         int engineCC) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.engineCC = engineCC;
    }

    @Override
    double calculateRental(int days) {
        return rentalPricePerDay * days;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Bike Details ---");
        super.displayDetails();
        System.out.println("Engine CC: " + engineCC);
    }
}

class Bus extends Vehicle {
    int passengerCapacity;

    Bus(String vehicleNumber, String brand, double rentalPricePerDay,
        int passengerCapacity) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.passengerCapacity = passengerCapacity;
    }
    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 1000;
    }
    @Override
    void displayDetails() {
        System.out.println("\n--- Bus Details ---");
        super.displayDetails();
        System.out.println("Passenger Capacity: " + passengerCapacity);}
}
public class VehicleRental {
    public static void main(String[] args) {
        Car car = new Car("AP03AB1234", "Toyota", 2000, 5);
        Bike bike = new Bike("AP03CD5678", "Honda", 500, 150);
        Bus bus = new Bus("AP03EF9012", "Tata", 5000, 40);

        int days = 2;

        car.displayDetails();
        System.out.println("Rental for " + days + " days: Rs."
                + car.calculateRental(days));

        bike.displayDetails();
        System.out.println("Rental for " + days + " days: Rs."
                + bike.calculateRental(days));

        bus.displayDetails();
        System.out.println("Rental for " + days + " days: Rs."
                + bus.calculateRental(days));
    }
}
