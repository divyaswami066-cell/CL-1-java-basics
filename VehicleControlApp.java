interface VehicleControl {
    void start();
    void stop();
    void accelerate();
}

class Car implements VehicleControl {
    public void start() {
        System.out.println("Car starts with a key.");
    }

    public void stop() {
        System.out.println("Car stops using brakes.");
    }

    public void accelerate() {
        System.out.println("Car accelerates by pressing the accelerator.");
    }
}

class Bike implements VehicleControl {
    public void start() {
        System.out.println("Bike starts with a self-start button.");
    }

    public void stop() {
        System.out.println("Bike stops using hand and foot brakes.");
    }

    public void accelerate() {
        System.out.println("Bike accelerates by twisting the throttle.");
    }
}

class ElectricScooter implements VehicleControl {
    public void start() {
        System.out.println("Electric scooter starts using the power button.");
    }

    public void stop() {
        System.out.println("Electric scooter stops using its brakes.");
    }

    public void accelerate() {
        System.out.println("Electric scooter accelerates using the throttle.");
    }
}

public class VehicleControlApp {
    public static void main(String[] args) {

        VehicleControl car = new Car();
        VehicleControl bike = new Bike();
        VehicleControl scooter = new ElectricScooter();

        System.out.println("--- Car ---");
        car.start();
        car.accelerate();
        car.stop();

        System.out.println("\n--- Bike ---");
        bike.start();
        bike.accelerate();
        bike.stop();

        System.out.println("\n--- Electric Scooter ---");
        scooter.start();
        scooter.accelerate();
        scooter.stop();
    }
}